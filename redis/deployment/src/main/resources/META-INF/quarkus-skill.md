### Shared essentials

- Entities use `jakarta.nosql` annotations: `@Entity` on the class, `@Id` on the identifier field, `@Column` on mapped fields — Java records work. Use `@Embeddable` for nested objects (`FLAT` merges fields into the parent, `GROUPING` nests them under the property name).
- The `org.eclipse.jnosql.lite:mapping-lite-processor` (Java 21+ required) MUST run during compilation. It is one artifact with five processors — `org.eclipse.jnosql.lite.mapping.MappingProcessor`, `org.eclipse.jnosql.lite.mapping.repository.RepositoryProcessor`, `org.eclipse.jnosql.lite.mapping.RepositoryMetadataProcessor`, `org.eclipse.jnosql.lite.mapping.converter.AutoApplyConverterProcessor`, `org.eclipse.jnosql.lite.mapping.events.LifecycleEventTypesProcessor` — discovered automatically; on Maven, an explicit `<annotationProcessors>` list in `maven-compiler-plugin` (with `annotationProcessorPaths`) must contain all five (`EntityProcessor` no longer exists). At least one `@Entity` is REQUIRED: without entity metadata every JNoSQL injection point fails with `UnsatisfiedResolutionException` for `EntitiesMetadata`. If that error appears, run a full clean build so the processors re-run.
- Never instantiate managers, factories, templates or clients manually — inject the CDI beans produced by the extension. Never put `org.eclipse.jnosql.mapping:jnosql-mapping-reflection` on the application classpath (the extension already excludes it; exclude it yourself if you depend on `mapping-lite-processor` directly) — it causes `AmbiguousResolutionException` for the metadata beans.
- The `quarkus-jnosql-core` skill holds the full shared conventions (repository rules, `jnosql.<model>.database` names, staleness symptoms) — load it too when transitive skill scanning is enabled (`AGENT_MCP_SKILLS_INCLUDE_TRANSITIVE=true` on the Quarkus Agent MCP).

### Configuration

- `jnosql.keyvalue.database` is required — it namespaces keys in Redis (logical database name, not a Redis SELECT index).
- Connection and pool: `jnosql.redis.host` (default `localhost`), `jnosql.redis.port` (default `6379`), `jnosql.redis.max.total`, `jnosql.redis.max.idle`, `jnosql.redis.min.idle`, `jnosql.redis.password`, `jnosql.redis.user`, `jnosql.redis.ssl`, `jnosql.redis.timeout`, `jnosql.redis.database` (Redis logical DB index). Cluster/sentinel variants exist under `jnosql.redis.cluster.*` and `jnosql.redis.sentinel.*`.
- The extension shares one Jedis connection pool across the whole application.

### Data access

- Inject `jakarta.nosql.Template` with `@Inject @Database(DatabaseType.KEY_VALUE)`.
- Inject `RedisBucketManager` (or `BucketManager`) for key-based access: `bucketManager.put(key, entity)`, `bucketManager.get(key).map(v -> v.get(Person.class))`.
- Repositories extend `jakarta.data.repository.BasicRepository<Entity, IdType>` with `@Repository` — only key-based CRUD is supported.

### Default usage

```java
@Entity
public record Person(@Id String id, @Column String name) {}

// template — key-based CRUD
@Inject @Database(DatabaseType.KEY_VALUE) Template template;
template.insert(person);
template.find(Person.class, person.id());   // Optional<Person>

// repository — CRUD by key only (no findAll or derived queries)
@Repository
public interface PersonRepository extends BasicRepository<Person, String> {}
```

### Testing

- Use `@QuarkusTest` with a `QuarkusTestResourceLifecycleManager` starting `redis` via Testcontainers and returning `jnosql.redis.host`/`jnosql.redis.port` mapped to the container (see `RedisTestResource`).
- The integration tests exercise template and `BucketManager` with POJOs and records, plus `PersonBasicRepositoryTest` for repository operations.

### Common Pitfalls

- `findAll()` and derived queries are NOT supported — they throw `UnsupportedOperationException`. `BasicRepository` has no `existsById`; use `findById(id).isPresent()`.
- Do NOT create `RedisBucketManagerFactory` or `JedisPool` manually — the extension owns the single shared factory and pool.
- `jnosql.redis.database` (Redis SELECT index) and `jnosql.keyvalue.database` (JNoSQL namespace) are different properties — do not confuse them.

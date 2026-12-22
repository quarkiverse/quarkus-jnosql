### Shared essentials

- Entities use `jakarta.nosql` annotations: `@Entity` on the class, `@Id` on the identifier field, `@Column` on mapped fields — Java records work. Use `@Embeddable` for nested objects (`FLAT` merges fields into the parent, `GROUPING` nests them under the property name).
- The `org.eclipse.jnosql.lite:mapping-lite-processor` (Java 21+ required) MUST run during compilation. It is one artifact with five processors — `org.eclipse.jnosql.lite.mapping.MappingProcessor`, `org.eclipse.jnosql.lite.mapping.repository.RepositoryProcessor`, `org.eclipse.jnosql.lite.mapping.RepositoryMetadataProcessor`, `org.eclipse.jnosql.lite.mapping.converter.AutoApplyConverterProcessor`, `org.eclipse.jnosql.lite.mapping.events.LifecycleEventTypesProcessor` — discovered automatically; on Maven, an explicit `<annotationProcessors>` list in `maven-compiler-plugin` (with `annotationProcessorPaths`) must contain all five (`EntityProcessor` no longer exists). At least one `@Entity` is REQUIRED: without entity metadata every JNoSQL injection point fails with `UnsatisfiedResolutionException` for `EntitiesMetadata`. If that error appears, run a full clean build so the processors re-run.
- Never instantiate managers, factories, templates or clients manually — inject the CDI beans produced by the extension. Never put `org.eclipse.jnosql.mapping:jnosql-mapping-reflection` on the application classpath (the extension already excludes it; exclude it yourself if you depend on `mapping-lite-processor` directly) — it causes `AmbiguousResolutionException` for the metadata beans.
- The `quarkus-jnosql-core` skill holds the full shared conventions (repository rules, `jnosql.<model>.database` names, staleness symptoms) — load it too when transitive skill scanning is enabled (`AGENT_MCP_SKILLS_INCLUDE_TRANSITIVE=true` on the Quarkus Agent MCP).

### Configuration

- Configure `jnosql.document.database` (document store). Key-value is not available: the `jnosql-arangodb` 2.0.0-M2 driver no longer ships `ArangoDBBucketManager`/`KeyValueConfiguration`.
- Connection: `jnosql.arangodb.host` (`host:port` format, e.g. `localhost:8529`), `jnosql.arangodb.user`, `jnosql.arangodb.password`, `jnosql.arangodb.protocol`, `jnosql.arangodb.user.ssl`, `jnosql.arangodb.timeout`, `jnosql.arangodb.connections.max`, `jnosql.arangodb.chunk.size`.
- Every injection point MUST carry `@Database(DatabaseType.DOCUMENT)`.

### Data access

- Document: inject `DocumentTemplate`/`Template` with `@Database(DOCUMENT)`; `ArangoDBDocumentManager` for the low-level API; `@Repository` interfaces extending `NoSQLRepository<Entity, IdType>` for Jakarta Data.

### Default usage

```java
@Entity
public record Car(@Id String id, @Column String model) {}

// every injection point needs its qualifier
@Inject @Database(DatabaseType.DOCUMENT) DocumentTemplate documents;

documents.insert(car);
```

### Testing

- Use `@QuarkusTest` with `ArangodbTestResource`/`ArangoDBTestResource` (Testcontainers `arangodb` image, `ARANGO_NO_AUTH=1`) returning `jnosql.arangodb.host` mapped to the container.

### Common Pitfalls

- Do NOT forget the `@Database` qualifier — with both types on the classpath, unqualified `Template`/repository injection fails.

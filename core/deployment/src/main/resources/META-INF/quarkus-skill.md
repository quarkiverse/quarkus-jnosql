### Entities

- Map entities with `jakarta.nosql` annotations: `@Entity` on the class, `@Id` on the identifier field, `@Column` on mapped fields. Java records work as entities.
- When using the `mapping-lite-processor`, at least one `@Entity` class is REQUIRED in the application: the processor emits `EntitiesMetadata` and the CDI beans built on it only when it finds entities. With no entity, the extension produces no bean and injection fails with `UnsatisfiedResolutionException` ("Unsatisfied dependency for type org.eclipse.jnosql.mapping.metadata.EntitiesMetadata").
- Use `@Embeddable` for nested objects: default `FLAT` merges fields into the parent structure; `@Embeddable(GROUPING)` keeps them grouped under the property name.
- Every `@Entity`/`@Embeddable` class needs a setter (or record-style constructor) for each mapped field — the JNoSQL Lite processor generates the mapping metadata at compile time.

### Mapping Lite annotation processor

- Java 21 or newer is the minimum version (the extensions declare `minimum-java-version: 21`); the user's selected Java version is never overridden, so set `maven.compiler.release`/`<release>` (Maven) or `options.release`/toolchain (Gradle) to 21+.
- The `org.eclipse.jnosql.lite:mapping-lite-processor` MUST run during compilation, or entity/repository beans are not generated. One artifact provides five processors, discovered automatically through `META-INF/services/javax.annotation.processing.Processor`:
  - `org.eclipse.jnosql.lite.mapping.MappingProcessor` — entity, embeddable and projection metadata (replaces the removed `EntityProcessor`).
  - `org.eclipse.jnosql.lite.mapping.repository.RepositoryProcessor` — Jakarta Data repository implementations.
  - `org.eclipse.jnosql.lite.mapping.RepositoryMetadataProcessor` — repository metadata.
  - `org.eclipse.jnosql.lite.mapping.converter.AutoApplyConverterProcessor` — auto-apply converter metadata.
  - `org.eclipse.jnosql.lite.mapping.events.LifecycleEventTypesProcessor` — typed lifecycle event metadata.
- An explicit processor list is optional. When `maven-compiler-plugin` uses `<annotationProcessors>` (or Gradle uses `-processor`), it must list all five, together with `annotationProcessorPaths`/`annotationProcessor` for `mapping-lite-processor`. Do not remove or replace the `quarkus-extension-processor` in extension modules.
- The processor is usually pulled in transitively by the extension; declaring it explicitly is useful when the build uses explicit processor configuration.

### Reflection-free metadata

- Metadata comes only from generated JNoSQL Lite classes. `jnosql-mapping-reflection` must not be on the application classpath: it adds competing `EntitiesMetadata`, `RepositoriesMetadata` and `LifecycleEventHandler` beans (`AmbiguousResolutionException`) and `GroupEntityMetadata` may then be unsatisfied.
- The Quarkus JNoSQL extensions exclude it from their `mapping-lite-processor` dependency. `mapping-lite-processor` 2.0.0-M2 pulls it in transitively through `jnosql-mapping-core`, so an application declaring `mapping-lite-processor` as a regular dependency must add the `org.eclipse.jnosql.mapping:jnosql-mapping-reflection` exclusion itself (Maven `<exclusions>`, Gradle `exclude` on the compile/runtime classpath configurations).
- No exclusion is needed on the isolated annotation processor path (`annotationProcessorPaths` / Gradle `annotationProcessor`).
- Diagnose with `mvn dependency:tree -Dincludes=org.eclipse.jnosql.mapping:jnosql-mapping-reflection` (or `gradle dependencies`).

### Async, events, converters and projections

- Asynchronous `@Find` repository methods returning `CompletionStage<T>` or `CompletableFuture<T>` are validated and use the default JNoSQL executor; do not add a custom executor. Known upstream limitation (JNoSQL Lite 2.0.0-M2): `@Insert` returning `CompletableFuture<Entity>` fails with `ClassCastException` — use a synchronous `@Insert`.
- Observe typed Jakarta Data events (for example `@Observes PreInsertEvent<MyEntity>`, `PostInsertEvent<MyEntity>`) in CDI beans; `event.entity()` returns the entity.
- A `@Converter(autoApply = true)` `AttributeConverter<X, Y>` is picked up automatically for attributes of type `X`.
- `@Projection(from = MyEntity.class)` records can be returned from repository methods.

### JNoSQL Lite staleness

- `UnsatisfiedResolutionException: Unsatisfied dependency for type org.eclipse.jnosql.mapping.metadata.EntitiesMetadata` also fires when the `mapping-lite-processor` output is stale or missing — entity/repository metadata is generated at compile time only. Fix: stop dev mode, then do a full clean build and restart so the annotation processors re-run (`mvn clean`, `./gradlew clean`, or the IDE equivalent); a hot reload is not enough.
- Related symptom: `UnsupportedOperationException: Eclipse JNoSQL Lite does not support reflection, including the use of constructors` inside dev-mode test runs means the rebuilt test augmentation lost the generated `*EntityMetaData`/`*ConstructorMetadata` — a fresh test run that forces full recompilation (`mvn clean test`, `./gradlew clean test`, or a clean IDE test run) is the reliable verification in that case.

### Templates

- Inject `jakarta.nosql.Template` (or the model-specific `DocumentTemplate`, `ColumnTemplate`, `KeyValueTemplate`, `GraphTemplate`, `TimeSeriesTemplate`, `VectorTemplate`) with `@Inject`.
- Qualify with `@Database(DatabaseType.X)` when the application has several database types or several providers — `DatabaseType` is `org.eclipse.jnosql.mapping.DatabaseType`.
- Low-level managers (`DocumentManager`, `BucketManager`, `ColumnManager`, `GraphManager`, `TimeSeriesManager`, `VectorManager`) are produced as CDI beans by each database extension; inject the concrete type for direct access.

### Jakarta Data repositories

- Declare `@Repository` interfaces extending `org.eclipse.jnosql.mapping.NoSQLRepository<Entity, IdType>` for derived queries and `jakarta.data.repository.BasicRepository` where only key-based CRUD is supported (key-value databases).
- Inject the repository interface directly — Eclipse JNoSQL generates the implementation at build time through the Lite processor.
- Do NOT write repository implementation classes; the generated proxy is registered automatically.

### Default usage

```java
@Entity
public record Person(@Id String id, @Column String name) {}

// DatabaseType depends on the model: DOCUMENT, KEY_VALUE, COLUMN,
// GRAPH, TIME_SERIES or VECTOR — qualify every injection point
@Inject @Database(DatabaseType.DOCUMENT) DocumentTemplate template;
template.insert(person);
template.find(Person.class, person.id());   // Optional<Person>

// repository — NoSQLRepository for derived queries,
// BasicRepository where only key-based CRUD is supported
@Repository
public interface PersonRepository extends NoSQLRepository<Person, String> {}
```

### Configuration

- Database names are read from MicroProfile Config as `jnosql.<model>.database` (`jnosql.document.database`, `jnosql.keyvalue.database`, `jnosql.column.database`, `jnosql.graph.database`, `jnosql.timeseries.database`, `jnosql.vector.database`). A missing or blank name fails startup with `MappingException`.
- Driver connection properties use the `jnosql.<db>.*` namespace (or the `quarkus.*` properties of a reused Quarkus client extension). See the extension's guide for the full list.

### Testing

- Use `@QuarkusTest` against a real database — Dev Services or a `QuarkusTestResourceLifecycleManager` with Testcontainers. Mocks do not prove driver integration.
- Cover both the template and the repository when both exist; assert the real behavior of unsupported operations (usually `UnsupportedOperationException`) instead of assuming support.

### Common Pitfalls

- Do NOT instantiate managers, factories or templates manually — always inject the CDI beans produced by the extension.
- Do NOT ship an application without any `@Entity` when using the `mapping-lite-processor` — no entity metadata is generated, so every JNoSQL injection point fails with `UnsatisfiedResolutionException` for `EntitiesMetadata`.
- Do NOT add `jnosql-mapping-reflection` back to the classpath; entity metadata comes from the Lite processor only.
- Do NOT assume every database supports every operation — Jakarta Query/derived queries are database-dependent; verify against the driver.

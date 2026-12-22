# Quarkus JNoSQL

## Table of Contents

- [Getting Started](#getting-started)
- [Supported NoSQL Databases](#supported-nosql-databases)
- [Create your Quarkus JNoSQL Project using Extension Codestarts](#create-your-quarkus-jnosql-project-using-extension-codestarts)
- [Manually adding Quarkus JNoSQL Extension to your project](#manually-adding-quarkus-jnosql-extension-to-your-project)
- [Enabling the JNoSQL Mapping Lite Annotation Processor](#enabling-the-jnosql-mapping-lite-annotation-processor)
- [Using Jakarta NoSQL and Jakarta Data with Quarkus JNoSQL](#using-jakarta-nosql-and-jakarta-data-with-quarkus-jnosql)
- [Document Databases](#document-databases)
  - [MongoDB](#mongodb)
  - [CouchDB](#couchdb)
  - [Elasticsearch](#elasticsearch)
  - [Solr](#solr)
- [Column Databases](#column-databases)
  - [Cassandra](#cassandra)
  - [ScyllaDB](#scylladb)
- [Key-Value Databases](#key-value-databases)
  - [Jakarta Data BasicRepository Support](#jakarta-data-basicrepository-support-for-key-value-databases)
  - [DynamoDB](#dynamodb)
  - [Hazelcast](#hazelcast)
  - [Redis](#redis)
  - [Infinispan](#infinispan)
  - [Memcached](#memcached)
  - [Valkey](#valkey)
- [Graph Databases](#graph-databases)
  - [Neo4j](#neo4j)
  - [Apache TinkerPop](#apache-tinkerpop)
- [Time Series Databases](#time-series-databases)
  - [InfluxDB](#influxdb)
  - [Apache IoTDB](#apache-iotdb)
  - [QuestDB](#questdb)
- [Vector Databases](#vector-databases)
  - [Qdrant](#qdrant)
  - [Milvus](#milvus)
  - [Weaviate](#weaviate)
- [Multi-model Databases](#multi-model-databases)
  - [ArangoDB](#arangodb)
  - [Oracle NoSQL](#oracle-nosql)
- [Contributors](#contributors-)

<!-- ALL-CONTRIBUTORS-BADGE:START - Do not remove or modify this section -->
[![All Contributors](https://img.shields.io/badge/all_contributors-4-orange.svg?style=flat-square)](#contributors-)
<!-- ALL-CONTRIBUTORS-BADGE:END -->

[![Version](https://img.shields.io/maven-central/v/io.quarkiverse.jnosql/quarkus-jnosql-core?logo=apache-maven&style=flat-square)](https://search.maven.org/artifact/io.quarkiverse.jnosql/quarkus-jnosql-core)

This documentation provides instructions on how to integrate [JNoSQL](https://www.jnosql.org/), an implementation
of [Jakarta NoSQL](https://jakarta.ee/specifications/nosql/)
and [Jakarta Data](https://jakarta.ee/specifications/data/), into a Quarkus project using the Quarkus JNoSQL Extension.

This extension supports JNoSQL and facilitates using NoSQL databases in your Quarkus applications.

:information_source: **Recommended Quarkus version: `3.2.2.Final` or higher**.

## Getting Started

To use this extension, add the Quarkus JNoSQL Database extension that you need to your build file.For instance, with
Maven, include the following dependency in your POM file:

```xml

<dependency>
    <groupId>io.quarkiverse.jnosql</groupId>
    <artifactId>quarkus-jnosql-[DATABASE]</artifactId>
    <version>{project-version}</version>
</dependency>
```

Replace `[DATABASE]` with the specific database you want to use. Let see the supported NoSQL databases in the next
section.

And replace `{project-version}` with the latest stable version of the Quarkus JNoSQL Extension.

## Supported NoSQL Databases

The Quarkus JNoSQL extension supports a variety of NoSQL databases, grouped by database model to make it easier to find the integration that best fits your application.

### Document

| Database Vendor                 | Supports Jakarta Data | Provides Codestart | Supports Native Compilation |
|---------------------------------|-----------------------|--------------------|-----------------------------|
| [MongoDB](#mongodb)             | ✅                     | ✅                  | ✅                           |
| [CouchDB](#couchdb)             | ✅                     | ✅                  | ✅                           |
| [Elasticsearch](#elasticsearch) | ✅                     | ✅                  | ❌                           |
| [Solr](#solr)                   | ✅                     | ✅                  | ✅                           |

### Column

| Database Vendor             | Supports Jakarta Data | Provides Codestart | Supports Native Compilation |
|-----------------------------|-----------------------|--------------------|-----------------------------|
| [Cassandra](#cassandra)     | ✅                     | ✅                  | ✅                           |
| [ScyllaDB](#scylladb)       | ✅                     | ✅                  | ✅                           |

### Key-Value

| Database Vendor             | Supports Jakarta Data | Provides Codestart | Supports Native Compilation |
|-----------------------------|-----------------------|--------------------|-----------------------------|
| [DynamoDB](#dynamodb)       | ✅                     | ✅                  | ✅                           |
| [Hazelcast](#hazelcast)     | ✅                     | ✅                  | ✅                           |
| [Redis](#redis)             | ✅                     | ✅                  | ✅                           |
| [Infinispan](#infinispan)   | ✅                     | ✅                  | Not verified                 |
| [Memcached](#memcached)     | ✅                     | ✅                  | CRUD verified               |
| [Valkey](#valkey)           | ✅                     | ✅                  | ✅                           |

### Graph

| Database Vendor         | Supports Jakarta Data | Provides Codestart | Supports Native Compilation |
|-------------------------|-----------------------|--------------------|-----------------------------|
| [Neo4j](#neo4j)         | ✅                     | ✅                  | ✅                           |
| [Apache TinkerPop](#apache-tinkerpop) | ✅                | ❌                  | Depends on the provider      |

### Time Series

| Database Vendor             | Supports Jakarta Data | Provides Codestart | Supports Native Compilation |
|-----------------------------|-----------------------|--------------------|-----------------------------|
| [InfluxDB](#influxdb)       | ✅                     | ✅                  | ✅                           |
| [Apache IoTDB](#apache-iotdb) | ✅                   | ✅                  | ❌                           |
| [QuestDB](#questdb)         | ✅                     | ✅                  | ❌                           |

### Vector

| Database Vendor         | Supports Jakarta Data | Provides Codestart | Supports Native Compilation |
|-------------------------|-----------------------|--------------------|-----------------------------|
| [Qdrant](#qdrant)       | ✅                     | ✅                  | Not verified                |
| [Milvus](#milvus)       | ✅                     | ✅                  | Not verified                |
| [Weaviate](#weaviate)   | ✅                     | ✅                  | Not verified                |

### Multi-model

| Database Vendor                 | Supported NoSQL Type        | Supports Jakarta Data | Provides Codestart | Supports Native Compilation |
|---------------------------------|-----------------------------|-----------------------|--------------------|-----------------------------|
| [ArangoDB](#arangodb)           | Document and Key-Value      | ✅                     | ✅                  | ✅                           |
| [Oracle NoSQL](#oracle-nosql)   | Document and Key-Value      | ✅                     | ✅                  | ✅                           |

## Create your Quarkus JNoSQL Project using Extension Codestarts

The easiest way to get started with Quarkus JNoSQL Extension is by using the code start provided by the extension. This
code start will generate a Quarkus project with the necessary dependencies and configurations for using JNoSQL with your
chosen NoSQL database.

You can use the Quarkus CLI to create a new project passing the Quarkus JNoSQL Extension that you want. It'll create the
project with all required dependencies and configurations automatically. For example, to create a project using Quarkus
JNoSQL MongoDB Extension, you can run:

```bash
quarkus create app --extensions=jnosql-mongodb
```

Here are the available Quarkus JNoSQL Extensions that you can use with the `quarkus create app` command, grouped by database model:

### Document

| Database Vendor                 | Command                                                |
|---------------------------------|--------------------------------------------------------|
| [MongoDB](#mongodb)             | `quarkus create app --extensions=jnosql-mongodb`       |
| [CouchDB](#couchdb)             | `quarkus create app --extensions=jnosql-couchdb`       |
| [Elasticsearch](#elasticsearch) | `quarkus create app --extensions=jnosql-elasticsearch` |
| [Solr](#solr)                   | `quarkus create app --extensions=jnosql-solr`          |

### Column

| Database Vendor             | Command                                                |
|-----------------------------|--------------------------------------------------------|
| [Cassandra](#cassandra)     | `quarkus create app --extensions=jnosql-cassandra`     |
| [ScyllaDB](#scylladb)       | `quarkus create app --extensions=jnosql-scylladb`      |

### Key-Value

| Database Vendor             | Command                                                |
|-----------------------------|--------------------------------------------------------|
| [DynamoDB](#dynamodb)       | `quarkus create app --extensions=jnosql-dynamodb`      |
| [Hazelcast](#hazelcast)     | `quarkus create app --extensions=jnosql-hazelcast`     |
| [Redis](#redis)             | `quarkus create app --extensions=jnosql-redis`         |
| [Infinispan](#infinispan)   | `quarkus create app --extensions=jnosql-infinispan`    |
| [Memcached](#memcached)     | `quarkus create app --extensions=jnosql-memcached`     |
| [Valkey](#valkey)           | `quarkus create app --extensions=jnosql-valkey`        |

### Graph

| Database Vendor         | Command                                                |
|-------------------------|--------------------------------------------------------|
| [Neo4j](#neo4j)         | `quarkus create app --extensions=jnosql-neo4j`         |
| [Apache TinkerPop](#apache-tinkerpop) | `quarkus create app --extensions=jnosql-tinkerpop` |

### Time Series

| Database Vendor             | Command                                                |
|-----------------------------|--------------------------------------------------------|
| [InfluxDB](#influxdb)       | `quarkus create app --extensions=jnosql-influxdb`      |
| [Apache IoTDB](#apache-iotdb) | `quarkus create app --extensions=jnosql-iotdb`       |
| [QuestDB](#questdb)         | `quarkus create app --extensions=jnosql-questdb`       |

### Vector

| Database Vendor         | Command                                                |
|-------------------------|--------------------------------------------------------|
| [Qdrant](#qdrant)       | `quarkus create app --extensions=jnosql-qdrant`        |
| [Milvus](#milvus)       | `quarkus create app --extensions=jnosql-milvus`        |
| [Weaviate](#weaviate)   | `quarkus create app --extensions=jnosql-weaviate`      |

### Multi-model

| Database Vendor               | Command                                                 |
|-------------------------------|---------------------------------------------------------|
| [ArangoDB](#arangodb)         | `quarkus create app --extensions=jnosql-arangodb`       |
| [Oracle NoSQL](#oracle-nosql) | `quarkus create app --extensions=jnosql-oracle-nosql`   |


Or you could create it on by downloading the scaffolding project from the [code.quarkus.io](https://code.quarkus.io/?extension-search=jnosql) and selecting the JNoSQL extension for your desired NoSQL database.

## Manually adding Quarkus JNoSQL Extension to your project

There are a variety of NoSQL databases, each with its own unique features and capabilities. See the section [Supported NoSQL Databases](#supported-nosql-databases), select the one that fits your needs, and then follow the instructions below to manually add the Quarkus JNoSQL Extension to your project.

> :memo: **IMPORTANT:** The Quarkus JNoSQL extensions require **Java 21** or a newer supported Java version, because the generated JNoSQL Lite metadata requires it. Make sure your Maven or Gradle project compiles with a Java 21+ release and [enable the annotation processor execution](#enabling-the-jnosql-mapping-lite-annotation-processor).

### Java 21 requirement

- The Eclipse JNoSQL 2.0.0-M2 Lite annotation processors generate metadata that requires Java 21.
- The extensions declare `minimum-java-version: 21` in their extension metadata, so Quarkus tooling can warn about incompatible projects.
- The Quarkus tooling does not override the Java version you select. Choose Java 21 or newer when creating the project (for example, `quarkus create app --java=21`), and keep your build configuration consistent (`maven.compiler.release` / `<release>` in Maven, `java.toolchain.languageVersion` or `options.release` in Gradle).
- The Eclipse JNoSQL dependency version (`jnosql.version`, currently `2.0.0-M2`) is independent of the Quarkus JNoSQL extension version.

## Enabling the JNoSQL Mapping Lite Annotation Processor

The Quarkus JNoSQL Extensions use the annotation processor provided by the `org.eclipse.jnosql.lite:mapping-lite-processor` dependency.

This annotation processor generates the required implementation classes used by CDI during build-time processing and AOT compilation.

All processors belong to the same `mapping-lite-processor` artifact; no additional processor dependency is required. It registers five processors:

| Processor | Responsibility |
|---|---|
| `org.eclipse.jnosql.lite.mapping.MappingProcessor` | Generates entity, embeddable and projection metadata (replaces the former `EntityProcessor`). |
| `org.eclipse.jnosql.lite.mapping.repository.RepositoryProcessor` | Generates the Jakarta Data repository implementations. |
| `org.eclipse.jnosql.lite.mapping.RepositoryMetadataProcessor` | Generates the repository metadata. |
| `org.eclipse.jnosql.lite.mapping.converter.AutoApplyConverterProcessor` | Generates the metadata of automatically applied converters. |
| `org.eclipse.jnosql.lite.mapping.events.LifecycleEventTypesProcessor` | Generates the typed lifecycle event metadata. |

The processors are discovered automatically through `META-INF/services/javax.annotation.processing.Processor` when the artifact is on the annotation processor path, so an explicit processor list is optional. If your build restricts the processors explicitly (`<annotationProcessors>` in Maven or `-processor` in Gradle), list all five.

Declaring the processor explicitly in the compiler configuration makes the build more predictable, especially when the project uses explicit annotation processor configuration.

Before setting the processor version, check the latest [org.eclipse.jnosql.lite:mapping-lite-processor` version on Maven Central](https://search.maven.org/artifact/org.eclipse.jnosql.lite/mapping-lite-processor).

To ensure that the annotation processor is executed during the build process, you need to configure your build tool ([Maven](#maven) or [Gradle](#gradle)) accordingly.

### Maven

When using Maven, configure the `maven-compiler-plugin` with the JNoSQL Lite annotation processors explicitly.

The following example enables parameter metadata, sets the Java release version, and registers the five JNoSQL Lite processors:

```xml
<project>
  <!-- skipping other elements -->
  <build>
      <plugins>
          <!-- skipping other plugins -->
          <plugin>
              <artifactId>maven-compiler-plugin</artifactId>
              <version>${compiler-plugin.version}</version>
              <configuration>
                  <release>${maven.compiler.release}</release>
                  <parameters>true</parameters>
                  <annotationProcessors>
                      <annotationProcessor>org.eclipse.jnosql.lite.mapping.MappingProcessor</annotationProcessor>
                      <annotationProcessor>org.eclipse.jnosql.lite.mapping.repository.RepositoryProcessor</annotationProcessor>
                      <annotationProcessor>org.eclipse.jnosql.lite.mapping.RepositoryMetadataProcessor</annotationProcessor>
                      <annotationProcessor>org.eclipse.jnosql.lite.mapping.converter.AutoApplyConverterProcessor</annotationProcessor>
                      <annotationProcessor>org.eclipse.jnosql.lite.mapping.events.LifecycleEventTypesProcessor</annotationProcessor>
                  </annotationProcessors>
                  <annotationProcessorPaths>
                      <path>
                          <groupId>org.eclipse.jnosql.lite</groupId>
                          <artifactId>mapping-lite-processor</artifactId>
                          <version>${jnosql-lite-processor.version}</version>
                      </path>
                  </annotationProcessorPaths>
              </configuration>
          </plugin>
          <!-- skipping other plugins -->
      </plugins>
  </build>
  <!-- skipping other elements -->
</project>
```

The properties used in this example, such as `${compiler-plugin.version}`, `${maven.compiler.release}`, and `${jnosql-lite-processor.version}`, should be defined according to your project setup.

Replace `${jnosql-lite-processor.version}` with the latest available version from Maven Central when configuring your project.

### Gradle

The target build tool for the Quarkus JNoSQL Extension is Maven. However, if you are using Gradle, you should also make sure that the JNoSQL Lite annotation processor is available during compilation.

The processor is provided by the `org.eclipse.jnosql.lite:mapping-lite-processor` dependency.

Before setting the processor version, check the latest available [`org.eclipse.jnosql.lite:mapping-lite-processor` on Maven Central](https://central.sonatype.com/artifact/org.eclipse.jnosql.lite/mapping-lite-processor).

> :memo: **IMPORTANT:** Exclude `jnosql-mapping-reflection` from the application classpath, not from the annotation processor path. See [Reflection-free mapping](#reflection-free-mapping).

#### Groovy DSL (build.gradle):
```groovy
dependencies {
  annotationProcessor "org.eclipse.jnosql.lite:mapping-lite-processor:${jnosqlLiteProcessorVersion}"
}

// Exclude the reflection-based metadata implementation from the application classpath.
// The isolated annotationProcessor path does not need it.
configurations.matching { it.name in ['compileClasspath', 'runtimeClasspath', 'testCompileClasspath', 'testRuntimeClasspath'] }.configureEach {
  exclude group: 'org.eclipse.jnosql.mapping', module: 'jnosql-mapping-reflection'
}

tasks.withType(JavaCompile).configureEach {
  options.compilerArgs += [
          "-processor",
          "org.eclipse.jnosql.lite.mapping.MappingProcessor,org.eclipse.jnosql.lite.mapping.repository.RepositoryProcessor,org.eclipse.jnosql.lite.mapping.RepositoryMetadataProcessor,org.eclipse.jnosql.lite.mapping.converter.AutoApplyConverterProcessor,org.eclipse.jnosql.lite.mapping.events.LifecycleEventTypesProcessor"
  ]
}
```

#### Kotlin DSL (build.gradle.kts):
```kotlin
dependencies {
  annotationProcessor("org.eclipse.jnosql.lite:mapping-lite-processor:${jnosqlLiteProcessorVersion}")
}

// Exclude the reflection-based metadata implementation from the application classpath.
// The isolated annotationProcessor path does not need it.
configurations.matching { it.name in listOf("compileClasspath", "runtimeClasspath", "testCompileClasspath", "testRuntimeClasspath") }.configureEach {
  exclude(
    group = "org.eclipse.jnosql.mapping",
    module = "jnosql-mapping-reflection"
  )
}

tasks.withType < JavaCompile > ().configureEach {
  options.compilerArgs.addAll(
    listOf(
      "-processor",
      "org.eclipse.jnosql.lite.mapping.MappingProcessor,org.eclipse.jnosql.lite.mapping.repository.RepositoryProcessor,org.eclipse.jnosql.lite.mapping.RepositoryMetadataProcessor,org.eclipse.jnosql.lite.mapping.converter.AutoApplyConverterProcessor,org.eclipse.jnosql.lite.mapping.events.LifecycleEventTypesProcessor"
    )
  )
}
```

The `jnosqlLiteProcessorVersion` variable should be defined according to your project setup.

Replace it with the latest available version from Maven Central when configuring your project.

### Reflection-free mapping

Quarkus JNoSQL uses the metadata generated by JNoSQL Lite at compile time. The reflection-based implementation (`org.eclipse.jnosql.mapping:jnosql-mapping-reflection`) must not be on the application classpath: when both are present, `EntitiesMetadata`, `RepositoriesMetadata` and `LifecycleEventHandler` become ambiguous CDI beans and the application fails with an `AmbiguousResolutionException`.

- The Quarkus JNoSQL extensions already exclude `jnosql-mapping-reflection` from their `mapping-lite-processor` dependency, so applications using only the extensions need no extra configuration.
- `mapping-lite-processor` 2.0.0-M2 depends on `jnosql-mapping-core`, which in turn brings `jnosql-mapping-reflection`. If you declare `mapping-lite-processor` yourself as a regular application dependency (for example `provided`/`compile` scope), Maven does not apply the exclusions of the extensions, so you must exclude it:

```xml
<dependency>
    <groupId>org.eclipse.jnosql.lite</groupId>
    <artifactId>mapping-lite-processor</artifactId>
    <version>${jnosql-lite-processor.version}</version>
    <exclusions>
        <exclusion>
            <groupId>org.eclipse.jnosql.mapping</groupId>
            <artifactId>jnosql-mapping-reflection</artifactId>
        </exclusion>
    </exclusions>
</dependency>
```

- The application classpath and the annotation processor path are separate. The processor path (`annotationProcessorPaths` in Maven, `annotationProcessor` in Gradle) is isolated from the application classpath, so no exclusion is needed there.

## Supported Jakarta Data and Jakarta NoSQL capabilities

The following integration scenarios are covered by the MongoDB integration tests, which run with the JNoSQL Lite generated metadata:

- **Asynchronous repository queries:** `@Find` methods returning `CompletionStage` or `CompletableFuture` execute through the default JNoSQL asynchronous executor.
- **Typed CDI lifecycle events:** observers of Jakarta Data events such as `PreInsertEvent<Entity>` and `PostInsertEvent<Entity>` receive the typed event.
- **Automatically applied converters:** a `@Converter(autoApply = true)` `AttributeConverter` is applied to matching attributes when persisting and reading entities.
- **Repository projections:** `@Projection` records returned from repository methods are mapped from the generated projection metadata.

> :warning: **Known limitation (JNoSQL Lite 2.0.0-M2):** an `@Insert` method returning `CompletableFuture<Entity>` fails with a `ClassCastException`. Only asynchronous `@Find` methods returning `CompletionStage` or `CompletableFuture` have been validated. This is an upstream Eclipse JNoSQL Lite issue and is not worked around by Quarkus JNoSQL.

## Using Jakarta NoSQL and Jakarta Data with Quarkus JNoSQL

Once you have added the Quarkus JNoSQL Extension to your project, you can start using it to interact with your NoSQL database. The following steps outline how to create entities and repositories in your Quarkus application:

### Creating entities using JNoSQL annotations

```java
import jakarta.nosql.Column;
import jakarta.nosql.Entity;
import jakarta.nosql.Id;

@Entity
public class TestEntity {

    @Id
    private String id;

    @Column
    private String testField;

    // omitted getters and setters
}
```

### Using Jakarta NoSQL Template

Example using `jakarta.nosql.Template`:

```java
@Inject
// If your NoSQL database supports multiple types,
// you can specify the type using the @Database annotation.

// @Database(DatabaseType.DOCUMENT) for Document databases
// @Database(DatabaseType.COLUMN) for Column databases
// @Database(DatabaseType.GRAPH) for Graph databases
// @Database(DatabaseType.KEY_VALUE) for Key-Value databases
// @Database(DatabaseType.TIMESERIES) for Time Series databases
private Template template;

public void insert(TestEntity entity) {
    template.insert(entity);
}
```

### Using Jakarta Data Repository

For implementations that offer Jakarta Data support, you may create and inject a Jakarta Data Repository:

```java
@Repository
public interface TestEntityRepository extends NoSQLRepository<TestEntity, String> {
}
```

Jakarta Data repositories provide a powerful way to interact with your NoSQL database using a repository pattern.

The interface `org.eclipse.jnosql.mapping.NoSQLRepository` used above extends the `jakarta.data.repository.BasicRepository`, which is a Jakarta Data Repository interface that brings a specialization for NoSQL useful operations, allowing developers to use pre-defined methods.

Also,you can define custom queries using method names or annotations, and the framework will handle the implementation for you. More information about Jakarta Data can be found in the [Jakarta Data Specification](https://jakarta.ee/specifications/data/1.0/).

### Using the Jakarta Data Repositories or Jakarta NoSQL Templates in your service

```java
@ApplicationScope
class TestEntityService {

    @Inject
    // If your NoSQL database supports multiple types,
    // you can specify the type using the @Database annotation.

    // @Database(DatabaseType.DOCUMENT) for Document databases
    // @Database(DatabaseType.COLUMN) for Column databases
    // @Database(DatabaseType.GRAPH) for Graph databases
    // @Database(DatabaseType.KEY_VALUE) for Key-Value databases
    // @Database(DatabaseType.TIMESERIES) for Time Series databases
    Template template;

    @Inject
    // If your NoSQL database supports multiple types,
    // you can specify the type using the @Database annotation.

    // @Database(DatabaseType.DOCUMENT) for Document databases
    // @Database(DatabaseType.COLUMN) for Column databases
    // @Database(DatabaseType.GRAPH) for Graph databases
    // @Database(DatabaseType.KEY_VALUE) for Key-Value databases
    // @Database(DatabaseType.TIMESERIES) for Time Series databases
    TestEntityRepository repository;

    public void insertViaRepository(TestEntity entity) {
        repository.save(entity);
    }

    public void insertViaTemplate(TestEntity entity) {
        template.insert(entity);
    }

}
```

Now, you can use the `TestEntityService` to perform CRUD operations on your `TestEntity` objects using the repository.

That's it! You have successfully set up a Quarkus application with the Quarkus JNoSQL Extension, allowing you to interact with your NoSQL database using Jakarta NoSQL and Jakarta Data.

Next, we provide more instructions for each supported database.

## Document Databases

### MongoDB

<img src="https://jnosql.github.io/img/logos/mongodb.png" alt="MongoDB Project" align="center" width="25%" height="25%"/>

https://www.mongodb.com/[MongoDB] is a free and open-source cross-platform document-oriented database program.
Classified as a NoSQL database program, MongoDB uses JSON-like documents with schemas.

This driver provides support for the *Document* NoSQL API.

It supports **Jakarta Data**.

Add the MongoDB dependency to your project's `pom.xml`:

```xml

<dependency>
    <groupId>io.quarkiverse.jnosql</groupId>
    <artifactId>quarkus-jnosql-mongodb</artifactId>
</dependency>
```

To define the **Document** database's name, you need to add the following info in your `application.properties`:

```properties
jnosql.document.database=my-database-name
```

For specific configuration details, please refer to the [MongoDB Quarkus extension](https://quarkus.io/guides/mongodb).

### CouchDB

<img src="https://www.jnosql.org/img/logos/couchdb.png" alt="CouchDB" align="center" width="25%" height="25%"/>

The [CouchDB](https://couchdb.apache.org/) driver provides an API integration between Java and the database through a
standard communication level.

This driver provides support for the *Document* NoSQL API.

It supports **Jakarta Data**.

Add the CouchDB dependency to your project's `pom.xml`:

```xml

<dependency>
    <groupId>io.quarkiverse.jnosql</groupId>
    <artifactId>quarkus-jnosql-couchdb</artifactId>
</dependency>
```

To define the **Document** database's name, you need to add the following info in your `application.properties`:

```properties
jnosql.document.database=my-database-name
```

For specific configuration details, please refer to
the [CouchDB JNoSQL driver](https://github.com/eclipse/jnosql-databases#couchdb).

### Elasticsearch

<img src="https://jnosql.github.io/img/logos/elastic.svg" alt="Elasticsearch Project" align="center" width="25%" height="25%"/>

[Elasticsearch](https://www.elastic.co/) is a search engine based on Lucene.  
It provides a distributed, multitenant-capable full-text search engine with an HTTP web interface and schema-free JSON
documents.  
Elasticsearch is developed in Java and is released as open source under the terms of the Apache License. Elasticsearch
is the most popular enterprise search engine followed by Apache Solr, also based on Lucene.

This driver provides support for the *Document* NoSQL API.

It supports **Jakarta Data**.

:information_source: **It does not support native compilation, unfortunately.**

Add the Elasticsearch dependency to your project's `pom.xml`:

```xml

<dependency>
    <groupId>io.quarkiverse.jnosql</groupId>
    <artifactId>quarkus-jnosql-elasticsearch</artifactId>
</dependency>
```

To define the **Document** database's name, you need to add the following info in your `application.properties`:

```properties
jnosql.document.database=my-database-name
```

Please refer to
the [Elasticsearch Quarkus extension](https://quarkus.io/guides/elasticsearch#using-the-elasticsearch-java-client) for
specific configuration details.

### Solr

<img src="https://jnosql.github.io/img/logos/solr.svg" alt="Apache Solr Project" align="center" width="20%" height="20%"/>

[Solr](https://solr.apache.org/) is an open-source enterprise-search platform, written in Java, from the Apache Lucene
project.
Its major features include full-text search, hit highlighting, faceted search, real-time indexing, dynamic clustering,
database integration, NoSQL features and rich document (e.g., Word, PDF) handling.
Providing distributed search and index replication, Solr is designed for scalability and fault tolerance.
Solr is widely used for enterprise search and analytics use cases and has an active development community and regular
releases.

This driver provides support for the *Document* NoSQL API.

It supports **Jakarta Data**.

Add the Quarkus JNoSQL Solr dependency to your project's `pom.xml`:

```xml

<dependency>
    <groupId>io.quarkiverse.jnosql</groupId>
    <artifactId>quarkus-jnosql-solr</artifactId>
</dependency>
```

For specific configuration details, please refer to
the [Solr JNoSQL driver](https://github.com/eclipse/jnosql-databases#solr).

## Column Databases

### Cassandra

<img src="https://jnosql.github.io/img/logos/cassandra.png" alt="Apache Cassandra Project" align="center" width="25%" height="25%"/>

[Apache Cassandra](https://cassandra.apache.org/) is a free and open-source distributed database management system
designed to handle large amounts of data across many commodity servers, providing high availability with no single point
of failure.

This driver provides support for the *Column* NoSQL API.

It supports **Jakarta Data**.

Add the Cassandra dependency to your project's `pom.xml`:

```xml

<dependency>
    <groupId>io.quarkiverse.jnosql</groupId>
    <artifactId>quarkus-jnosql-cassandra</artifactId>
</dependency>
```

To define the **Column** database's name, you need to add the following info in your `application.properties`:

```properties
jnosql.column.database=my-database-name
```

Please refer to the [Cassandra Quarkus extension](https://quarkus.io/guides/cassandra) for specific configuration
details.

### ScyllaDB

[ScyllaDB](https://www.scylladb.com/) provides the **Column** API, Jakarta NoSQL `Template`,
and generated **Jakarta Data** repositories for POJOs and records.

```xml
<dependency>
    <groupId>io.quarkiverse.jnosql</groupId>
    <artifactId>quarkus-jnosql-scylladb</artifactId>
</dependency>
```

The extension uses `org.eclipse.jnosql.databases:jnosql-scylladb` at the project's managed
JNoSQL version, currently 1.1.19. This driver depends on `com.scylladb:java-driver-core`
and `com.scylladb:java-driver-query-builder:4.19.2.1`, not the Cassandra Quarkus client.
The ScyllaDB Java driver retains the `com.datastax.oss.driver` Java package names.
Do not add the Cassandra extension/client alongside it: the two clients contain overlapping classes.

Configure the keyspace and native driver's connection settings in `application.properties`:

```properties
jnosql.column.database=developers
jnosql.scylladb.host.1=localhost
jnosql.scylladb.port=9042
jnosql.scylladb.data.center=datacenter1
```

Additional contact points use `jnosql.scylladb.host.2`, `.3`, and so on; the configured port
applies to all of them. The port defaults to `9042` and the local data center to `datacenter1`.
Optional settings are `jnosql.scylladb.name` (application name), `jnosql.scylladb.user`,
and `jnosql.scylladb.password`. Configure the data center to match your cluster.

Provision keyspaces and tables before accessing them. Alternatively, the JNoSQL driver
executes `jnosql.scylladb.query.*` startup statements, sorted lexicographically by key:

```properties
jnosql.scylladb.query.000=CREATE KEYSPACE IF NOT EXISTS developers WITH replication = {'class': 'NetworkTopologyStrategy', 'replication_factor': 1};
jnosql.scylladb.query.001=CREATE TABLE IF NOT EXISTS developers.developer ("_id" text PRIMARY KEY, name text, language text);
```

This single-node replication example is for development; choose production replication
according to your topology. Mapping does not generate the schema. Use the standard JNoSQL
mapping-lite annotation processor described above for entities and Jakarta Data repositories.
This does not imply support for the driver's separate portable-CDI-extension repository API.

The extension delegates connection, query, serialization and retry behavior to JNoSQL and
the ScyllaDB client. CDI shares one configured factory and one Column manager/session;
shutdown closes the managed session. Inject `ScyllaDBColumnManager` with
`@Database(DatabaseType.COLUMN)` for low-level operations. Managers created manually through
`ScyllaDBColumnManagerFactory.apply(keyspace)` must be closed by their caller.

A Java codestart is available with `quarkus create app --extensions=jnosql-scylladb`.
Its tests and the extension tests use the upstream JNoSQL 1.1.19 image
`scylladb/scylla:2026.3.1`, one shard, 1 GB of memory, and Testcontainers' dynamically mapped
host and CQL port. Docker is required; neither test setup substitutes Cassandra for ScyllaDB.

Native compilation and Column, Template and repository CRUD have been verified with
Mandrel 25.0.4.1 in a Linux container. The extension uses the ScyllaDB client's bundled
native metadata and defers `MetadataManager` initialization so its default contact point
is resolved at runtime. It does not copy Cassandra-specific native configuration.

## Key-Value Databases

### Jakarta Data BasicRepository Support for Key-Value Databases

Eclipse JNoSQL supports basic [Jakarta Data](https://jakarta.ee/specifications/data/) repository operations for
key-value databases. A repository interface can simply extend `BasicRepository` without declaring additional methods:

```java
@Repository
public interface PersonRepository
        extends BasicRepository<Person, String> {
}
```

```java
@Inject
PersonRepository repository;

repository.save(person);

Optional<Person> result = repository.findById(id);

boolean exists = repository.findById(id).isPresent();

repository.deleteById(id);
```

Verified with integration tests against DynamoDB, Hazelcast, Infinispan, Memcached, Redis and Valkey, using Jakarta Data
1.0.1 and Eclipse JNoSQL 1.2.0:

| `BasicRepository` method        | Behavior                                                         |
|---------------------------------|------------------------------------------------------------------|
| `save(entity)`                  | ✅ Inserts, or updates when the identifier already exists         |
| `saveAll(entities)`             | ✅ Saves each entity by identifier                                |
| `findById(id)`                  | ✅ Returns an `Optional`, empty when the key does not exist       |
| `deleteById(id)`                | ✅ Removes the entry; an unknown key is a no-op                   |
| `delete(entity)`                | ✅ Removes the entry using the entity identifier                  |
| `deleteAll(entities)`           | ✅ Removes the entry of each given entity                         |
| `findAll()`                     | ❌ Throws `UnsupportedOperationException`                         |
| `findAll(PageRequest, Order)`   | ❌ Throws `UnsupportedOperationException`                         |

Jakarta Data 1.0.1 `BasicRepository` does not declare `existsById`; use `findById(id).isPresent()`.

#### Limitations

- Key-value access is centered on entity identifiers.
- Extending `BasicRepository` does not guarantee that every inherited operation is implemented by every key-value
  provider.
- Arbitrary derived queries against non-key attributes are outside the documented key-value repository capabilities;
  do not assume Jakarta Data's general query capabilities.
- Unsupported inherited operations retain their existing failure behavior (`UnsupportedOperationException`).
- DynamoDB exposes more than one database type, so inject the repository with `@Database(DatabaseType.KEY_VALUE)`.

See also [Jakarta NoSQL](https://jakarta.ee/specifications/nosql/) and [Eclipse JNoSQL](https://www.jnosql.org/).

### DynamoDB

<img src="https://user-images.githubusercontent.com/6509926/70553550-f033b980-1b40-11ea-9192-759b3b1053b3.png" align="center" width="25%" height="25%"/>

[Amazon DynamoDB](https://aws.amazon.com/dynamodb/) is a fully managed, serverless, key-value and document NoSQL
database designed to run high-performance applications at any scale. DynamoDB offers built-in security, continuous
backups, automated multi-Region replication, in-memory caching, and data import and export tools.

This driver has support for two NoSQL API types: *Key-Value*.

Add the DynamoDB dependency to your project's `pom.xml`:

```xml

<dependency>
    <groupId>io.quarkiverse.jnosql</groupId>
    <artifactId>quarkus-jnosql-dynamodb</artifactId>
</dependency>
```

To define the **Key-Value** database's name, you need to add the following info in your `application.properties`:

```properties
jnosql.keyvalue.database=my-database-name
```

Please refer to
the [DynamoDB Quarkiverse extension](https://quarkiverse.github.io/quarkiverse-docs/quarkus-amazon-services/dev/amazon-dynamodb.html)
for specific configuration details.

### Hazelcast

<img src="https://jnosql.github.io/img/logos/hazelcast.svg" alt="Hazelcast Project" align="center" width="25%" height="25%"/>

[Hazelcast](https://hazelcast.com/) is an open source in-memory data grid based on Java.

This driver provides support for the *Key-Value* NoSQL API.

Add the Hazelcast dependency to your project's `pom.xml`:

```xml

<dependency>
    <groupId>io.quarkiverse.jnosql</groupId>
    <artifactId>quarkus-jnosql-hazelcast</artifactId>
</dependency>
```

To define the **Key-Value** database's name, you need to add the following info in your `application.properties`:

```properties
jnosql.keyvalue.database=my-database-name
```

Please refer to the [Quarkus Hazelcast extension](https://github.com/hazelcast/quarkus-hazelcast-client) for specific
configuration details.

### Redis

<img src="https://www.jnosql.org/img/logos/redis.png" alt="Redis Project" align="center" width="25%" height="25%"/>

[Redis](https://redis.io/) is an open source, in-memory data structure store used as a database, cache, and message
broker.

This driver provides support for the *Key-Value* NoSQL API.

The extension uses the Jedis-based JNoSQL Redis driver directly, sharing a single connection pool across the whole
application.

Add the Redis dependency to your project's `pom.xml`:

```xml

<dependency>
    <groupId>io.quarkiverse.jnosql</groupId>
    <artifactId>quarkus-jnosql-redis</artifactId>
</dependency>
```

To define the **Key-Value** database's name, you need to add the following info in your `application.properties`:

```properties
jnosql.keyvalue.database=my-database-name
```

The connection and the connection pool can be configured through the `jnosql.redis.*` properties, for example:

```properties
jnosql.redis.host=localhost
jnosql.redis.port=6379
jnosql.redis.max.total=50
```

Please refer to
the [JNoSQL Redis driver](https://github.com/eclipse-jnosql/jnosql-databases/?tab=readme-ov-file#redis) for the
complete list of configuration properties.

### Infinispan

[Infinispan](https://infinispan.org/) supports the JNoSQL **Key-Value** API through
`org.eclipse.jnosql.databases:jnosql-infinispan`. The extension provides CDI injection of
`BucketManager`, `BucketManagerFactory`, and Jakarta NoSQL `Template`, including POJO and record mapping.
Only key-based `BasicRepository` operations are supported; see [Jakarta Data BasicRepository Support for Key-Value Databases](#jakarta-data-basicrepository-support-for-key-value-databases).

```xml
<dependency>
    <groupId>io.quarkiverse.jnosql</groupId>
    <artifactId>quarkus-jnosql-infinispan</artifactId>
</dependency>
```

For an embedded, local cache, add these settings to `application.properties`:

```properties
jnosql.keyvalue.database=people
jnosql.infinispan.config=infinispan.xml
```

Create `src/main/resources/infinispan.xml` with a cache whose name matches the database:

```xml
<infinispan xmlns="urn:infinispan:config:16.0">
    <cache-container name="jnosql">
        <local-cache name="people"/>
    </cache-container>
</infinispan>
```

The codestart includes this configuration and runs without an external server or Docker.
Infinispan loads the XML from the classpath first, then from the filesystem; an absolute path such as
`jnosql.infinispan.config=/etc/my-app/infinispan.xml` can be used for external configuration.
Missing or invalid XML fails instead of silently creating a default cache.
No Quarkus-specific XML parser or cache implementation is introduced.

The property is passed to the driver's actual configuration API:

```java
Settings settings = Settings.builder()
        .put(InfinispanConfigurations.CONFIG, "infinispan.xml")
        .build();
```

Here `Settings` is `org.eclipse.jnosql.communication.Settings` and `InfinispanConfigurations` is
`org.eclipse.jnosql.databases.infinispan.communication.InfinispanConfigurations`.
For normal Quarkus use, configure properties and inject the manager or template rather than creating another factory.

The driver's `jnosql.infinispan.host.*` (or generic `jnosql.host.*`) settings select Hot Rod and
**take precedence over XML**. Do not set host properties for local XML mode.
Without hosts or XML, the driver creates its default embedded container; it does not define the application's named caches.
Remote mode is delegated unchanged to JNoSQL, but is not covered by this extension's local-cache tests.

The embedded stack uses `org.infinispan:infinispan-bom:16.2.3`, aligning core, commons, Hot Rod,
and counter API at 16.2.3 and ProtoStream at 6.0.9. Updating core alone while retaining
Quarkus-managed commons 16.0.15 causes `NoClassDefFoundError: MemoryMonitor`.

When adding this extension to an existing application, import the Infinispan BOM **before**
the Quarkus BOM in your application's `dependencyManagement`:

```xml
<dependency>
    <groupId>org.infinispan</groupId>
    <artifactId>infinispan-bom</artifactId>
    <version>16.2.3</version>
    <type>pom</type>
    <scope>import</scope>
</dependency>
```

Dependency management in an application overrides transitive extension dependencies.
The codestart supplies explicit overrides because Quarkus's POM merger places its BOM first.
Keep the codestart's ProtoStream version aligned with the Infinispan BOM when upgrading.
Micrometer core is included because the 16.2 metrics factory references its API during native
linking; this does not install a Prometheus registry or enable metrics collection.

The driver's obsolete shaded `infinispan-embedded` 9.x dependency is excluded. The extension shares one driver factory.
It delegates shutdown to `factory.close()`, which is a **no-op in JNoSQL 1.1.19**: embedded container shutdown
and dev-mode reload cleanup remain upstream limitations. Native local-XML cache read/write,
POJO/record mapping, and concurrent operations have been exercised with Mandrel 25.0.4.1;
remote and clustered native configurations remain unverified.

See the [JNoSQL Infinispan driver](https://github.com/eclipse-jnosql/jnosql-databases/tree/1.1.19/jnosql-infinispan)
for the underlying configuration API.

### Memcached

[Memcached](https://memcached.org/) is an in-memory, cache-oriented **Key-Value** store.
The extension uses `org.eclipse.jnosql.databases:jnosql-memcached` and the existing JNoSQL
`BucketManager` and Jakarta NoSQL `Template` programming model.

```xml
<dependency>
    <groupId>io.quarkiverse.jnosql</groupId>
    <artifactId>quarkus-jnosql-memcached</artifactId>
</dependency>
```

A Java codestart is provided:

```bash
quarkus create app --extensions=jnosql-memcached
```

Configure a logical bucket name and the numbered host list in `application.properties`:

```properties
jnosql.keyvalue.database=people
jnosql.memcached.host.1=localhost:11211
```

Additional servers use `jnosql.memcached.host.2`, `.3`, and so on, each with a `host:port` value.
These are the host-prefix entries read by the JNoSQL driver's `MemcachedConfigurations.HOST`.
The bucket name namespaces keys; it does not create a durable database.
The codestart tests use `memcached:latest`, port `11211`, and Testcontainers' default wait strategy,
overriding the host entry with the container's dynamically mapped address.

The driver's default object serialization requires stored entities to implement `java.io.Serializable`.
The extension adapts the client's deserialization class lookup to Quarkus's application class loader;
the driver's serialization format is unchanged.
Use key-based store, retrieve, and delete operations; do not assume durable persistence,
queries, ordering, secondary indexes, or transactions. Only key-based `BasicRepository` operations
are supported; see [Jakarta Data BasicRepository Support for Key-Value Databases](#jakarta-data-basicrepository-support-for-key-value-databases).

Native compilation and entity CRUD through `Template` and `BucketManager` have been verified
with Mandrel 25.0.4.1 in a Linux container. The extension includes spymemcached's optional
`com.codahale.metrics:metrics-core:3.0.1` dependency for native linking and initializes its
random-seed holder at runtime.

The extension registers entity hierarchies, `String`, and `ArrayList` for native Java serialization.
Additional concrete types stored through `BucketManager`, or used in polymorphic fields and
other collection implementations, may require explicit
`@RegisterForReflection(serialization = true, targets = {...})` registration.

**Driver limitation:** in JNoSQL 1.1.18, the Memcached factory's `close()` is a no-op.
The extension shares one factory and delegates shutdown to the driver, but the driver does not
shut down its client. This can retain client threads across application reloads.

### Valkey

[Valkey](https://valkey.io/) is an open source, in-memory data structure store used as a database, cache, and message
broker. It is wire-compatible with Redis.

This driver provides support for the *Key-Value* NoSQL API.

The extension uses the JNoSQL Valkey driver directly, sharing a single connection pool across the whole application.

Add the Valkey dependency to your project's `pom.xml`:

```xml

<dependency>
    <groupId>io.quarkiverse.jnosql</groupId>
    <artifactId>quarkus-jnosql-valkey</artifactId>
</dependency>
```

To define the **Key-Value** database's name, you need to add the following info in your `application.properties`:

```properties
jnosql.keyvalue.database=my-database-name
```

The connection and the connection pool can be configured through the `jnosql.valkey.*` properties, for example:

```properties
jnosql.valkey.host=localhost
jnosql.valkey.port=6379
jnosql.valkey.max.total=50
```

Please refer to
the [JNoSQL Valkey driver](https://github.com/eclipse-jnosql/jnosql-databases/?tab=readme-ov-file#valkey) for the
complete list of configuration properties.

## Graph Databases

### Neo4j

<img src="https://jnosql.github.io/img/logos/neo4j.png" alt="Neo4J Project" align="center" width="25%" height="25%"/>

[Neo4J](https://neo4j.com/) is a highly scalable, native graph database designed to manage complex relationships in
data. It enables developers to build applications that leverage the power of graph traversal, pattern matching, and
high-performance querying using the **Cypher** query language.

This API provides support for **Graph** database operations, including entity persistence, query execution via Cypher,
and relationship traversal.

:information_source: This extension is using the **org.eclipse.jnosql.databases:jnosql-neo4j:1.1.7-SNAPSHOT**

Add the Quarkus JNoSQL Neo4j dependency to your project's `pom.xml`:

```xml

<dependency>
    <groupId>io.quarkiverse.jnosql</groupId>
    <artifactId>quarkus-jnosql-neo4j</artifactId>
</dependency>
```

Now, you can use the `org.eclipse.jnosql.mapping.graph.GraphTemplate`, a `jakarta.nosql.Template` specialized interface,
to perform CRUD operations on your entities.

* Here's an example of how to use the `jakarta.nosql.Template`:

  ```java
  @Inject
  @Database(DatabaseType.GRAPH)
  protected GraphTemplate template;

  public void insert(TestEntity entity) {
   template.insert(entity);
  }
  ```

For specific configuration details, please refer to
the [Quarkus Neo4j extension](https://docs.quarkiverse.io/quarkus-neo4j/dev/index.html).

### Apache TinkerPop

[Apache TinkerPop](https://tinkerpop.apache.org/) provides a common graph API (`org.apache.tinkerpop.gremlin.structure.Graph`)
implemented by multiple graph database providers.

> The Quarkus JNoSQL TinkerPop extension integrates Eclipse JNoSQL with Apache TinkerPop through CDI. Applications provide
> their own `Graph` implementation, allowing the same integration to work with different TinkerPop-compatible databases.

More details: [Apache TinkerPop documentation](https://tinkerpop.apache.org/docs/current/reference/) and
[Eclipse JNoSQL](https://www.jnosql.org/).

Add the extension:

```xml
<dependency>
    <groupId>io.quarkiverse.jnosql</groupId>
    <artifactId>quarkus-jnosql-tinkerpop</artifactId>
    <version>${quarkus-jnosql.version}</version>
</dependency>
```

The extension has no dependency on any graph database. Add the dependency of the TinkerPop provider you chose; for
example, the ArangoDB provider:

```xml
<dependency>
    <groupId>com.arangodb</groupId>
    <artifactId>arangodb-tinkerpop-provider</artifactId>
    <version>4.0.0</version>
</dependency>
```

#### Providing the Graph

The application owns the `Graph`: it chooses the provider, creates and configures the instance, manages credentials and
closes it. The extension only consumes a CDI `Graph` bean and never creates, replaces or closes one.

```java
@ApplicationScoped
public class GraphProducer {

    @ConfigProperty(name = "app.arangodb.hosts")
    String hosts;

    @Produces
    @ApplicationScoped
    public Graph graph() {
        Configuration configuration = new BaseConfiguration();
        configuration.setProperty("gremlin.graph", "ArangoDBGraph");
        configuration.setProperty("gremlin.arangodb.conf.graph.enableDataDefinition", true);
        configuration.setProperty("gremlin.arangodb.conf.graph.type", "COMPLEX");
        configuration.setProperty("gremlin.arangodb.conf.graph.edgeDefinitions", "knows:[Person]->[Person]");
        configuration.setProperty("gremlin.arangodb.conf.driver.hosts", hosts);
        return GraphFactory.open(configuration);
    }

    public void dispose(@Disposes Graph graph) throws Exception {
        graph.close();
    }
}
```

If no `Graph` bean with the default qualifiers exists, the build fails with a message asking for a CDI producer of
`org.apache.tinkerpop.gremlin.structure.Graph`. There is no fallback graph.

#### Template and repositories

```java
@ApplicationScoped
public class PersonService {

    @Inject
    TinkerpopTemplate template;

    @Inject
    PersonRepository repository;
}
```

Repositories are the driver's own `TinkerPopRepository` interfaces (no `@Repository` annotation), which the extension
registers as CDI beans:

```java
public interface PersonRepository extends TinkerPopRepository<Person, String> {
    List<Person> findByName(String name);
}
```

#### Jakarta Data repositories

Jakarta Data repositories are also supported and use the same application-owned `Graph`:

```java
@Repository
public interface PersonDataRepository extends BasicRepository<Person, String> {

    List<Person> findByName(String name);
}
```

#### Validation and limitations

- The integration is tested against a single real database, **ArangoDB** (`arangodb:3.12.13` via Testcontainers, with
  `arangodb-tinkerpop-provider` 4.0.0). The tests cover injection of the application `Graph` and `TinkerpopTemplate`,
  reading entities, creating edges, traversals, repository queries and the missing-`Graph` failure. Compatibility with other
  TinkerPop providers follows from the TinkerPop API but has not been tested here.
- With the ArangoDB provider, `TinkerpopTemplate.insert` and `TinkerPopRepository.save` fail because the JNoSQL driver
  writes the `_id` property, which that provider reserves. The tests therefore create vertices through the application's
  `Graph` and read them back through JNoSQL. This is a driver/provider interaction, not a limitation of the extension.
- Jakarta Data `@Repository` interfaces are verified against ArangoDB through the application's `Graph`: derived queries such
  as `findByName` work. Id-based operations (`findById`, `deleteById`, `save`) rely on the `_id` property written by the
  JNoSQL driver, which the ArangoDB provider reserves, so they are not covered by the tests with that provider.
- Native compilation depends on the chosen TinkerPop provider: the extension registers the repository proxies and
  reflection it needs, but the provider itself must also support native image.

## Time Series Databases

The Time Series extensions expose `TimeSeriesTemplate` and Jakarta Data repositories generated by the JNoSQL Lite processor
for `DatabaseType.TIME_SERIES`. A repository is declared and injected like this
(see the [JNoSQL Time Series documentation](https://www.jnosql.org/docs/time-series.html)):

```java
@Repository
public interface Metrics extends NoSQLRepository<Metric, Instant> {
}

@Inject
@Database(DatabaseType.TIME_SERIES)
Metrics metrics;
```

Repository behavior verified by the integration tests differs per provider: `insert`, `findById` and derived queries
work on all three; `update` is rejected by InfluxDB and IoTDB and is a no-op on QuestDB; `deleteById` works on IoTDB and is
rejected by InfluxDB and QuestDB. QuestDB ingestion is asynchronous, so a row may take a moment to become queryable.

### InfluxDB

InfluxDB is a time-series database designed to store and query data that changes over time.

This extension provides support for the Eclipse JNoSQL *Time Series* Mapping API and **Jakarta Data**.

Add the InfluxDB dependency to your project's `pom.xml`:

```xml
<dependency>
    <groupId>io.quarkiverse.jnosql</groupId>
    <artifactId>quarkus-jnosql-influxdb</artifactId>
</dependency>
```

Configure the Time Series database and InfluxDB connection in `application.properties`:

```properties
jnosql.timeseries.database=metrics
jnosql.influxdb.url=http://localhost:8181
jnosql.influxdb.token=jnosql-influxdb-test-token
```

### Apache IoTDB

Apache IoTDB is a time-series database designed for IoT data management and analysis.

This extension provides support for the Eclipse JNoSQL *Time Series* Mapping API and **Jakarta Data**.

Add the Apache IoTDB dependency to your project's `pom.xml`:

```xml
<dependency>
    <groupId>io.quarkiverse.jnosql</groupId>
    <artifactId>quarkus-jnosql-iotdb</artifactId>
</dependency>
```

Configure the Time Series database and IoTDB connection in `application.properties`:

```properties
jnosql.timeseries.database=jnosql
jnosql.iotdb.host=localhost
jnosql.iotdb.port=6667
jnosql.iotdb.username=root
jnosql.iotdb.password=root
jnosql.iotdb.enable.redirection=false
```

### QuestDB

QuestDB is a high-performance time-series database designed for fast ingestion and SQL analytics over time-oriented data.

This extension provides support for the Eclipse JNoSQL *Time Series* Mapping API and **Jakarta Data**.

Add the QuestDB dependency to your project's `pom.xml`:

```xml
<dependency>
    <groupId>io.quarkiverse.jnosql</groupId>
    <artifactId>quarkus-jnosql-questdb</artifactId>
</dependency>
```

Configure the Time Series database and QuestDB connection in `application.properties`:

```properties
jnosql.timeseries.database=qdb
jnosql.questdb.url=ws::addr=localhost:9000;
```

## Vector Databases

The Vector extensions integrate the Eclipse JNoSQL *Vector Mapping* API (`VectorTemplate`, `VectorManager`) and share
the `quarkus-jnosql-vector` module, so each one only adds its own driver and configuration.

Select the database name, and optionally the provider, in `application.properties`.
The provider is only required when more than one JNoSQL provider is on the classpath:

```properties
jnosql.vector.database=articles
jnosql.vector.provider=org.eclipse.jnosql.databases.qdrant.communication.QdrantConfiguration
```

Entities need a `DenseVector` field, and, with the Lite annotation processor, a setter for each mapped field:

```java
@Entity
public class Article {

    @Id
    private String id;

    @Column
    private String title;

    @Column
    private DenseVector embedding;

    // getters and setters
}
```

Inject the template and use it to persist and to search by similarity:

```java
@Inject
@Database(DatabaseType.VECTOR)
VectorTemplate template;

template.insert(new Article("1", "Quarkus", DenseVector.of(1f, 0f, 0f, 0f)));

Optional<Article> article = template.find(Article.class, "1");

List<Article> similar = template.search(Article.class)
        .vector(DenseVector.of(1f, 0f, 0f, 0f))
        .where("title").eq("Quarkus")
        .limit(Limit.of(5))
        .result();
```

Jakarta Data repositories are generated by the JNoSQL Lite processor for the `VECTOR` database type, so the same
repository works with every Vector extension:

```java
@Repository
public interface ArticleRepository extends BasicRepository<Article, String> {

    List<Article> findByCategory(String category);
}

@Inject
ArticleRepository repository;
```

The integration tests verify `save` (insert and update), `findById`, `deleteById` and a derived `findByCategory` query
against each database. See the [JNoSQL](https://github.com/eclipse-jnosql/jnosql) and
[Jakarta Data](https://jakarta.ee/specifications/data/) documentation for the repository API. With more than one
Vector provider on the classpath, the provider must be chosen with `jnosql.vector.provider`.

Limitations: only `DenseVector` is exercised by the integration tests of these extensions (other representations depend
on each driver) and native compilation has not been verified. Each extension provides a codestart
(`quarkus create app --extensions=jnosql-qdrant`, `jnosql-milvus` or `jnosql-weaviate`) with an `Article` entity, an
`ArticleRepository` and a test that starts the database with Testcontainers.

### Qdrant

[Qdrant](https://qdrant.tech/) is an open-source vector database. The extension connects through gRPC.

```xml
<dependency>
    <groupId>io.quarkiverse.jnosql</groupId>
    <artifactId>quarkus-jnosql-qdrant</artifactId>
</dependency>
```

```properties
jnosql.qdrant.host=localhost
jnosql.qdrant.port=6334
jnosql.qdrant.collection.distance=COSINE
jnosql.qdrant.collection.vector.size=4
# optional: jnosql.qdrant.api.key, jnosql.qdrant.tls, jnosql.qdrant.timeout (milliseconds)
```

The collection (named after the entity) is created on the first insert when a distance is configured.
Supported distances: `COSINE`, `EUCLID`, `DOT`, `MANHATTAN`. Entities may have a single vector and TTL on save is not supported.

### Milvus

[Milvus](https://milvus.io/) is an open-source vector database.

```xml
<dependency>
    <groupId>io.quarkiverse.jnosql</groupId>
    <artifactId>quarkus-jnosql-milvus</artifactId>
</dependency>
```

```properties
jnosql.milvus.host=localhost
jnosql.milvus.port=19530
jnosql.milvus.collection.metric=COSINE
jnosql.milvus.collection.vector.size=4
# optional: jnosql.milvus.uri, jnosql.milvus.token, jnosql.milvus.tls, jnosql.milvus.timeout,
# jnosql.milvus.consistency, jnosql.milvus.collection.string.max.length
```

Supported metrics: `COSINE`, `EUCLIDEAN`, `INNER_PRODUCT`.
The integration tests use the `milvusdb/milvus:v3.0.4` image, which needs `DEPLOY_MODE=STANDALONE` to run with the embedded etcd.

### Weaviate

[Weaviate](https://weaviate.io/) is an open-source vector database. The client uses both HTTP and gRPC.

```xml
<dependency>
    <groupId>io.quarkiverse.jnosql</groupId>
    <artifactId>quarkus-jnosql-weaviate</artifactId>
</dependency>
```

```properties
jnosql.weaviate.host=localhost
jnosql.weaviate.http.port=8080
jnosql.weaviate.grpc.port=50051
jnosql.weaviate.collection.distance=COSINE
# optional: jnosql.weaviate.api.key, jnosql.weaviate.secure, jnosql.weaviate.timeout
```

Supported distances: `COSINE`, `DOT`, `EUCLIDEAN`, `MANHATTAN`, `HAMMING`.

More details: [JNoSQL Database Drivers](https://github.com/eclipse-jnosql/jnosql-databases/).

## Multi-model Databases

### ArangoDB

<img src="https://jnosql.github.io/img/logos/ArangoDB.png" alt="ArangoDB Project" align="center" width="25%" height="25%" />

[ArangoDB](https://www.arangodb.com/) is a native multi-model database with flexible data models for documents, graphs,
and key-values.
Build high performance applications using a convenient SQL-like query language or JavaScript extensions.

This extension offers support for **Document** and **Key-Value** types. Also, it provides support for **Jakarta Data**
for Document NoSQL Entities.

Add the ArangoDB dependency to your project's `pom.xml`:

```xml

<dependency>
    <groupId>io.quarkiverse.jnosql</groupId>
    <artifactId>quarkus-jnosql-arangodb</artifactId>
    <version>${quarkus-jnosql.version}</version>
</dependency>
```

To define the **Key-Value** database's name, you need to add the following info in your `application.properties`:

```properties
jnosql.keyvalue.database=my-database-name
```

To define the **Document** database's name, you need to add the following info in your `application.properties`:

```properties
jnosql.document.database=my-database-name
```

For specific configuration details, please refer to
the [ArangoDB JNoSQL driver](https://github.com/eclipse/jnosql-databases#arangodb).

### Oracle NoSQL

<img src="https://jnosql.github.io/img/logos/oracle.png" alt="Oracle NoSQL Project" align="center" width="25%" height="25%"/>

[Oracle NoSQL Database](https://www.oracle.com/database/nosql/technologies/nosql/) is a versatile multi-model database
offering flexible data models for documents, graphs, and key-value pairs. It empowers developers to build
high-performance applications using a user-friendly SQL-like query language or JavaScript extensions.

This API provides support for *Document* and *Key-Value* data types.

It supports **Jakarta Data**.

Add the Quarkus JNoSQL Oracle NoSQL dependency to your project's `pom.xml`:

```xml

<dependency>
  <groupId>io.quarkiverse.jnosql</groupId>
  <artifactId>quarkus-jnosql-oracle-nosql</artifactId>
</dependency>
```

For specific configuration details, please refer to
the [Oracle NoSQL JNoSQL driver](https://github.com/eclipse/jnosql-databases#oracle-nosql).

## Contributors ✨

Thanks to these wonderful people ([emoji key](https://allcontributors.org/docs/en/emoji-key)) for their contributions:

<!-- ALL-CONTRIBUTORS-LIST:START - Do not remove or modify this section -->
<!-- prettier-ignore-start -->
<!-- markdownlint-disable -->
<table>
  <tbody>
    <tr>
      <td align="center" valign="top" width="14.28%"><a href="https://github.com/amoscatelli"><img src="https://avatars.githubusercontent.com/u/16684470?v=4?s=100" width="100px;" alt="amoscatelli"/><br /><sub><b>amoscatelli</b></sub></a><br /><a href="https://github.com/quarkiverse/quarkus-jnosql/commits?author=amoscatelli" title="Code">💻</a> <a href="#maintenance-amoscatelli" title="Maintenance">🚧</a> <a href="https://github.com/quarkiverse/quarkus-jnosql/commits?author=amoscatelli" title="Documentation">📖</a></td>
      <td align="center" valign="top" width="14.28%"><a href="https://otaviojava.com/"><img src="https://avatars.githubusercontent.com/u/863011?v=4?s=100" width="100px;" alt="Otávio Santana"/><br /><sub><b>Otávio Santana</b></sub></a><br /><a href="https://github.com/quarkiverse/quarkus-jnosql/commits?author=otaviojava" title="Code">💻</a> <a href="#maintenance-otaviojava" title="Maintenance">🚧</a> <a href="https://github.com/quarkiverse/quarkus-jnosql/commits?author=otaviojava" title="Documentation">📖</a></td>
      <td align="center" valign="top" width="14.28%"><a href="https://link.maxdearruda.com/me"><img src="https://avatars.githubusercontent.com/u/6537623?v=4?s=100" width="100px;" alt="Maximillian Arruda"/><br /><sub><b>Maximillian Arruda</b></sub></a><br /><a href="https://github.com/quarkiverse/quarkus-jnosql/commits?author=dearrudam" title="Code">💻</a> <a href="#maintenance-dearrudam" title="Maintenance">🚧</a> <a href="https://github.com/quarkiverse/quarkus-jnosql/commits?author=dearrudam" title="Documentation">📖</a></td>
      <td align="center" valign="top" width="14.28%"><a href="https://github.com/gastaldi"><img src="https://avatars.githubusercontent.com/u/54133?v=4?s=100" width="100px;" alt="George Gastaldi"/><br /><sub><b>George Gastaldi</b></sub></a><br /><a href="#infra-gastaldi" title="Infrastructure (Hosting, Build-Tools, etc)">🚇</a> <a href="#maintenance-gastaldi" title="Maintenance">🚧</a> <a href="https://github.com/quarkiverse/quarkus-jnosql/commits?author=gastaldi" title="Documentation">📖</a></td>
    </tr>
  </tbody>
</table>

<!-- markdownlint-restore -->
<!-- prettier-ignore-end -->

<!-- ALL-CONTRIBUTORS-LIST:END -->

This project follows the [all-contributors](https://github.com/all-contributors/all-contributors) specification.
Contributions of any kind are welcome!

package io.quarkiverse.jnosql.mongodb.it;

import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import io.quarkus.test.junit.QuarkusTest;

@QuarkusTest
class ReflectionMetadataAbsentTest {

    @Test
    void shouldNotResolveJNoSQLReflectionMapping() {
        assertThrows(ClassNotFoundException.class,
                () -> Class.forName("org.eclipse.jnosql.mapping.reflection.DefaultEntitiesMetadata"));
    }
}

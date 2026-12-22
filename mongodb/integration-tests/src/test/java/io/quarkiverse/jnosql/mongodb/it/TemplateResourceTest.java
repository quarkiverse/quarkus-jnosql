package io.quarkiverse.jnosql.mongodb.it;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import java.util.UUID;

import org.junit.jupiter.api.Test;

import io.quarkus.test.common.http.TestHTTPEndpoint;
import io.quarkus.test.junit.QuarkusTest;

@QuarkusTest
@TestHTTPEndpoint(TemplateResource.class)
public class TemplateResourceTest {

    private static String unique() {
        return UUID.randomUUID().toString();
    }

    @Test
    void shouldBindNamedParametersInJakartaQuery() {
        var name = unique();
        given().when().get("/query/{name}", name)
                .then().statusCode(200).body(equalTo("1:" + name + ":target@example.org"));
    }

    @Test
    void shouldBindPositionalParametersInTypedQuery() {
        given().when().get("/positional-query/{name}", unique())
                .then().statusCode(200).body(equalTo("1:positional@example.org"));
    }

    @Test
    void shouldMapTypedQueryToProjection() {
        var name = unique();
        given().when().get("/projection/{name}", name)
                .then().statusCode(200).body(equalTo("1:" + name));
    }

    @Test
    void shouldPersistMapAttributesWithBasicValues() {
        given().when().get("/maps/{id}", unique())
                .then().statusCode(200).body(equalTo("test,gold,2"));
    }
}

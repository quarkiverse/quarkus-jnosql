package io.quarkiverse.jnosql.mongodb.it;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import java.util.UUID;

import org.junit.jupiter.api.Test;

import io.quarkus.test.common.http.TestHTTPEndpoint;
import io.quarkus.test.junit.QuarkusTest;

@QuarkusTest
@TestHTTPEndpoint(ContactResource.class)
public class ContactResourceTest {

    private static String unique() {
        return UUID.randomUUID().toString();
    }

    @Test
    void shouldExecuteRepositoryMethodReturningCompletionStage() {
        given().when().get("/async-stage/{name}/{email}", unique(), "stage@example.org")
                .then().statusCode(200).body(equalTo("1:stage@example.org"));
    }

    @Test
    void shouldExecuteRepositoryMethodReturningCompletableFuture() {
        given().when().get("/async-future/{name}/{email}", unique(), "future@example.org")
                .then().statusCode(200).body(equalTo("future@example.org"));
    }

    @Test
    void shouldPropagateAsynchronousFailures() {
        given().when().get("/async-failure/{name}", unique())
                .then().statusCode(200).body(equalTo("failed"));
    }

    @Test
    void shouldPublishTypedLifecycleEvents() {
        var name = unique();
        given().when().get("/events/{name}", name)
                .then().statusCode(200).body(equalTo("PreInsert:" + name + ",PostInsert:" + name));
    }

    @Test
    void shouldApplyAutoApplyConverter() {
        given().when().get("/converter/{name}/{email}", unique(), "converter@example.org")
                .then().statusCode(200).body(equalTo("converter@example.org:1"));
    }

    @Test
    void shouldMapProjection() {
        var name = unique();
        given().when().get("/projection/{name}/{email}", name, "projection@example.org")
                .then().statusCode(200).body(equalTo("1:" + name));
    }

    @Test
    void shouldApplyTypeSafeRestriction() {
        var prefix = unique();
        given().when().get("/restriction/{prefix}", prefix)
                .then().statusCode(200).body(equalTo(prefix + "alpha," + prefix + "beta"));
    }

    @Test
    void shouldApplyFirstAnnotation() {
        var prefix = unique();
        given().when().get("/first/{prefix}", prefix)
                .then().statusCode(200).body(equalTo(prefix + "a," + prefix + "b"));
    }

    @Test
    void shouldApplyDynamicLimitAndOrder() {
        var prefix = unique();
        given().when().get("/limit-order/{prefix}", prefix)
                .then().statusCode(200).body(equalTo(prefix + "c," + prefix + "b"));
    }
}

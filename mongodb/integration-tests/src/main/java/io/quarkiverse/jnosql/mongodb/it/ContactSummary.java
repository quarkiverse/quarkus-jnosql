package io.quarkiverse.jnosql.mongodb.it;

import jakarta.nosql.Column;
import jakarta.nosql.Projection;

@Projection(from = Contact.class)
public record ContactSummary(@Column("name") String name) {
}

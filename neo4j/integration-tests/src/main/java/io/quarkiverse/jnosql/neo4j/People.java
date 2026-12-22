package io.quarkiverse.jnosql.neo4j;

import jakarta.data.repository.BasicRepository;
import jakarta.data.repository.Repository;

@Repository
public interface People extends BasicRepository<Person, String> {
}

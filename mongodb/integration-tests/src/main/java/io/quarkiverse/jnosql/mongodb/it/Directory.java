package io.quarkiverse.jnosql.mongodb.it;

import java.util.Map;

import jakarta.nosql.Column;
import jakarta.nosql.Entity;
import jakarta.nosql.Id;

@Entity
public class Directory {

    @Id
    private String id;

    @Column
    private Map<String, String> labels;

    public Directory() {
    }

    public Directory(String id, Map<String, String> labels) {
        this.id = id;
        this.labels = labels;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Map<String, String> getLabels() {
        return labels;
    }

    public void setLabels(Map<String, String> labels) {
        this.labels = labels;
    }
}

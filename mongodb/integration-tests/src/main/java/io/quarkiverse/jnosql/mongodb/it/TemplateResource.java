package io.quarkiverse.jnosql.mongodb.it;

import java.util.Map;
import java.util.UUID;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.nosql.Template;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import org.eclipse.jnosql.mapping.Database;
import org.eclipse.jnosql.mapping.DatabaseType;

@Path("/template")
@Produces(MediaType.TEXT_PLAIN)
@ApplicationScoped
public class TemplateResource {

    @Inject
    @Database(DatabaseType.DOCUMENT)
    Template template;

    @GET
    @Path("/query/{name}")
    public String namedParameterQuery(@PathParam("name") String name) {
        template.insert(new Contact(UUID.randomUUID().toString(), name, new Email("target@example.org")));
        template.insert(new Contact(UUID.randomUUID().toString(), name + "-other", new Email("other@example.org")));
        var found = template.query("FROM Contact WHERE name = :name")
                .bind("name", name)
                .<Contact> result();
        return found.size() + ":" + found.get(0).getName() + ":" + found.get(0).getEmail().value();
    }

    @GET
    @Path("/positional-query/{name}")
    public String positionalParameterQuery(@PathParam("name") String name) {
        template.insert(new Contact(UUID.randomUUID().toString(), name, new Email("positional@example.org")));
        var found = template.typedQuery("FROM Contact WHERE name = ?1", Contact.class)
                .bind(1, name)
                .result();
        return found.size() + ":" + found.get(0).getEmail().value();
    }

    @GET
    @Path("/projection/{name}")
    public String typedProjection(@PathParam("name") String name) {
        template.insert(new Contact(UUID.randomUUID().toString(), name, new Email("projection@example.org")));
        template.insert(new Contact(UUID.randomUUID().toString(), name + "-other", new Email("other@example.org")));
        var summaries = template.typedQuery("FROM Contact WHERE name = :name", ContactSummary.class)
                .bind("name", name)
                .result();
        return summaries.size() + ":" + summaries.get(0).name();
    }

    @GET
    @Path("/maps/{id}")
    public String mapAttributes(@PathParam("id") String id) {
        template.insert(new Directory(id, Map.of("env", "test", "tier", "gold")));
        var stored = template.find(Directory.class, id).orElseThrow(NotFoundException::new);
        return stored.getLabels().get("env") + "," + stored.getLabels().get("tier") + "," + stored.getLabels().size();
    }
}

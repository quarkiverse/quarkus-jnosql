package io.quarkiverse.jnosql.mongodb.it;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;

import jakarta.data.Limit;
import jakarta.data.Order;
import jakarta.data.Sort;
import jakarta.data.metamodel.TextAttribute;
import jakarta.data.restrict.Restrict;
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

@Path("/contacts")
@Produces(MediaType.TEXT_PLAIN)
@ApplicationScoped
public class ContactResource {

    private static final long TIMEOUT_SECONDS = 30;

    private static final TextAttribute<Contact> NAME = TextAttribute.of(Contact.class, "name");

    @Inject
    @Database(DatabaseType.DOCUMENT)
    Contacts contacts;

    @Inject
    @Database(DatabaseType.DOCUMENT)
    Template template;

    @Inject
    ContactEvents events;

    @GET
    @Path("/async-stage/{name}/{email}")
    public String completionStage(@PathParam("name") String name, @PathParam("email") String email) throws Exception {
        contacts.save(new Contact(UUID.randomUUID().toString(), name, new Email(email)));
        var found = contacts.byName(name).toCompletableFuture().get(TIMEOUT_SECONDS, TimeUnit.SECONDS);
        return found.size() + ":" + found.get(0).getEmail().value();
    }

    @GET
    @Path("/async-future/{name}/{email}")
    public String completableFuture(@PathParam("name") String name, @PathParam("email") String email) throws Exception {
        contacts.save(new Contact(UUID.randomUUID().toString(), name, new Email(email)));
        return contacts.oneByName(name).get(TIMEOUT_SECONDS, TimeUnit.SECONDS)
                .orElseThrow(NotFoundException::new).getEmail().value();
    }

    @GET
    @Path("/async-failure/{name}")
    public String asyncFailure(@PathParam("name") String name) throws Exception {
        contacts.save(new Contact(UUID.randomUUID().toString(), name, new Email("first@example.org")));
        contacts.save(new Contact(UUID.randomUUID().toString(), name, new Email("second@example.org")));
        try {
            contacts.uniqueByName(name).get(TIMEOUT_SECONDS, TimeUnit.SECONDS);
            return "completed";
        } catch (ExecutionException e) {
            return "failed";
        }
    }

    @GET
    @Path("/events/{name}")
    public String lifecycleEvents(@PathParam("name") String name) {
        contacts.insert(new Contact(UUID.randomUUID().toString(), name, new Email("event@example.org")));
        return String.join(",", events.eventsFor(name));
    }

    @GET
    @Path("/converter/{name}/{email}")
    public String converter(@PathParam("name") String name, @PathParam("email") String email) {
        var id = UUID.randomUUID().toString();
        template.insert(new Contact(id, name, new Email(email)));
        var stored = template.find(Contact.class, id).orElseThrow(NotFoundException::new);
        var matched = template.select(Contact.class).where("email").eq(new Email(email)).result();
        return stored.getEmail().value() + ":" + matched.size();
    }

    @GET
    @Path("/projection/{name}/{email}")
    public String projection(@PathParam("name") String name, @PathParam("email") String email) {
        contacts.save(new Contact(UUID.randomUUID().toString(), name, new Email(email)));
        var summaries = contacts.summaryByName(name);
        return summaries.size() + ":" + summaries.get(0).name();
    }

    @GET
    @Path("/restriction/{prefix}")
    public String restriction(@PathParam("prefix") String prefix) {
        save(prefix, "alpha", "restriction@example.org");
        save(prefix, "beta", "restriction@example.org");
        save(prefix, "gamma-skip", "restriction@example.org");
        save("other", prefix, "restriction@example.org");
        var restriction = Restrict.<Contact> all(NAME.startsWith(prefix), NAME.notEndsWith("-skip"));
        return names(contacts.matching(restriction).stream().sorted(java.util.Comparator.comparing(Contact::getName)).toList());
    }

    @GET
    @Path("/first/{prefix}")
    public String first(@PathParam("prefix") String prefix) {
        var email = prefix + "@example.org";
        save(prefix, "c", email);
        save(prefix, "a", email);
        save(prefix, "b", email);
        return names(contacts.firstTwoByEmail(new Email(email)));
    }

    @GET
    @Path("/limit-order/{prefix}")
    public String limitAndOrder(@PathParam("prefix") String prefix) {
        var email = prefix + "@example.org";
        save(prefix, "a", email);
        save(prefix, "b", email);
        save(prefix, "c", email);
        return names(contacts.byEmail(new Email(email), Limit.of(2), Order.by(Sort.desc("name"))));
    }

    private void save(String prefix, String suffix, String email) {
        contacts.save(new Contact(UUID.randomUUID().toString(), prefix + suffix, new Email(email)));
    }

    private String names(List<Contact> found) {
        return found.stream().map(Contact::getName).collect(java.util.stream.Collectors.joining(","));
    }
}

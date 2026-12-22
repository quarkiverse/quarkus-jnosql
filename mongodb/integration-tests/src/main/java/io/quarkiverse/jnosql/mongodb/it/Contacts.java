package io.quarkiverse.jnosql.mongodb.it;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;

import jakarta.data.Limit;
import jakarta.data.Order;
import jakarta.data.repository.By;
import jakarta.data.repository.Find;
import jakarta.data.repository.First;
import jakarta.data.repository.OrderBy;
import jakarta.data.repository.Repository;
import jakarta.data.restrict.Restriction;

import org.eclipse.jnosql.mapping.NoSQLRepository;

@Repository
public interface Contacts extends NoSQLRepository<Contact, String> {

    @Find
    CompletionStage<List<Contact>> byName(@By("name") String name);

    @Find
    CompletableFuture<Optional<Contact>> oneByName(@By("name") String name);

    @Find
    CompletableFuture<Contact> uniqueByName(@By("name") String name);

    @Find
    List<ContactSummary> summaryByName(@By("name") String name);

    @Find
    List<Contact> matching(Restriction<Contact> restriction);

    @Find
    @OrderBy("name")
    @First(2)
    List<Contact> firstTwoByEmail(@By("email") Email email);

    @Find
    List<Contact> byEmail(@By("email") Email email, Limit limit, Order<Contact> order);
}

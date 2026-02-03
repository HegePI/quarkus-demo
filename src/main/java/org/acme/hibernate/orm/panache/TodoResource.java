package org.acme.hibernate.orm.panache;

import java.util.List;

import org.jboss.resteasy.reactive.RestResponse;

import io.quarkus.hibernate.reactive.panache.Panache;
import io.quarkus.panache.common.Sort;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;

@Path("/todos")
@ApplicationScoped
public class TodoResource {

    @GET
    public Uni<List<Todo>> get() {
        return Todo.listAll(Sort.by("id"));
    }

    @GET
    @Path("/{id}")
    public Uni<Todo> getSingle(Long id) {
        return Todo.findById(id);
    }

    @POST
    public Uni<RestResponse<Todo>> create(Todo todo) {
        return Panache.withTransaction(todo::persist)
                .replaceWith(RestResponse.status(RestResponse.Status.CREATED, todo));
    }

    @POST
    @Path("/{id}")
    public Uni<RestResponse<Todo>> update(Long id, Todo updatedTodo) {
        return Panache.withTransaction(() -> Todo.<Todo>findById(id)
                .onItem().ifNotNull().invoke(entity -> {
                    entity.title = updatedTodo.title;
                    entity.description = updatedTodo.description;
                    entity.assignee = updatedTodo.assignee;
                    entity.completed = updatedTodo.completed;
                }))
                .flatMap(entity -> {
                    if (entity == null) {
                        return Uni.createFrom().item(RestResponse.status(RestResponse.Status.NOT_FOUND));
                    } else {
                        return Uni.createFrom().item(RestResponse.ok(entity));
                    }
                });
    }

    @DELETE
    @Path("/{id}")
    public Uni<RestResponse<Void>> delete(Long id) {
        return Panache.withTransaction(() -> Todo.deleteById(id))
                .replaceWith(RestResponse.status(RestResponse.Status.NO_CONTENT));
    }
}

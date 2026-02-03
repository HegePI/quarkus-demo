package org.acme.hibernate.orm.panache;

import jakarta.persistence.Cacheable;
import jakarta.persistence.Entity;
import jakarta.persistence.Column;

import io.quarkus.hibernate.reactive.panache.PanacheEntity;

@Entity
@Cacheable
public class Todo extends PanacheEntity {

    @Column(length = 200)
    public String title;

    @Column(length = 1000)
    public String description;

    @Column(length = 200)
    public String assignee;

    @Column()
    public boolean completed;

}

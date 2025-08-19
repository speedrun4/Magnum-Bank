package org.example.api2.model;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.Column;

@Entity
@Table(name = "marcas")
public class Marca extends PanacheEntity {
    @Column(nullable = false, unique = true)
    public String nome;
}


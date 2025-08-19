package org.example.api2.model;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.Column;
import javax.persistence.ManyToOne;

@Entity
@Table(name = "modelos")
public class Modelo extends PanacheEntity {
    @Column(nullable = false)
    public String nome;

    @Column(nullable = false)
    public String codigo;

    @ManyToOne
    public Marca marca;
}


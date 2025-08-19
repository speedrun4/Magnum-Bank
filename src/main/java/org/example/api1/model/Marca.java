package org.example.api1.model;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import javax.persistence.*;

@Entity
@Table(name = "marcas")
public class Marca extends PanacheEntity {
    @Column(nullable = false, unique = true)
    public String nome;
}

package org.example.api1.model;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.Column;
import javax.persistence.ManyToOne;

@Entity
@Table(name = "veiculos")
public class Veiculo extends PanacheEntity {
    @ManyToOne
    public Marca marca;

    @ManyToOne
    public Modelo modelo;

    @Column(nullable = false)
    public String codigo;

    @Column(length = 512)
    public String observacoes;
}


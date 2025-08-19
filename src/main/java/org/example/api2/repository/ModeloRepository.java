package org.example.api2.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import org.example.api2.model.Modelo;
import javax.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ModeloRepository implements PanacheRepository<Modelo> {

    public Modelo findByCodigo(String codigo) {
        return find("codigo", codigo).firstResult();
    }

    public Modelo findByNome(String nome) {
        return find("nome", nome).firstResult();
    }

    public boolean existsByCodigo(String codigo) {
        return count("codigo", codigo) > 0;
    }
}

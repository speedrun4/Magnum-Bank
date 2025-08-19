package org.example.api2.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import org.example.api2.model.Marca;
import javax.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class MarcaRepository implements PanacheRepository<Marca> {

    public Marca findByNome(String nome) {
        return find("nome", nome).firstResult();
    }

    public boolean existsByNome(String nome) {
        return count("nome", nome) > 0;
    }
}

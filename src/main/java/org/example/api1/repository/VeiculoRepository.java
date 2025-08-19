package org.example.api1.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import org.example.api1.model.Veiculo;
import javax.enterprise.context.ApplicationScoped;
import java.util.List;

@ApplicationScoped
public class VeiculoRepository implements PanacheRepository<Veiculo> {

    public List<Veiculo> findByMarca(String nomeMarca) {
        return list("marca.nome", nomeMarca);
    }

    public List<Veiculo> findByModelo(String nomeModelo) {
        return list("modelo.nome", nomeModelo);
    }

    public Veiculo findByCodigo(String codigo) {
        return find("codigo", codigo).firstResult();
    }
}

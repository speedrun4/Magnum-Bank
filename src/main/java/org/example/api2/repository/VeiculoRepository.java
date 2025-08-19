package org.example.api2.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import org.example.api2.model.Veiculo;
import javax.enterprise.context.ApplicationScoped;
import java.util.List;

@ApplicationScoped
public class VeiculoRepository implements PanacheRepository<Veiculo> {
    // Métodos customizados podem ser adicionados aqui

    // Buscar veículos por marca
    public List<Veiculo> findByMarca(String nomeMarca) {
        return list("marca.nome", nomeMarca);
    }

    // Buscar veículos por modelo
    public List<Veiculo> findByModelo(String nomeModelo) {
        return list("modelo.nome", nomeModelo);
    }

    // Buscar veículos por código
    public Veiculo findByCodigo(String codigo) {
        return find("codigo", codigo).firstResult();
    }
}

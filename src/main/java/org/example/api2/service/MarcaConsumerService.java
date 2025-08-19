package org.example.api2.service;

import org.eclipse.microprofile.reactive.messaging.Incoming;
import org.example.api2.model.Marca;
import org.example.api2.model.Modelo;
import org.example.api2.model.Veiculo;
import org.example.api2.repository.MarcaRepository;
import org.example.api2.repository.ModeloRepository;
import org.example.api2.repository.VeiculoRepository;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.net.HttpURLConnection;
import java.net.URL;
import java.io.InputStream;

@ApplicationScoped
public class MarcaConsumerService {
    @Inject
    MarcaRepository marcaRepository;
    @Inject
    ModeloRepository modeloRepository;
    @Inject
    VeiculoRepository veiculoRepository;

    @Incoming("marcas")
    public void consumirMarca(String nomeMarca) {
        try {
            Marca marca = marcaRepository.find("nome", nomeMarca).firstResult();
            if (marca == null) {
                marca = new Marca();
                marca.nome = nomeMarca;
                marcaRepository.persist(marca);
            }
            String urlStr = "https://parallelum.com.br/fipe/api/v1/carros/marcas/" + marca.id + "/modelos";
            URL url = new URL(urlStr);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.connect();
            InputStream inputStream = conn.getInputStream();
            ObjectMapper mapper = new ObjectMapper();
            JsonNode rootNode = mapper.readTree(inputStream);
            JsonNode modelosNode = rootNode.get("modelos");
            for (JsonNode modeloNode : modelosNode) {
                String nomeModelo = modeloNode.get("nome").asText();
                String codigoModelo = modeloNode.get("codigo").asText();
                Modelo modelo = modeloRepository.find("codigo", codigoModelo).firstResult();
                if (modelo == null) {
                    modelo = new Modelo();
                    modelo.nome = nomeModelo;
                    modelo.codigo = codigoModelo;
                    modelo.marca = marca;
                    modeloRepository.persist(modelo);
                }
                Veiculo veiculo = new Veiculo();
                veiculo.marca = marca;
                veiculo.modelo = modelo;
                veiculo.codigo = codigoModelo;
                veiculo.observacoes = "";
                veiculoRepository.persist(veiculo);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

package org.example.api1.resource;

import org.example.api1.model.Marca;
import org.example.api1.model.Veiculo;
import org.example.api1.model.Modelo;
import org.example.api1.repository.MarcaRepository;
import org.example.api1.repository.VeiculoRepository;
import org.example.api1.repository.ModeloRepository;

import javax.annotation.security.RolesAllowed;
import javax.inject.Inject;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.PUT;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.QueryParam;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import java.util.stream.Collectors;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.eclipse.microprofile.reactive.messaging.Channel;
import org.eclipse.microprofile.reactive.messaging.Emitter;
import io.quarkus.redis.client.RedisClient;
import io.quarkus.redis.client.RedisClientName;
import io.vertx.redis.client.Response as RedisResponse;

@Path("/marcas")
@Produces(MediaType.APPLICATION_JSON)
@RolesAllowed({"user", "admin"})
public class MarcaResource {

    @Inject
    MarcaRepository marcaRepository;

    @Inject
    VeiculoRepository veiculoRepository;

    @Inject
    ModeloRepository modeloRepository;

    @Inject
    @Channel("marcas")
    Emitter<String> marcasEmitter;

    @Inject
    @RedisClientName("default")
    RedisClient redisClient;

    @GET
    @RolesAllowed({"user", "admin"})
    public List<Marca> listarMarcas() {
        return marcaRepository.listAll();
    }

    @POST
    @Path("/carga-inicial")
    @RolesAllowed("admin")
    public Response cargaInicialMarcas() {
        try {
            URL url = new URL("https://parallelum.com.br/fipe/api/v1/carros/marcas");
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.connect();
            InputStream inputStream = conn.getInputStream();
            ObjectMapper mapper = new ObjectMapper();
            JsonNode marcasNode = mapper.readTree(inputStream);
            List<Marca> marcas = new java.util.ArrayList<>();
            for (JsonNode node : marcasNode) {
                String nome = node.get("nome").asText();
                if (marcaRepository.find("nome", nome).firstResult() == null) {
                    Marca marca = new Marca();
                    marca.nome = nome;
                    marcaRepository.persist(marca);
                    marcas.add(marca);
                    marcasEmitter.send(nome);
                }
            }
            return Response.ok(marcas).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Erro ao carregar marcas: " + e.getMessage()).build();
        }
    }

    @GET
    @Path("/veiculos")
    @RolesAllowed({"user", "admin"})
    public Response buscarVeiculosPorMarca(@QueryParam("marca") String nomeMarca) {
        if (nomeMarca == null || nomeMarca.isEmpty()) {
            return Response.status(Response.Status.BAD_REQUEST).entity("Parâmetro 'marca' é obrigatório.").build();
        }
        String cacheKey = "veiculos:marca:" + nomeMarca;
        RedisResponse cached = redisClient.get(cacheKey);
        if (cached != null && !cached.toString().isEmpty()) {
            return Response.ok(cached.toString()).build();
        }
        List<Veiculo> veiculos = veiculoRepository.findByMarca(nomeMarca);
        if (veiculos != null && !veiculos.isEmpty()) {
            ObjectMapper mapper = new ObjectMapper();
            String json = "";
            try {
                json = mapper.writeValueAsString(veiculos);
                redisClient.set(Arrays.asList(cacheKey, json));
            } catch (Exception e) {
                return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                        .entity("Erro ao serializar veículos: " + e.getMessage()).build();
            }
            return Response.ok(veiculos).build();
        }
        return Response.ok(veiculos).build();
    }

    @PUT
    @Path("/veiculos/{id}")
    @RolesAllowed("admin")
    @Consumes(MediaType.APPLICATION_JSON)
    public Response atualizarVeiculo(@PathParam("id") Long id, Veiculo veiculoAtualizado) {
        Veiculo veiculo = veiculoRepository.findById(id);
        if (veiculo == null) {
            return Response.status(Response.Status.NOT_FOUND).entity("Veículo não encontrado.").build();
        }
        if (veiculoAtualizado.modelo != null) {
            Modelo modelo = modeloRepository.findById(veiculoAtualizado.modelo.id);
            if (modelo != null) {
                veiculo.modelo = modelo;
            }
        }
        veiculo.observacoes = veiculoAtualizado.observacoes;
        veiculoRepository.persist(veiculo);
        return Response.ok(veiculo).build();
    }
}

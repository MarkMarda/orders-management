package marda.apps.api_orders_management.business.api.resources;

import marda.apps.api_orders_management.api.ClientesApi;
import marda.apps.api_orders_management.model.ClienteRequest;
import marda.apps.api_orders_management.model.ClienteResponse;
import org.springframework.http.ResponseEntity;
// This is to prove that with API First we do not need this annotation
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController()
public class ClienteResource implements ClientesApi {
    @Override
    public ResponseEntity<List<ClienteResponse>> getAllClientes(String authorization) {
        List<ClienteResponse> clientes = List.of(
                new ClienteResponse().id(1).nombres("Albert").apellidos("Carvallo"),
                new ClienteResponse().id(2).nombres("Ana").apellidos("Arevalo")
        );
        return ResponseEntity.ok(clientes);
    }

    @Override
    public ResponseEntity<ClienteResponse> getClienteById(Integer id, String authorization) {
        //return ClientesApi.super.getClienteById(id, authorization);
        return ResponseEntity.ok(new ClienteResponse().id(1213).nombres("Renata").apellidos("Vera"));
    }

    @Override
    public ResponseEntity<ClienteResponse> createCliente(ClienteRequest clienteRequest) {
        //return ClientesApi.super.createCliente(clienteRequest);
        return ResponseEntity.ok(new ClienteResponse());
    }

    @Override
    public ResponseEntity<ClienteResponse> updateCliente(Integer id, ClienteRequest clienteRequest) {
        //return ClientesApi.super.updateCliente(id, clienteRequest);
        return ResponseEntity.ok(new ClienteResponse());
    }

    @Override
    public ResponseEntity<Void> deleteCliente(Integer id) {
        //return ClientesApi.super.deleteCliente(id);
        return ResponseEntity.ok().build();
    }
}

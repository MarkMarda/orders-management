package marda.apps.api_orders_management.business.api.resources;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import marda.apps.api_orders_management.api.ClientesApi;
import marda.apps.api_orders_management.business.api.exceptions.NotFoundException;
import marda.apps.api_orders_management.business.domain.services.ClientService;
import marda.apps.api_orders_management.model.ClienteRequest;
import marda.apps.api_orders_management.model.ClienteResponse;
import org.springframework.http.ResponseEntity;
// This is to prove that with API First we do not need this annotation
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

import static org.springframework.http.HttpStatus.CREATED;
import static org.springframework.http.HttpStatus.OK;

@Slf4j
@RestController()
//@AllArgsConstructor
public class ClienteResource implements ClientesApi {
    private final ClientService clientService;

    public ClienteResource(ClientService clientService) {
        this.clientService = clientService;
    }

    @Override
    public ResponseEntity<List<ClienteResponse>> getAllClientes(String authorization) {
        try {
            List<ClienteResponse> clients = clientService.getClients();

            if (clients.isEmpty()) {
                ResponseEntity.noContent().build();
            }

            return ResponseEntity.ok(clients);
        } catch (Exception e) {
            //log.error("Error get all clients.", e);
            return ResponseEntity.internalServerError().build();
        }
    }

    @Override
    public ResponseEntity<ClienteResponse> getClienteById(Integer id, String authorization) {
        try {
            Optional<ClienteResponse> client = clientService.getClient(id);

            if (client.isEmpty()) {
                return ResponseEntity.noContent().build();
            }

            return ResponseEntity.ok(client.get());
        } catch (Exception e) {
            //log.error("Error get client by ID.", e);
            return ResponseEntity.internalServerError().build();
        }
    }

    @Override
    public ResponseEntity<ClienteResponse> createCliente(ClienteRequest clienteRequest) {
        try {
            ClienteResponse client = clientService.create(clienteRequest);
            return new ResponseEntity<>(client, CREATED);
        } catch (Exception e) {
            //log.error("Error get all clients.", e);
            return ResponseEntity.internalServerError().build();
        }
    }

    @Override
    public ResponseEntity<ClienteResponse> updateCliente(Integer id, ClienteRequest clienteRequest) {
        try {
            ClienteResponse client = clientService.update(clienteRequest, id);
            return new ResponseEntity<>(client, OK);
        } catch (NotFoundException notFoundException) {
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            //log.error("Error update client.", e);
            return ResponseEntity.internalServerError().build();
        }
    }

    @Override
    public ResponseEntity<Void> deleteCliente(Integer id) {
        try {
            clientService.delete(id);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            //log.error("Error delete client.", e);
            return ResponseEntity.internalServerError().build();
        }
    }
}

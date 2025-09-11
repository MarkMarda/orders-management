package marda.apps.api_orders_management.business.domain.services;

import marda.apps.api_orders_management.model.ClienteRequest;
import marda.apps.api_orders_management.model.ClienteResponse;

import java.util.List;
import java.util.Optional;

public interface ClientService {
    List<ClienteResponse> getClients();
    Optional<ClienteResponse> getClient(Integer id);
    ClienteResponse create(ClienteRequest clienteRequest);
    ClienteResponse update(ClienteRequest clienteRequest, Integer id);
    void delete(Integer id);
}

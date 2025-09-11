package marda.apps.api_orders_management.business.domain.services.impl;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import marda.apps.api_orders_management.business.api.exceptions.NotFoundException;
import marda.apps.api_orders_management.business.data.model.entities.ClientEntity;
import marda.apps.api_orders_management.business.data.repositories.ClientRepository;
import marda.apps.api_orders_management.business.domain.mappers.ClientMapper;
import marda.apps.api_orders_management.business.domain.services.ClientService;
import marda.apps.api_orders_management.model.ClienteRequest;
import marda.apps.api_orders_management.model.ClienteResponse;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Slf4j
@Service
//@AllArgsConstructor
public class ClientServiceImpl implements ClientService {
    private final ClientRepository clientRepository;
    private final ClientMapper clientMapper;

    public ClientServiceImpl(ClientRepository clientRepository, ClientMapper clientMapper) {
        this.clientRepository = clientRepository;
        this.clientMapper = clientMapper;
    }

    @Override
    public List<ClienteResponse> getClients() {
        return clientRepository
                .findAll()
                .stream()
                .map(clientMapper::toResponse)
                .toList();
    }

    @Override
    public Optional<ClienteResponse> getClient(Integer id) {
        return clientRepository
                .findById(id)
                .map(clientMapper::toResponse);
    }

    @Override
    public ClienteResponse create(ClienteRequest clienteRequest) {
        ClientEntity entity = clientMapper.toEntity(clienteRequest);
        ClientEntity entitySaved = clientRepository.save(entity);
        return clientMapper.toResponse(entitySaved);
    }

    @Override
    public ClienteResponse update(ClienteRequest clienteRequest, Integer id) {
        return clientRepository.findById(id).map(clientEntity -> {
            clientMapper.updateEntityFromRequest(clienteRequest, clientEntity);
            return clientMapper
                    .toResponse(clientRepository
                            .save(clientEntity));
        }).orElseThrow(() -> {
            //log.error("Client with id {} not found. ", id);
            //return new RuntimeException("Client with id" + id + "not found");
            return new NotFoundException("Client with id" + id + "not found");
        });
    }

    @Override
    public void delete(Integer id) {
        clientRepository
                .findById(id)
                .ifPresent(clientRepository::delete);
    }
}

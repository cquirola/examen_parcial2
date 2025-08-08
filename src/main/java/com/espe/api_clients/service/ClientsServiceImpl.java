package com.espe.api_clients.service;

import com.espe.api_clients.model.ClientsModel;
import com.espe.api_clients.repository.ClienteRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClientsServiceImpl implements ClientsService {

    @Autowired
    private ClienteRepositorio repositorio;

    @Override
    public List<ClientsModel> listarTodos() {
        return repositorio.findAll();
    }

    @Override
    public ClientsModel obtenerPorId(Long id_client) {
        return repositorio.findById(id_client).orElse(null);
    }

    @Override
    public ClientsModel guardarCliente(ClientsModel clients) {
        return repositorio.save(clients);
    }

    @Override
    public void eliminarCliente(Long id_client) {
        repositorio.deleteById(id_client);
    }

    @Override
    public ClientsModel actualizarCliente(Long id_client, ClientsModel clients) {
        if (repositorio.existsById(id_client)) {
            clients.setId_client(id_client);
            return repositorio.save(clients);
        }
        return null;
    }

    @Override
    public ClientsModel buscarPorId(Long id) {
        return repositorio.findById(id).orElse(null);
    }
}

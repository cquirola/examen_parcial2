package com.espe.api_clients.service;

import com.espe.api_clients.model.ClientsModel;
import java.util.List;

public interface ClientsService {
    ClientsModel guardarCliente(ClientsModel cliente);

    List<ClientsModel> listarTodos();

    ClientsModel obtenerPorId(Long id_client);

    ClientsModel actualizarCliente(Long id_client, ClientsModel cliente);

    void eliminarCliente(Long id_client);

    ClientsModel buscarPorId(Long id);
}

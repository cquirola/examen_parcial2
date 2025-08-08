package com.espe.api_clients.repository;

import com.espe.api_clients.model.ClientsModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClienteRepositorio extends JpaRepository<ClientsModel, Long> {
    // Aquí puedes agregar métodos personalizados si es necesario
}

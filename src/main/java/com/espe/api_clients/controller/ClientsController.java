package com.espe.api_clients.controller;

import com.espe.api_clients.model.ClientsModel;
import com.espe.api_clients.service.ClientsService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/clients")
public class ClientsController {

    @Autowired
    private ClientsService servicio;

    @PostMapping
    public ClientsModel guardar(@RequestBody ClientsModel cliente) {
        return servicio.guardarCliente(cliente);
    }

    @GetMapping
    public List<ClientsModel> listar() {
        return servicio.listarTodos();
    }

    @GetMapping("/{id}")
    public ClientsModel buscarPorId(@PathVariable Long id) {
        return servicio.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public ClientsModel actualizar(@PathVariable Long id, @RequestBody ClientsModel cliente) {
        return servicio.actualizarCliente(id, cliente);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        servicio.eliminarCliente(id);
    }
}

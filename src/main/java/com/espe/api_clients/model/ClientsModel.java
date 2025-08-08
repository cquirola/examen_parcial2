package com.espe.api_clients.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "clientes")
public class ClientsModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_client;

    @NotBlank
    private String ci_client;

    @NotBlank
    private String name_client;

    @NotBlank
    private String lastname_client;

    @NotBlank
    private String contact_client;

    // Getters y Setters
    public Long getId_client() {
        return id_client;
    }

    public void setId_client(Long id_client) {
        this.id_client = id_client;
    }

    public String getCi_client() {
        return ci_client;
    }

    public void setCi_client(String ci_client) {
        this.ci_client = ci_client;
    }

    public String getName_client() {
        return name_client;
    }

    public void setName_client(String name_client) {
        this.name_client = name_client;
    }

    public String getLastname_client() {
        return lastname_client;
    }

    public void setLastname_client(String lastname_client) {
        this.lastname_client = lastname_client;
    }

    public String getContact_client() {
        return contact_client;
    }

    public void setContact_client(String contact_client) {
        this.contact_client = contact_client;
    }
}

const API_URL = "http://localhost:8081/api/clients";

// Elementos HTML
const tabla = document.querySelector("#tablaClientes");
const modalCrear = new bootstrap.Modal(document.getElementById("modalCrearCliente"));
const modalEditar = new bootstrap.Modal(document.getElementById("modalEditarCliente"));
const formCrear = document.getElementById("formCliente");
const formEditar = document.getElementById("formEditar");

// Cargar clientes al iniciar
document.addEventListener("DOMContentLoaded", listarClientes);

// ==========================
// LISTAR CLIENTES
// ==========================
function listarClientes() {
  fetch(API_URL)
    .then(res => res.json())
    .then(data => {
      tabla.innerHTML = "";
      data.forEach(cliente => {
        const fila = document.createElement("tr");
        fila.innerHTML = `
          <td>${cliente.ci_client}</td>
          <td>${cliente.name_client}</td>
          <td>${cliente.lastname_client}</td>
          <td>${cliente.contact_client}</td>
          <td>
            <button class="btn btn-warning btn-sm me-1" onclick="editarCliente(${cliente.id_client})">Editar</button>
            <button class="btn btn-danger btn-sm" onclick="eliminarCliente(${cliente.id_client})">Eliminar</button>
          </td>
        `;
        tabla.appendChild(fila);
      });
    })
    .catch(err => console.error("Error al listar:", err));
}

// ==========================
// CREAR CLIENTE
// ==========================
formCrear.addEventListener("submit", function (e) {
  e.preventDefault();
  const nuevoCliente = {
    ci_client: document.getElementById("ci_client").value,
    name_client: document.getElementById("name_client").value,
    lastname_client: document.getElementById("lastname_client").value,
    contact_client: document.getElementById("contact_client").value
  };

  fetch(API_URL, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(nuevoCliente)
  })
    .then(() => {
      formCrear.reset();
      modalCrear.hide();
      listarClientes();
    })
    .catch(err => console.error("Error al crear cliente:", err));
});

// ==========================
// ELIMINAR CLIENTE
// ==========================
function eliminarCliente(id) {
  if (confirm("¿Deseas eliminar este cliente?")) {
    fetch(`${API_URL}/${id}`, {
      method: "DELETE"
    })
      .then(() => listarClientes())
      .catch(err => console.error("Error al eliminar:", err));
  }
}

// ==========================
// EDITAR CLIENTE
// ==========================
let clienteEditandoId = null;

function editarCliente(id) {
  fetch(`${API_URL}/${id}`)
    .then(res => res.json())
    .then(cliente => {
      clienteEditandoId = id;
      document.getElementById("edit_ci_client").value = cliente.ci_client;
      document.getElementById("edit_name_client").value = cliente.name_client;
      document.getElementById("edit_lastname_client").value = cliente.lastname_client;
      document.getElementById("edit_contact_client").value = cliente.contact_client;
      modalEditar.show();
    })
    .catch(err => console.error("Error al obtener cliente:", err));
}

formEditar.addEventListener("submit", function (e) {
  e.preventDefault();
  const clienteActualizado = {
    ci_client: document.getElementById("edit_ci_client").value,
    name_client: document.getElementById("edit_name_client").value,
    lastname_client: document.getElementById("edit_lastname_client").value,
    contact_client: document.getElementById("edit_contact_client").value
  };

  fetch(`${API_URL}/${clienteEditandoId}`, {
    method: "PUT",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(clienteActualizado)
  })
    .then(() => {
      formEditar.reset();
      modalEditar.hide();
      listarClientes();
    })
    .catch(err => console.error("Error al actualizar cliente:", err));
});

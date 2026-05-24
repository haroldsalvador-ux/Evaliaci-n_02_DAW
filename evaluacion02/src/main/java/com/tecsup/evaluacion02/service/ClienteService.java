package com.tecsup.evaluacion02.service;

import com.tecsup.evaluacion02.entity.Cliente;
import com.tecsup.evaluacion02.exception.ResourceNotFoundException;
import com.tecsup.evaluacion02.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {
    @Autowired
    private ClienteRepository clienteRepository;

    public List<Cliente> listarTodos() {
        return clienteRepository.findAll();
    }

    public Cliente buscarPorId(Long id) {
        return clienteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado con ID: " + id));
    }

    public Cliente guardar(Cliente cliente) {
        return clienteRepository.save(cliente);
    }

    public Cliente actualizar(Long id, Cliente clienteDetalles) {
        Cliente cliente = buscarPorId(id);
        cliente.setNombres(clienteDetalles.getNombres());
        cliente.setApellidos(clienteDetalles.getApellidos());
        cliente.setCorreo(clienteDetalles.getCorreo());
        cliente.setTelefono(clienteDetalles.getTelefono());
        cliente.setDireccion(clienteDetalles.getDireccion());
        return clienteRepository.save(cliente);
    }

    public void eliminar(Long id) {
        Cliente cliente = buscarPorId(id);
        clienteRepository.delete(cliente);
    }
}

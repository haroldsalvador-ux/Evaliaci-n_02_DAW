package com.tecsup.evaluacion02.service;

import com.tecsup.evaluacion02.entity.DetallePedido;
import com.tecsup.evaluacion02.entity.Pedido;
import com.tecsup.evaluacion02.entity.Producto;
import com.tecsup.evaluacion02.exception.ResourceNotFoundException;
import com.tecsup.evaluacion02.exception.StockInsuficienteException;
import com.tecsup.evaluacion02.repository.PedidoRepository;
import com.tecsup.evaluacion02.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PedidoService {
    @Autowired
    private PedidoRepository pedidoRepository;

    @Autowired
    private ProductoRepository productoRepository;

    public List<Pedido> listarTodos() {
        return pedidoRepository.findAll();
    }

    public Pedido buscarPorId(Long id) {
        return pedidoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pedido no encontrado con ID: " + id));
    }

    @Transactional
    public Pedido guardar(Pedido pedido) {
        if (pedido.getDetalles() == null || pedido.getDetalles().isEmpty()) {
            throw new RuntimeException("Un pedido debe contener al menos un producto");
        }

        double totalPedido = 0;

        for (DetallePedido detalle : pedido.getDetalles()) {
            Producto producto = productoRepository.findById(detalle.getProducto().getId())
                    .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado: " + detalle.getProducto().getId()));

            // Validar stock
            if (producto.getStock() < detalle.getCantidad()) {
                throw new StockInsuficienteException("Stock insuficiente para el producto: " + producto.getNombre());
            }

            // Actualizar stock
            producto.setStock(producto.getStock() - detalle.getCantidad());
            productoRepository.save(producto);

            // Calcular subtotal
            double subtotal = detalle.getCantidad() * producto.getPrecio();
            detalle.setSubtotal(subtotal);
            detalle.setPedido(pedido);
            detalle.setProducto(producto);

            totalPedido += subtotal;
        }

        pedido.setTotal(totalPedido);
        return pedidoRepository.save(pedido);
    }

    public void eliminar(Long id) {
        Pedido pedido = buscarPorId(id);
        pedidoRepository.delete(pedido);
    }
}

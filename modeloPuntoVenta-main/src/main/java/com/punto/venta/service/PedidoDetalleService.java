package com.punto.venta.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.punto.venta.dto.PedidoDTO;
import com.punto.venta.dto.PedidoDetalleDTO;
import com.punto.venta.entity.Cliente;
import com.punto.venta.entity.Pedido;
import com.punto.venta.entity.Producto;
import com.punto.venta.entity.PedidoDetalle;
import com.punto.venta.repository.PedidoDetalleRepository;

@Service
public class PedidoDetalleService {
    private final PedidoDetalleRepository pedidoDetalleRepository;

    public PedidoDetalleService(PedidoDetalleRepository pedidoDetalleRepository) {
        this.pedidoDetalleRepository = pedidoDetalleRepository;
    }

    public List<PedidoDetalleDTO> listarTodos() {
        return pedidoDetalleRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public PedidoDetalleDTO crear(PedidoDetalleDTO dto) {
        Pedido pedido = new Pedido();
        pedido.setIdPedido(dto.getIdPedido());
        Producto producto = new Producto();
        producto.setIdProducto(dto.getIdProducto());
        boolean duplicado = pedidoDetalleRepository.existsByIdPedidoAndIdProducto(pedido, producto);
        if (duplicado) {
            throw new RuntimeException("El detalle de pedido ya existe");
        }
        return convertToDTO(pedidoDetalleRepository.save(convertToEntity(dto)));
    }

    private PedidoDetalleDTO convertToDTO(PedidoDetalle c) {
        PedidoDetalleDTO dto = new PedidoDetalleDTO();
        dto.setIdPedidoDetalle(c.getIdPedidoDetalle());
        dto.setIdPedido(c.getIdPedido().getIdPedido());
        dto.setIdProducto(c.getIdProducto().getIdProducto());
        dto.setCantidad(c.getCantidad());
        dto.setPrecioUnitario(c.getPrecioUnitario());
        dto.setSubTotal(c.getSubtotal());
        return dto;
    }

    private PedidoDetalle convertToEntity(PedidoDetalleDTO c) {
        PedidoDetalle dto = new PedidoDetalle();
        dto.setIdPedidoDetalle(c.getIdPedidoDetalle());
        Pedido pedido = new Pedido();
        pedido.setIdPedido(c.getIdPedido());
        dto.setIdPedido(pedido);
        Producto producto = new Producto();
        producto.setIdProducto(c.getIdProducto());
        dto.setIdProducto(producto);
        dto.setCantidad(c.getCantidad());
        dto.setPrecioUnitario(c.getPrecioUnitario());
        dto.setSubtotal(c.getSubTotal());
        return dto;
    }

}// TAREA EN CLASE

        package com.punto.venta.service;

import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import com.punto.venta.dto.PedidoDetalleDTO;
import com.punto.venta.entity.Pedido;
import com.punto.venta.entity.Producto;
import com.punto.venta.entity.PedidoDetalle;
import com.punto.venta.repository.PedidoDetalleRepository;

@Service
public class PedidoDetalleService {
    private final PedidoDetalleRepository pedidoDetalleRepository;

    public PedidoDetalleService(PedidoDetalleRepository pedidoDetalleRepository) {
        this.pedidoDetalleRepository = pedidoDetalleRepository;
    }

    // GET 
    public List<PedidoDetalleDTO> listarTodos() {
        return pedidoDetalleRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // POST 
    public PedidoDetalleDTO crear(PedidoDetalleDTO dto) {
        Pedido pedido = new Pedido();
        pedido.setIdPedido(dto.getIdPedido());
        Producto producto = new Producto();
        producto.setIdProducto(dto.getIdProducto());

        boolean duplicado = pedidoDetalleRepository.existsByIdPedidoAndIdProducto(pedido, producto);
        if (duplicado) {
            throw new RuntimeException("El detalle de pedido ya existe");
        }
        return convertToDTO(pedidoDetalleRepository.save(convertToEntity(dto)));
    }

    private PedidoDetalleDTO convertToDTO(PedidoDetalle d) {
        PedidoDetalleDTO dto = new PedidoDetalleDTO();
        dto.setIdPedidoDetalle(d.getIdPedidoDetalle());
        dto.setIdPedido(d.getIdPedido().getIdPedido());
        dto.setIdProducto(d.getIdProducto().getIdProducto());
        dto.setCantidad(d.getCantidad());
        dto.setPrecioUnitario(d.getPrecioUnitario());
        dto.setSubTotal(d.getSubtotal());
        return dto;
    }

    private PedidoDetalle convertToEntity(PedidoDetalleDTO dto) {
        PedidoDetalle detalle = new PedidoDetalle();
        Pedido pedido = new Pedido();
        pedido.setIdPedido(dto.getIdPedido());
        detalle.setIdPedido(pedido);
        Producto producto = new Producto();
        producto.setIdProducto(dto.getIdProducto());
        detalle.setIdProducto(producto);
        detalle.setCantidad(dto.getCantidad());
        detalle.setPrecioUnitario(dto.getPrecioUnitario());
        detalle.setSubtotal(dto.getSubTotal());
        return detalle;
    }


        // PUT
    public PedidoDetalleDTO actualizar(Integer idPedidoDetalle, PedidoDetalleDTO dto) {
        PedidoDetalle detalleExistente = pedidoDetalleRepository.findById(idPedidoDetalle)
                .orElseThrow(() -> new RuntimeException("Detalle de pedido no encontrado"));

        if (dto.getCantidad() != null) detalleExistente.setCantidad(dto.getCantidad());
        if (dto.getPrecioUnitario() != null) detalleExistente.setPrecioUnitario(dto.getPrecioUnitario());
        if (dto.getSubTotal() != null) detalleExistente.setSubtotal(dto.getSubTotal());
        return convertToDTO(pedidoDetalleRepository.save(detalleExistente));
    }

    //  anular
    public PedidoDetalleDTO anular(Integer idPedidoDetalle) {
        PedidoDetalle detalleExistente = pedidoDetalleRepository.findById(idPedidoDetalle)
                .orElseThrow(() -> new RuntimeException("Detalle de pedido no encontrado"));
        detalleExistente.setEstado(false);
        return convertToDTO(pedidoDetalleRepository.save(detalleExistente));
    }

    // DELETE
    public void eliminar(Integer idPedidoDetalle) {
        if (!pedidoDetalleRepository.existsById(idPedidoDetalle)) {
            throw new RuntimeException("Detalle de pedido no encontrado");
        }
        pedidoDetalleRepository.deleteById(idPedidoDetalle);
    }
}
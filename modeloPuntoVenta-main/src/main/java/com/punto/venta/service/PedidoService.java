package com.punto.venta.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.punto.venta.dto.ClienteDTO;
import com.punto.venta.dto.PedidoDTO;
import com.punto.venta.entity.Cliente;
import com.punto.venta.entity.Pedido;
import com.punto.venta.repository.PedidoRepository;

@Service
public class PedidoService {
    private final PedidoRepository pedidoRepository;

    public PedidoService(PedidoRepository pedidoRespository) {
        this.pedidoRepository = pedidoRespository;
    }

    public List<PedidoDTO> listarTodos() {
        return pedidoRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public PedidoDTO crear(PedidoDTO dto) {
        Cliente cliente = new Cliente();
        cliente.setIdCliente(dto.getIdCliente());

        boolean tienePedidoAbierto = pedidoRepository.existsByIdClienteAndEstadoPedidoFalse(cliente);
        if (tienePedidoAbierto) {
            throw new RuntimeException("El cliente ya tiene un pedido abierto");
        }

        return convertToDTO(pedidoRepository.save(convertToEntity(dto)));
    }

    private PedidoDTO convertToDTO(Pedido c) {
        PedidoDTO dto = new PedidoDTO();
        dto.setIdPedido(c.getIdPedido());
        dto.setEstado(c.getEstado());
        dto.setEstadoPedido(c.getEstadoPedido());
        dto.setIdCliente(c.getIdCliente().getIdCliente());
        dto.setFechaPedido(c.getFechaPedido());
        dto.setEstadoPedido(c.getEstadoPedido());
        dto.setTotal(c.getTotal());
        return dto;
    }

    private Pedido convertToEntity(PedidoDTO dto) {
        Pedido pedido = new Pedido();
        pedido.setIdPedido(dto.getIdPedido());
        pedido.setEstado(dto.getEstado());
        Cliente cliente = new Cliente();
        cliente.setIdCliente(dto.getIdCliente());
        pedido.setIdCliente(cliente);
        pedido.setFechaPedido(dto.getFechaPedido());
        pedido.setTotal(dto.getTotal());
        pedido.setEstadoPedido(dto.getEstadoPedido());
        return pedido;
    }
}
        package com.punto.venta.service;

import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import com.punto.venta.dto.PedidoDTO;
import com.punto.venta.entity.Cliente;
import com.punto.venta.entity.Pedido;
import com.punto.venta.repository.PedidoRepository;

@Service
public class PedidoService {
    private final PedidoRepository pedidoRepository;

    public PedidoService(PedidoRepository pedidoRepository) {
        this.pedidoRepository = pedidoRepository;
    }

    // GET - consultar todos
    public List<PedidoDTO> listarTodos() {
        return pedidoRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // POST - crear
    public PedidoDTO crear(PedidoDTO dto) {
        Cliente cliente = new Cliente();
        cliente.setIdCliente(dto.getIdCliente());

        boolean tienePedidoAbierto = pedidoRepository.existsByIdClienteAndEstadoPedidoFalse(cliente);
        if (tienePedidoAbierto) {
            throw new RuntimeException("El cliente ya tiene un pedido abierto");
        }
        return convertToDTO(pedidoRepository.save(convertToEntity(dto)));
    }

    private PedidoDTO convertToDTO(Pedido p) {
        PedidoDTO dto = new PedidoDTO();
        dto.setIdPedido(p.getIdPedido());
        dto.setEstado(p.getEstado());
        dto.setEstadoPedido(p.getEstadoPedido());
        dto.setIdCliente(p.getIdCliente().getIdCliente());
        dto.setFechaPedido(p.getFechaPedido());
        dto.setTotal(p.getTotal());
        return dto;
    }

    private Pedido convertToEntity(PedidoDTO dto) {
        Pedido pedido = new Pedido();
        pedido.setEstado(true);
        Cliente cliente = new Cliente();
        cliente.setIdCliente(dto.getIdCliente());
        pedido.setIdCliente(cliente);
        pedido.setFechaPedido(dto.getFechaPedido());
        pedido.setTotal(dto.getTotal());
        pedido.setEstadoPedido(dto.getEstadoPedido() != null ? dto.getEstadoPedido() : false);
        return pedido;


11


    // PUT
    public PedidoDTO actualizar(Integer idPedido, PedidoDTO dto) {
        Pedido pedidoExistente = pedidoRepository.findById(idPedido)
                .orElseThrow(() -> new RuntimeException("Pedido no encontrado"));

        if (dto.getFechaPedido() != null) pedidoExistente.setFechaPedido(dto.getFechaPedido());
        if (dto.getTotal() != null) pedidoExistente.setTotal(dto.getTotal());
        if (dto.getEstadoPedido() != null) pedidoExistente.setEstadoPedido(dto.getEstadoPedido());
        return convertToDTO(pedidoRepository.save(pedidoExistente));
    }

    // anular
    public PedidoDTO anular(Integer idPedido) {
        Pedido pedidoExistente = pedidoRepository.findById(idPedido)
                .orElseThrow(() -> new RuntimeException("Pedido no encontrado"));
        pedidoExistente.setEstado(false);
        return convertToDTO(pedidoRepository.save(pedidoExistente));
    }

    // Delete
    public void eliminar(Integer idPedido) {
        if (!pedidoRepository.existsById(idPedido)) {
            throw new RuntimeException("Pedido no encontrado");
        }
        pedidoRepository.deleteById(idPedido);
    }}
}


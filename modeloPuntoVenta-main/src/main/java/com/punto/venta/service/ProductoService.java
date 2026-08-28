package com.punto.venta.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.punto.venta.dto.ProductoDTO;
import com.punto.venta.entity.Producto;
import com.punto.venta.repository.ProductoRepository;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;

    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    public List<ProductoDTO> listarProductos() {
        return productoRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public ProductoDTO crear(ProductoDTO dto) {
        boolean duplicado = productoRepository.existsByNombreIgnoreCase(dto.getNombre());
        if (duplicado) {
            throw new RuntimeException("El producto ya existe");
        }
        return convertToDTO(productoRepository.save(convertToEntity(dto)));
    }

    public ProductoDTO actualizar(Integer idProducto, ProductoDTO dto) {
        Producto productoExistente = productoRepository.findById(idProducto)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));
        if (dto.getNombre() != null) {
            productoExistente.setNombre(dto.getNombre());
        }
        if (dto.getDescripcion() != null) {
            productoExistente.setDescripcion(dto.getDescripcion());
        }
        if (dto.getPrecio() != null) {
            productoExistente.setPrecio(dto.getPrecio());
        }
        if (dto.getStock() != null) {
            productoExistente.setStock(dto.getStock());
        }
        return convertToDTO(productoRepository.save(productoExistente));
    }

    public void eliminar(Integer idProducto) {
        if (!productoRepository.existsById(idProducto)) {
            throw new RuntimeException("Producto no encontrado");
        }
        productoRepository.deleteById(idProducto);
    }

    private ProductoDTO convertToDTO(Producto c) {
        ProductoDTO dto = new ProductoDTO();
        dto.setIdProducto(c.getIdProducto());
        dto.setNombre(c.getNombre());
        dto.setDescripcion(c.getDescripcion());
        dto.setPrecio(c.getPrecio());
        dto.setStock(c.getStock());
        return dto;
    }

    private Producto convertToEntity(ProductoDTO dto) {
        Producto producto = new Producto();
        producto.setNombre(dto.getNombre());
        producto.setDescripcion(dto.getDescripcion());
        producto.setPrecio(dto.getPrecio());
        producto.setStock(dto.getStock());
        return producto;
    }
}
package com.punto.venta.service;

import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import com.punto.venta.dto.ProductoDTO;
import com.punto.venta.entity.Producto;
import com.punto.venta.repository.ProductoRepository;

@Service
public class ProductoService {
    private final ProductoRepository productoRepository;

    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    // GET //
    public List<ProductoDTO> listarProductos() {
        return productoRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // POST //
    public ProductoDTO crear(ProductoDTO dto) {
        boolean duplicado = productoRepository.existsByNombreIgnoreCase(dto.getNombre());
        if (duplicado) {
            throw new RuntimeException("El producto ya existe");
        }
        return convertToDTO(productoRepository.save(convertToEntity(dto)));
    }

    private ProductoDTO convertToDTO(Producto p) {
        ProductoDTO dto = new ProductoDTO();
        dto.setIdProducto(p.getIdProducto());
        dto.setNombre(p.getNombre());
        dto.setDescripcion(p.getDescripcion());
        dto.setPrecio(p.getPrecio());
        dto.setStock(p.getStock());
        return dto;
    }

    private Producto convertToEntity(ProductoDTO dto) {
        Producto producto = new Producto();
        producto.setNombre(dto.getNombre());
        producto.setDescripcion(dto.getDescripcion());
        producto.setPrecio(dto.getPrecio());
        producto.setStock(dto.getStock());
        producto.setEstado(true);
        return producto;
    }
        private final ProductoRepository productoRepository;
    private final CategoriaRepository categoriaRepository; // AGREGAR

    public ProductoService(ProductoRepository productoRepository, CategoriaRepository categoriaRepository) {
        this.productoRepository = productoRepository;
        this.categoriaRepository = categoriaRepository; // AGREGAR
    }

        // PUT
    public ProductoDTO actualizar(Integer idProducto, ProductoDTO dto) {
        Producto productoExistente = productoRepository.findById(idProducto)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        if (dto.getNombre() != null) productoExistente.setNombre(dto.getNombre());
        if (dto.getDescripcion() != null) productoExistente.setDescripcion(dto.getDescripcion());
        if (dto.getPrecio() != null) productoExistente.setPrecio(dto.getPrecio());
        if (dto.getStock() != null) productoExistente.setStock(dto.getStock());
        if (dto.getIdCategoria() != null) {
            Categoria categoria = categoriaRepository.findById(dto.getIdCategoria())
                    .orElseThrow(() -> new RuntimeException("Categoría no encontrada"));
            productoExistente.setIdCategoria(categoria);
        }
        return convertToDTO(productoRepository.save(productoExistente));
    }

    //  anular
    public ProductoDTO anular(Integer idProducto) {
        Producto productoExistente = productoRepository.findById(idProducto)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));
        productoExistente.setEstado(false);
        return convertToDTO(productoRepository.save(productoExistente));
    }

    // DELETE
    public void eliminar(Integer idProducto) {
        if (!productoRepository.existsById(idProducto)) {
            throw new RuntimeException("Producto no encontrado");
        }
        productoRepository.deleteById(idProducto);
    }
}
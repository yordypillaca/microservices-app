package com.microservices.service;

import com.microservices.client.CategoriaClient;
import com.microservices.model.Producto;
import com.microservices.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private CategoriaClient categoriaClient;

    /**
     * Obtener todos los productos
     */
    public List<Producto> obtenerTodos() {
        return productoRepository.findAll();
    }

    /**
     * Obtener un producto por ID
     */
    public Optional<Producto> obtenerPorId(Long id) {
        return productoRepository.findById(id);
    }

    /**
     * Crear un nuevo producto
     */
    public Producto crear(Producto producto) {
        return productoRepository.save(producto);
    }

    /**
     * Actualizar un producto existente
     */
    public Producto actualizar(Long id, Producto producto) {
        Optional<Producto> productoExistente = productoRepository.findById(id);
        if (productoExistente.isPresent()) {
            Producto p = productoExistente.get();
            p.setNombre(producto.getNombre());
            p.setPrecio(producto.getPrecio());
            p.setCategoriaId(producto.getCategoriaId());
            return productoRepository.save(p);
        }
        return null;
    }

    /**
     * Eliminar un producto
     */
    public void eliminar(Long id) {
        productoRepository.deleteById(id);
    }

    /**
     * Obtener categoría desde el microservicio categoria-service
     */
    public Object obtenerCategoria(Long categoriaId) {
        try {
            return categoriaClient.obtenerCategoria(categoriaId);
        } catch (Exception e) {
            return null;
        }
    }
}

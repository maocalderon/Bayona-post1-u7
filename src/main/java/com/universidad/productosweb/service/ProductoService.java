package com.universidad.productosweb.service;

import com.universidad.productosweb.model.Producto;
import org.springframework.stereotype.Service;

import java.util.*;

/**
 * Servicio que simula un repositorio CRUD en memoria usando un LinkedHashMap.
 * Spring gestiona esta instancia como singleton (@Service).
 */
@Service
public class ProductoService {

    private final Map<Long, Producto> productos = new LinkedHashMap<>();
    private Long contadorId = 1L;

    public ProductoService() {
        // Datos de ejemplo para arrancar la aplicación
        guardar(new Producto(null, "Laptop", "Laptop 15 pulgadas 16GB RAM", 1299.99));
        guardar(new Producto(null, "Mouse", "Mouse inalámbrico ergonómico", 29.99));
        guardar(new Producto(null, "Teclado", "Teclado mecánico TKL", 89.99));
    }

    /** Retorna todos los productos almacenados. */
    public List<Producto> obtenerTodos() {
        return new ArrayList<>(productos.values());
    }

    /** Busca un producto por su ID. */
    public Optional<Producto> buscarPorId(Long id) {
        return Optional.ofNullable(productos.get(id));
    }

    /** Guarda o actualiza un producto. Si el ID es null, asigna uno nuevo. */
    public Producto guardar(Producto producto) {
        if (producto.getId() == null) {
            producto.setId(contadorId++);
        }
        productos.put(producto.getId(), producto);
        return producto;
    }

    /** Elimina un producto por ID. */
    public void eliminar(Long id) {
        productos.remove(id);
    }
}

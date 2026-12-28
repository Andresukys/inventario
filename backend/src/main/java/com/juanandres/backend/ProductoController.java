package com.juanandres.backend;

import java.util.ArrayList;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    // La forma de un producto
    record Producto(int id, String nombre, int stock) {}

    // Lo que envia quien crea un producto (el id lo pone el servidor)
    record NuevoProducto(String nombre, int stock) {}

    private final List<Producto> productos = new ArrayList<>();
    private int siguienteId = 1;

    @GetMapping
    public List<Producto> listar() {
        return productos;
    }

    @PostMapping
    public Producto crear(@RequestBody NuevoProducto nuevo) {
        Producto producto = new Producto(productos.size() + 1, nuevo.nombre(), nuevo.stock());
        productos.add(producto);
        return producto;
    }
    @DeleteMapping("/{id}")
    public void borrar(@PathVariable int id) {
        productos.removeIf(p -> p.id() == id);
    }
}
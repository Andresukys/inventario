package com.juanandres.backend;

import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    // Lo que envia quien crea un producto (el id lo pone la base de datos)
    record NuevoProducto(String nombre, int stock) {}

    private final ProductoRepository repositorio;

    public ProductoController(ProductoRepository repositorio) {
        this.repositorio = repositorio;
    }

    @GetMapping
    public List<Producto> listar() {
        return repositorio.findAll(Sort.by("id"));
    }

    @PostMapping
    public Producto crear(@RequestBody NuevoProducto nuevo) {
        return repositorio.save(new Producto(nuevo.nombre(), nuevo.stock()));
    }

    @DeleteMapping("/{id}")
    public void borrar(@PathVariable int id) {
        repositorio.deleteById(id);
    }
}

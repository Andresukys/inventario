package com.juanandres.backend;

import org.springframework.data.jpa.repository.JpaRepository;

// Spring genera las consultas SQL basicas a partir de esta interfaz
public interface ProductoRepository extends JpaRepository<Producto, Integer> {}

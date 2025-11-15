package com.inventario.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.inventario.entities.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Long> {

}

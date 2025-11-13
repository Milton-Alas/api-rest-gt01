package com.ues.gt01.apirestgt01.repository;

import com.ues.gt01.apirestgt01.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {
}

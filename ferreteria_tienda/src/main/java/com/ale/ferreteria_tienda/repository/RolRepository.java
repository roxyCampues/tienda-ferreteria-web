package com.ale.ferreteria_tienda.repository;

import com.ale.ferreteria_tienda.model.Rol;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RolRepository extends JpaRepository<Rol, Integer> {
}
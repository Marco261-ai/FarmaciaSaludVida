package com.uisrael.FarmaciaSaludVida.infraestructura.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uisrael.FarmaciaSaludVida.infraestructura.persistencia.jpa.RolEntity;

public interface RolRepository extends JpaRepository<RolEntity, Integer> {

}
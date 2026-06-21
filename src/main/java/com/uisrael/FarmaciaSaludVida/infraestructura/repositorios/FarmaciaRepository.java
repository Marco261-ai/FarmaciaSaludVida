package com.uisrael.FarmaciaSaludVida.infraestructura.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uisrael.FarmaciaSaludVida.infraestructura.persistencia.jpa.FarmaciaEntity;

public interface FarmaciaRepository extends JpaRepository<FarmaciaEntity, Integer> {

}
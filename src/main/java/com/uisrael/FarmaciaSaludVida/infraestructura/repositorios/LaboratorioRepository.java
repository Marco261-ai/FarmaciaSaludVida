package com.uisrael.FarmaciaSaludVida.infraestructura.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uisrael.FarmaciaSaludVida.infraestructura.persistencia.jpa.LaboratorioEntity;

public interface LaboratorioRepository extends JpaRepository<LaboratorioEntity, Integer> {

}
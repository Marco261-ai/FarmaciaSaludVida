package com.uisrael.FarmaciaSaludVida.infraestructura.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uisrael.FarmaciaSaludVida.infraestructura.persistencia.jpa.ClienteEntity;

public interface ClienteRepository extends JpaRepository<ClienteEntity, Integer> {

}
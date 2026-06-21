package com.uisrael.FarmaciaSaludVida;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.uisrael.FarmaciaSaludVida.infraestructura.persistencia.jpa.FarmaciaEntity;
import com.uisrael.FarmaciaSaludVida.infraestructura.persistencia.jpa.RolEntity;
import com.uisrael.FarmaciaSaludVida.infraestructura.persistencia.jpa.UsuarioEntity;
import com.uisrael.FarmaciaSaludVida.infraestructura.repositorios.FarmaciaRepository;
import com.uisrael.FarmaciaSaludVida.infraestructura.repositorios.RolRepository;
import com.uisrael.FarmaciaSaludVida.infraestructura.repositorios.UsuarioRepository;

@SpringBootTest
class FarmaciaSaludVidaApplicationTests {

	@Autowired
	RolRepository repoRol;

	@Autowired
	FarmaciaRepository repoFarmacia;

	@Autowired
	UsuarioRepository repoUsuario;

	@Test
	void contextLoads() {

		RolEntity rol = new RolEntity();
		rol.setIdRol(100);
		rol.setNombreRol("ADMIN_TEST_MARCO");
		rol.setDescripcion("Rol administrador creado desde test");
		repoRol.save(rol);

		FarmaciaEntity farmacia = new FarmaciaEntity();
		farmacia.setIdFarmacia(100);
		farmacia.setNombre("Farmacia SaludVida Matriz");
		farmacia.setDireccion("Quito - Ecuador");
		farmacia.setZonaGeografica("Quito");
		farmacia.setTelefono("0999999999");
		farmacia.setEstado(true);
		repoFarmacia.save(farmacia);

		UsuarioEntity usuario = new UsuarioEntity();
		usuario.setIdUsuario(100);
		usuario.setIdRol(100);
		usuario.setIdFarmacia(100);
		usuario.setNombre("Marco Steeven Toscano Alvarez");
		usuario.setCorreo("marco.toscano@correo.com");
		usuario.setUsuario("mtoscano");
		usuario.setContrasena("12345");
		usuario.setEstado(true);

		repoUsuario.save(usuario);

		assertTrue(repoUsuario.existsById(100));
	}
}
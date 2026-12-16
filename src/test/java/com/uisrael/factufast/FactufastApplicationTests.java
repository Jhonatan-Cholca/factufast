package com.uisrael.factufast;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import com.uisrael.factufast.infraestructura.persistencia.jpa.ClienteEntity;

@SpringBootTest
class FactufastApplicationTests {

	@Test
	void contextLoads() {
		
		ClienteEntity nuevo = new ClienteEntity ();
		nuevo.setRazonSocial("Jhonatan S.A.");
	}

}

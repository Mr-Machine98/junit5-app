package org.juank.junit5.models;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class CuentaTest {

	@Test
	void testNombreCuenta() {
		Cuenta cuenta = new Cuenta("Juank", new BigDecimal(100.123));
		//cuenta.setPersona("Juank");
		
		String expected = "Juank";
		String real = cuenta.getPersona();
		
		assertEquals(expected, real);
		assertTrue(real.equals("Juank"));
	}
	
	
	@Test
	void testSaldoCuenta() {
		Cuenta cuenta = new Cuenta("Juank", new BigDecimal(100.123));
		
		BigDecimal expected = new BigDecimal(100.123);
		BigDecimal real = cuenta.getSaldo();
		
		// Verifica que el saldo obtenido sea exactamente igual al saldo esperado
	    assertEquals(expected, real);
	    
	    // Verifica que el saldo NO sea negativo (es decir, no menor que 0)
	    assertFalse(real.doubleValue() < 0);
	    
	    // Verifica que el saldo sea mayor que 0 (positivo)
	    assertTrue(real.doubleValue() > 0);
	}
	
}
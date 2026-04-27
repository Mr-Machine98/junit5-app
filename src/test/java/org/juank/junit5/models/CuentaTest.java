package org.juank.junit5.models;

import java.math.BigDecimal;
import java.math.RoundingMode;

import static org.junit.jupiter.api.Assertions.*;

import org.juank.junit5.exceptions.DineroInsuficienteException;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CuentaTest {

	@Test
	@DisplayName("Probando el nombre de la cuenta")
	void testNombreCuenta() {
		Cuenta cuenta = new Cuenta("Juank", new BigDecimal(100.123));
		//cuenta.setPersona("Juank");
		
		String expected = "Juank";
		String real = cuenta.getPersona();
		
		assertEquals(expected, real, () -> "El nombre de la cuenta no es el esperado"); // Verifica que el nombre obtenido sea exactamente igual al esperado
		assertTrue(real.equals("Juank"), () ->  "El nombre de la cuenta debe ser 'Juank'"); // Verifica que el nombre sea exactamente "Juank"
	}
	
	
	@Test
	@DisplayName("Probando el saldo de la cuenta")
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
	
	
	@Test
	@DisplayName("Probando la referencia de la cuenta")
	void testReferenciaCuenta() {
	    // Verifica que dos cuentas con los mismos valores sean consideradas iguales
	    Cuenta cuenta1 = new Cuenta("Juank", new BigDecimal(100.123));
	    Cuenta cuenta2 = new Cuenta("Juank", new BigDecimal(100.123));

	    assertEquals(cuenta1, cuenta2); // Se espera que ambas cuentas sean iguales (equals implementado correctamente)
	}

	@Test
	@DisplayName("Probando el débito de la cuenta")
	void testDebitoCuenta() {
	    // Verifica que el débito reduzca correctamente el saldo
	    Cuenta cuenta = new Cuenta("Juank", new BigDecimal(100.123));
	    cuenta.debito(new BigDecimal(10));

	    BigDecimal expected = new BigDecimal(90.123);
	    BigDecimal real = cuenta.getSaldo();

	    assertNotNull(real); // El saldo no debe ser null después de la operación
	    assertEquals(expected, real); // El saldo debe ser el esperado luego del débito
	    assertEquals(expected, cuenta.getSaldo()); // Se valida nuevamente que el saldo en la cuenta sea correcto
	}

	@Test
	@DisplayName("Probando el crédito de la cuenta")
	void testCreditoCuenta() {
	    // Verifica que el crédito aumente correctamente el saldo
	    Cuenta cuenta = new Cuenta("Juank", new BigDecimal(100.123));
	    cuenta.credito(new BigDecimal(10));

	    BigDecimal expected = new BigDecimal(110.123);
	    BigDecimal real = cuenta.getSaldo();

	    assertNotNull(real); // El saldo no debe ser null después del crédito
	    assertEquals(expected, real); // El saldo debe reflejar el incremento correcto
	    assertEquals(expected, cuenta.getSaldo()); // Se valida nuevamente el saldo directamente desde la cuenta
	}

	@Test
	@DisplayName("Probando débito con saldo insuficiente")
	void dieneroInsuficienteExceptionCuenta() {
	    // Verifica que se lance una excepción cuando no hay saldo suficiente
	    Cuenta cuenta = new Cuenta("Juank", new BigDecimal(100.123));

	    Exception e = assertThrows(DineroInsuficienteException.class, () -> {
	        cuenta.debito(new BigDecimal(150));
	    });

	    String expected = "Dinero insuficiente";
	    String real = e.getMessage();

	    assertEquals(expected, real); // El mensaje de la excepción debe coincidir con el esperado
	}

	@Test
	@DisplayName("Probando transferencia de dinero entre cuentas")
	void testTransferirDineroEntreCuentas() {
	    // Verifica la transferencia de dinero entre dos cuentas
	    Cuenta cuenta1 = new Cuenta("Juank", new BigDecimal(100.123));
	    Cuenta cuenta2 = new Cuenta("Andres", new BigDecimal(200.123));

	    Banco banco = new Banco();
	    banco.setNombre("Banco de Juank");
	    banco.transferir(cuenta1, cuenta2, new BigDecimal(50));

	    assertEquals(new BigDecimal(250.123), cuenta2.getSaldo()); 
	    // La cuenta destino debe aumentar correctamente su saldo

	    assertEquals("50.123", cuenta1.getSaldo().setScale(3, RoundingMode.HALF_UP).toPlainString()); 
	    // La cuenta origen debe disminuir correctamente (controlando decimales)
	}

	@Test
	@DisplayName("Probando la relación entre banco y cuentas")
	void testRelacionBancoCuentas() {
	    // Verifica la relación entre el banco y sus cuentas
	    Cuenta cuenta1 = new Cuenta("Juank", new BigDecimal(100.123));
	    Cuenta cuenta2 = new Cuenta("Andres", new BigDecimal(200.123));

	    Banco banco = new Banco();
	    banco.setNombre("Banco de Juank");
	    banco.addCuenta(cuenta1);
	    banco.addCuenta(cuenta2);

	    assertEquals(2, banco.getCuentas().size()); 
	    // El banco debe tener exactamente 2 cuentas asociadas

	    assertEquals("Banco de Juank", cuenta1.getBanco().getNombre()); 
	    // La cuenta debe tener referencia al banco correcto

	    assertEquals("Juank", banco.getCuentas().stream().filter(c -> 
	        c.getPersona().equals("Juank")).findFirst().get().getPersona()
	    );
	    // Se valida que exista una cuenta con el nombre "Juank" dentro del banco
	}
	
	@Test
	@DisplayName("Probando la relación entre banco y cuentas con assertAll")
	void testRelacionBancoCuentasAssertAll() {
	    // Verifica la relación entre el banco y sus cuentas
	    Cuenta cuenta1 = new Cuenta("Juank", new BigDecimal(100.123));
	    Cuenta cuenta2 = new Cuenta("Andres", new BigDecimal(200.123));

	    Banco banco = new Banco();
	    banco.setNombre("Banco de Juank");
	    banco.addCuenta(cuenta1);
	    banco.addCuenta(cuenta2);
	    
	    // los hacemos fallar para ver como trabaja el assertEquals
	    assertAll(
	        () -> assertEquals(3, banco.getCuentas().size(), () -> "El banco debe tener exactamente 2 cuentas asociadas"),// El banco debe tener exactamente 2 cuentas asociadas
	        () -> assertEquals("Banco de Juank", cuenta1.getBanco().getNombre(), () -> "La cuenta debe tener referencia al banco correcto"),// La cuenta debe tener referencia al banco correcto
	        () -> assertEquals("Juank2", banco.getCuentas().stream().filter(c -> // Se valida que exista una cuenta con el nombre "Juank" dentro del banco
	            c.getPersona().equals("Juank")).findFirst().get().getPersona(), () -> "Debe existir una cuenta con el nombre 'Juank' dentro del banco")
	    );
	}
	
	@Test
	@Disabled
	@DisplayName("Probando el uso de @Disabled para deshabilitar esta prueba")
	void testUsoDisabled() {
	    Cuenta cuenta1 = new Cuenta("Juank", new BigDecimal(100.123));
	    fail("Hemos fallado esta prueba a propósito para ver el uso de @Disabled");
	}
	
	
}
package org.juank.junit5.models;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Duration;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assumptions.*;

import org.juank.junit5.exceptions.DineroInsuficienteException;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInfo;
import org.junit.jupiter.api.TestReporter;
import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.api.condition.DisabledIfSystemProperty;
import org.junit.jupiter.api.condition.DisabledOnOs;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;
import org.junit.jupiter.api.condition.EnabledIfSystemProperty;
import org.junit.jupiter.api.condition.EnabledOnJre;
import org.junit.jupiter.api.condition.EnabledOnOs;
import org.junit.jupiter.api.condition.JRE;
import org.junit.jupiter.api.condition.OS;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

class CuentaTest {
	
	Cuenta cuenta1;
	
	Cuenta cuenta2;
	
	static Boolean esDev = false;
	
	@BeforeAll
	static void init() {
		System.out.println(">>> Iniciando los tests <<<\n");
	}
	
	@BeforeEach
	void initMetodo(TestInfo testInfo, TestReporter testReporter) {
		System.out.println("Iniciando el método");
		this.cuenta1 = new Cuenta("Juank", new BigDecimal(100.123));
		this.cuenta2 = new Cuenta("Andres", new BigDecimal(200.123));
		System.out.println("Ejecutando: " + testInfo.getDisplayName() + " - Tags: " + testInfo.getTags());
		
	}
	
	@AfterEach
	void tearDown() {
		System.out.println("Finalizando el método\n");
	}
	
	@AfterAll
	static void tearDownAll() {
		System.out.println(">>> Finalizando los tests <<<");	
	}
	
	@Nested
	@Tag("param")
	@DisplayName(">>> [@ParameterizedTest] Tests relacionados con el débito de la cuenta <<<")
	class ParameterizedCuentaTest {
		@ParameterizedTest(name = "Indice {index} - Probando el débito de la cuenta con monto: {0} - arg: {argumentsWithNames}")
		@DisplayName("~~~ Probando el débito de la cuenta @ParameterizedTest ~~~")
		@ValueSource(strings = {"10", "20", "30", "50", "10"})
		void testDebitoCuentaParameterized(Double monto) {
			// Verifica que el débito reduzca correctamente el saldo
		    cuenta1.debito(new BigDecimal(monto));

		    String expected = "90.123";
		    BigDecimal real = cuenta1.getSaldo();

		    assertNotNull(real); // El saldo no debe ser null después de la operación
		    assertEquals(expected, real.setScale(3, RoundingMode.HALF_UP).toPlainString()); // El saldo debe ser el esperado luego del débito
		}
		
		@ParameterizedTest(name = "Indice {index} - Probando el débito de la cuenta con monto CSV: {0} - arg: {argumentsWithNames}")
		@DisplayName("~~~ Probando el débito de la cuenta @ParameterizedTest con CSV ~~~")
		@CsvSource({"1,10", "2,20", "3,30", "4,50", "5,10"})
		void testDebitoCuentaParameterizedCSV(String index, Double monto) {

			System.out.println(index + " - Probando el débito de la cuenta con monto CSV: " + monto);
			// Verifica que el débito reduzca correctamente el saldo
		    cuenta1.debito(new BigDecimal(monto));

		    String expected = "90.123";
		    BigDecimal real = cuenta1.getSaldo();

		    assertNotNull(real); // El saldo no debe ser null después de la operación
		    assertEquals(expected, real.setScale(3, RoundingMode.HALF_UP).toPlainString()); // El saldo debe ser el esperado luego del débito
		}
		
		@ParameterizedTest(name = "Indice {index} - Probando el débito de la cuenta con monto CSV File: {0} - arg: {argumentsWithNames}")
		@DisplayName("~~~ Probando el débito de la cuenta @ParameterizedTest con CSV File~~~")
		@CsvFileSource(resources = "/data.csv")
		void testDebitoCuentaParameterizedCSVFile(Double monto) {

			System.out.println(" - Probando el débito de la cuenta con monto CSV File: " + monto);
			// Verifica que el débito reduzca correctamente el saldo
		    cuenta1.debito(new BigDecimal(monto));

		    String expected = "90.123";
		    BigDecimal real = cuenta1.getSaldo();

		    assertNotNull(real); // El saldo no debe ser null después de la operación
		    assertEquals(expected, real.setScale(3, RoundingMode.HALF_UP).toPlainString()); // El saldo debe ser el esperado luego del débito
		}
		
		@ParameterizedTest(name = "Indice {index} - Probando el débito de la cuenta con monto RefMethod: {0} - arg: {argumentsWithNames}")
		@DisplayName("~~~ Probando el débito de la cuenta @ParameterizedTest con RefMethod~~~")
		@MethodSource("CuentaTest.montoList")
		void testDebitoCuentaParameterizedRefMethod(Double monto) {

			System.out.println(" - Probando el débito de la cuenta con monto RefMethod: " + monto);
			// Verifica que el débito reduzca correctamente el saldo
		    cuenta1.debito(new BigDecimal(monto));

		    String expected = "90.123";
		    BigDecimal real = cuenta1.getSaldo();

		    assertNotNull(real); // El saldo no debe ser null después de la operación
		    assertEquals(expected, real.setScale(3, RoundingMode.HALF_UP).toPlainString()); // El saldo debe ser el esperado luego del débito
		}
	
		
	}
	
	static List<Double> montoList() {
		return Arrays.asList(10.0, 20.0, 30.0, 50.0, 10.0);
	}
	
	@RepeatedTest(value = 5, name = "Repetición {currentRepetition} de {totalRepetitions}")
	@DisplayName(" ~~~ Probando la repetición de este test 5 veces ~~~")
	void testRepetido() {
		int numero = (int) (Math.random() * 10) + 1;
		if (numero <= 6) {
			assertTrue(true); // La prueba pasa si el número es 6 o menor
		} else {
			fail("Número generado es mayor que 6: " + numero); // La prueba falla si el número es mayor que 6
		}
	}
	
	@Test
	@Disabled
	@DisplayName("Probando el uso de @Disabled para deshabilitar esta prueba")
	void testUsoDisabled() {
	    fail("Hemos fallado esta prueba a propósito para ver el uso de @Disabled");
	}

	@Test
	@DisplayName("Probando la relación entre banco y cuentas")
	void testRelacionBancoCuentas() {
	    // Verifica la relación entre el banco y sus cuentas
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
	
	
	@Nested
	@Tag("cuenta")
	@DisplayName(">>> Tests relacionados con el estado de la cuenta <<<")
	class CuentaStatusTest {
		@Test
		@DisplayName("Probando el nombre de la cuenta")
		void testNombreCuenta() {		
			String expected = "Juank";
			String real = cuenta1.getPersona();
			
			assertEquals(expected, real, () -> "El nombre de la cuenta no es el esperado"); // Verifica que el nombre obtenido sea exactamente igual al esperado
			assertTrue(real.equals("Juank"), () ->  "El nombre de la cuenta debe ser 'Juank'"); // Verifica que el nombre sea exactamente "Juank"
		}
		
		
		@Test
		@DisplayName("Probando el saldo de la cuenta")
		void testSaldoCuenta() {		
			BigDecimal expected = new BigDecimal(100.123);
			BigDecimal real = cuenta1.getSaldo();
			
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
		    assertEquals(cuenta1, cuenta1); // Se espera que ambas cuentas sean iguales (equals implementado correctamente)
		}

	}
	
	@Nested
	@DisplayName(">>> Tests relacionados con las transacciones de la cuenta <<<")
	class CuentaTransaccionesTest {
		@Test
		@DisplayName("Probando el débito de la cuenta")
		void testDebitoCuenta() {
		    // Verifica que el débito reduzca correctamente el saldo
		    cuenta1.debito(new BigDecimal(10));

		    BigDecimal expected = new BigDecimal(90.123);
		    BigDecimal real = cuenta1.getSaldo();

		    assertNotNull(real); // El saldo no debe ser null después de la operación
		    assertEquals(expected, real); // El saldo debe ser el esperado luego del débito
		    assertEquals(expected, cuenta1.getSaldo()); // Se valida nuevamente que el saldo en la cuenta sea correcto
		}

		@Test
		@DisplayName("Probando el crédito de la cuenta")
		void testCreditoCuenta() {
		    // Verifica que el crédito aumente correctamente el saldo
		    cuenta1.credito(new BigDecimal(10));

		    BigDecimal expected = new BigDecimal(110.123);
		    BigDecimal real = cuenta1.getSaldo();

		    assertNotNull(real); // El saldo no debe ser null después del crédito
		    assertEquals(expected, real); // El saldo debe reflejar el incremento correcto
		    assertEquals(expected, cuenta1.getSaldo()); // Se valida nuevamente el saldo directamente desde la cuenta
		}

		@Test
		@DisplayName("Probando débito con saldo insuficiente")
		void dieneroInsuficienteExceptionCuenta() {
		    // Verifica que se lance una excepción cuando no hay saldo suficiente

		    Exception e = assertThrows(DineroInsuficienteException.class, () -> {
		        cuenta1.debito(new BigDecimal(150));
		    });

		    String expected = "Dinero insuficiente";
		    String real = e.getMessage();

		    assertEquals(expected, real); // El mensaje de la excepción debe coincidir con el esperado
		}

		@Test
		@DisplayName("Probando transferencia de dinero entre cuentas")
		void testTransferirDineroEntreCuentas() {
		    // Verifica la transferencia de dinero entre dos cuentas

		    Banco banco = new Banco();
		    banco.setNombre("Banco de Juank");
		    banco.transferir(cuenta1, cuenta2, new BigDecimal(50));

		    assertEquals(new BigDecimal(250.123), cuenta2.getSaldo()); 
		    // La cuenta destino debe aumentar correctamente su saldo

		    assertEquals("50.123", cuenta1.getSaldo().setScale(3, RoundingMode.HALF_UP).toPlainString()); 
		    // La cuenta origen debe disminuir correctamente (controlando decimales)
		}

	}
	
	@Nested
	@DisplayName(">>> Tests relacionados con el sistema operativo <<<")
	class SistemaOperativoTest {
		@Test
		@EnabledOnOs(OS.WINDOWS)
		@DisplayName("Probando el uso de @EnabledOnOs para ejecutar esta prueba solo en Windows")
		void testUsoEnabledOnOs() {
		    // Esta prueba solo se ejecutará en sistemas operativos Windows
		    assertTrue(System.getProperty("os.name").toLowerCase().contains("win"), () -> "Esta prueba solo se ejecuta en Windows");
		}
		@Test
		@EnabledOnOs({OS.LINUX, OS.MAC})
		@DisplayName("Probando el uso de @EnabledOnOs para ejecutar esta prueba solo en Linux y Mac")
		void testUsoEnabledOnOsLinuxMac() {
		    // Esta prueba solo se ejecutará en sistemas operativos Linux y Mac
		    String osName = System.getProperty("os.name").toLowerCase();
		    assertTrue(osName.contains("nix") || osName.contains("nux") || osName.contains("mac"), () -> "Esta prueba solo se ejecuta en Linux y Mac");
		}
		@Test
		@DisabledOnOs(OS.WINDOWS)
		@DisplayName("Probando el uso de @DisabledOnOs para deshabilitar esta prueba en Windows")
		void testUsoDisabledOnOs() {
		    // Esta prueba se deshabilitará en sistemas operativos Windows
		    assertFalse(System.getProperty("os.name").toLowerCase().contains("win"), () -> "Esta prueba está deshabilitada en Windows");
		}
	}
	
	@Nested
	@DisplayName(">>> Tests relacionados con la versión de Java <<<")
	class JavaVersionTest {
		@Test
		@EnabledOnJre(JRE.JAVA_8)
		@DisplayName("Probando el uso de @EnabledOnJre para ejecutar esta prueba solo en Java 8")
		void testUsoEnabledOnJre() {
		    // Esta prueba solo se ejecutará en Java 8
		    assertTrue(System.getProperty("java.version").startsWith("1.8"), () -> "Esta prueba solo se ejecuta en Java 8");
		}
		@Test
		@EnabledOnJre(JRE.JAVA_17)
		@DisplayName("Probando el uso de @EnabledOnJre para ejecutar esta prueba solo en Java 17")
		void testUsoEnabledOnJreJava21() {
		    // Esta prueba solo se ejecutará en Java 17
		    assertTrue(System.getProperty("java.version").startsWith("17"), () -> "Esta prueba solo se ejecuta en Java 17");
		}
	} 
	
	@Nested
	@DisplayName(">>> Tests relacionados con las propiedades del sistema <<<")
	class SystemPropertiesTest {
		@Test
		void imprimirVerficarSystemProperties() {
			// Imprime las propiedades del sistema para verificar el entorno de ejecución
		    System.out.println(">>> Propiedades del sistema <<<");
		    System.getProperties().forEach((key, value) -> {
		        System.out.println(key + ": " + value);
		    });
		    String OS = System.getProperty("os.name").toUpperCase();
		    // Verifica que el sistema operativo sea Windows 11 (esto es solo un ejemplo, ajusta según tu entorno)
		    assertTrue(OS.equals("WINDOWS 11"), () -> "El sistema operativo debe ser Windows 11");
		}
		
		@Test
		@EnabledIfSystemProperty(named = "java.version", matches = ".*17.*")
		@DisplayName("Probando el uso de @EnabledIfSystemProperty para ejecutar esta prueba solo si la versión de Java es 17")
		void testUsoEnabledIfSystemProperty() {
		    // Esta prueba solo se ejecutará si la versión de Java es 17
		    assertTrue(System.getProperty("java.version").startsWith("17"), () -> "Esta prueba solo se ejecuta si la versión de Java es 17");
		}
		
		@Test
		@DisabledIfSystemProperty(named = "os.arch", matches = ".*32.*")
		@DisplayName("Probando el uso de @DisabledIfSystemProperty para deshabilitar esta prueba en sistemas con arquitectura de 32 bits")
		void testUsoDisabledIfSystemProperty() {
		    // Esta prueba se deshabilitará en sistemas con arquitectura de 32 bits
		    String arch = System.getProperty("os.arch");
		    assertFalse(arch.contains("32"), () -> "Esta prueba está deshabilitada en sistemas con arquitectura de 32 bits");
		}
		
		@Test
		@EnabledIfSystemProperty(named = "os.arch", matches = ".*32.*")
		@DisplayName("Probando el uso de @EnabledIfSystemProperty para ejecutar esta prueba solo en sistemas con arquitectura de 32 bits")
		void testUsoEnabledIfSystemPropertyArquitectura32() {
		    // Esta prueba solo se ejecutará en sistemas con arquitectura de 32 bits
		    String arch = System.getProperty("os.arch");
		    assertTrue(arch.contains("32"), () -> "Esta prueba solo se ejecuta en sistemas con arquitectura de 32 bits");
		}
	}
	
	@Nested
	@DisplayName(">>> Tests relacionados con las variables de entorno <<<")
	class EnvironmentVariableTest {
		@Test
		@EnabledIfEnvironmentVariable(named = "NUMBER_OF_PROCESSORS", matches = ".*12.*")
		@DisplayName("Probando el uso de @EnabledEnvironmentVariable para ejecutar esta prueba solo si la variable de entorno NUMBER_OF_PROCESSORS es 12")
		void testUsoEnabledEnvironmentVariable() {
		    // Esta prueba solo se ejecutará si la variable de entorno NUMBER_OF_PROCESSORS es 12
		    String processors = System.getenv("NUMBER_OF_PROCESSORS");
		    assertTrue(processors.contains("12"), () -> "Esta prueba solo se ejecuta si NUMBER_OF_PROCESSORS es 12");
		}
		
	}

	@Nested
	@DisplayName(">>> Tests relacionados con assumptions <<<")
	class CuentaTestAssumptions {
		@Test
		@DisplayName("Probando el saldo de la cuenta usando assumptions")
		void testSaldoCuentaAssumptions() {
			
			boolean esDev = CuentaTest.esDev;// Simulamos que estamos en un entorno de desarrollo
			
			BigDecimal expected = new BigDecimal(100.123);
			BigDecimal real = cuenta1.getSaldo();
			
			assumeTrue(esDev, () -> "El test se ejecuta solo en entorno de desarrollo"); // Solo se ejecutará si esDev es true
			
			// Verifica que el saldo obtenido sea exactamente igual al saldo esperado
		    assertEquals(expected, real);
		    
		    // Verifica que el saldo NO sea negativo (es decir, no menor que 0)
		    assertFalse(real.doubleValue() < 0);
		    
		    // Verifica que el saldo sea mayor que 0 (positivo)
		    assertTrue(real.doubleValue() > 0);
		}
		
		@Test
		@DisplayName("Probando el saldo de la cuenta usando assumptions para deshabilitar parte del código")
		void testSaldoCuentaAssumptionsDeshabilitarParteCodigo() {
			
			boolean esDev = CuentaTest.esDev;// Simulamos que estamos en un entorno de desarrollo
			
			BigDecimal expected = new BigDecimal(65);
			BigDecimal real = cuenta1.getSaldo();
			
			assumingThat(esDev, () -> {
				// Verifica que el saldo obtenido sea exactamente igual al saldo esperado
			    assertEquals(expected, real);
			});
			
			// Verifica que el saldo NO sea negativo (es decir, no menor que 0)
		    assertFalse(real.doubleValue() < 0);
		    // Verifica que el saldo sea mayor que 0 (positivo)
		    assertTrue(real.doubleValue() > 0);
			
			
		}
	}
	
	@Nested
	@Tag("timeout")
	@DisplayName(">>> Tests relacionados con el tiempo de ejecución <<<")
	class TimeoutTest {
		
		@Test
		@Timeout(5)
		@DisplayName("Probando el uso de @Timeout para establecer un tiempo máximo de ejecución para esta prueba")
		void testTimeOut() throws InterruptedException {
			TimeUnit.SECONDS.sleep(6); // Simulamos una operación que tarda 5 segundos
		}
		
		@Test
		@Timeout(value = 500, unit = TimeUnit.MILLISECONDS)
		@DisplayName("Probando el uso de @Timeout para establecer un tiempo máximo de ejecución en milisegundos")
		void testTimeOutMilisegundos() throws InterruptedException {
			TimeUnit.MILLISECONDS.sleep(600); // Simulamos una operación que tarda 600 milisegundos
		}
		
		@Test
		@DisplayName("Probando el uso de assertTimeout para verificar que un bloque de código se ejecute dentro de un tiempo máximo especificado")
		void testTimeOutAssertTimeout() {
			// Verifica que un bloque de código se ejecute dentro de un tiempo máximo especificado
		    assertTimeout(Duration.ofSeconds(5), () -> {
		        // Simulamos una operación que tarda 4 segundos
		        TimeUnit.SECONDS.sleep(4);
		    });
		}
		
	}
	
}
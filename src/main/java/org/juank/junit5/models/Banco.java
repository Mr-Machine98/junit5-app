package org.juank.junit5.models;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Banco {
	
	private String nombre;
	
	private List<Cuenta> cuentas = new ArrayList<>();
	
	public String getNombre() {
		return nombre;
	}
	
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	
	public void transferir(Cuenta cuentaOrigen, Cuenta cuentaDestino, BigDecimal monto) {
		cuentaOrigen.debito(monto);
		cuentaDestino.credito(monto);
	}
	
	public void addCuenta(Cuenta cuenta) {
		this.cuentas.add(cuenta);
		cuenta.setBanco(this);
	}
	
	public List<Cuenta> getCuentas() {
		return cuentas;
	}
	
}

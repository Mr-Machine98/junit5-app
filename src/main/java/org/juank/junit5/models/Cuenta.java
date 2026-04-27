package org.juank.junit5.models;

import java.math.BigDecimal;

import org.juank.junit5.exceptions.DineroInsuficienteException;

public class Cuenta {
	
	private String persona;
	
	private BigDecimal saldo;
	
	private Banco banco;

	public Cuenta(String persona, BigDecimal saldo) {
		this.persona = persona;
		this.saldo = saldo;
	}
	
	public Banco getBanco() {
		return banco;
	}
	
	public void setBanco(Banco banco) {
		this.banco = banco;
	}
	
	public String getPersona() {
		return persona;
	}
	
	public void setPersona(String persona) {
		this.persona = persona;
	}
	
	public BigDecimal getSaldo() {
		return saldo;
	}
	
	public void setSaldo(BigDecimal saldo) {
		this.saldo = saldo;
	}
	
	public void debito(BigDecimal monto) {
		this.saldo = this.saldo.subtract(monto);
		if (this.saldo.doubleValue() < 0) {
			throw new DineroInsuficienteException("Dinero insuficiente");
		}
	}
	
	public void credito(BigDecimal monto) {
		this.saldo = this.saldo.add(monto);
	}
	
	@Override
	public boolean equals(Object obj) {
		if (this == obj) return true;
		if (obj == null || getClass() != obj.getClass()) return false;
		
		Cuenta cuenta = (Cuenta) obj;
		
		return persona.equals(cuenta.persona) && saldo.equals(cuenta.saldo);
	}
	
	@Override
	public String toString() {
		return "Cuenta{" +
				"persona='" + persona + '\'' +
				", saldo=" + saldo +
				'}';
	}
	
}

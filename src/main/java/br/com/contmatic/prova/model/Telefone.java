package br.com.contmatic.prova.model;

import static br.com.contmatic.prova.constantes.TelefoneConstantes.MENSAGEM_DDD_OBRIGATORIO;
import static br.com.contmatic.prova.constantes.TelefoneConstantes.MENSAGEM_NUMERO_OBRIGATORIO;
import static br.com.contmatic.prova.util.TelefoneUtil.validateAreaCode;
import static br.com.contmatic.prova.util.TelefoneUtil.validatePhoneNumber;
import static br.com.contmatic.prova.util.ValidacaoUtil.validateRequired;

import java.util.Objects;

public class Telefone extends Auditoria {

	private String ddd;
	private String numero;

	public String getDdd() {
		return ddd;
	}

	public void setDdd(String ddd) {
		validateRequired(ddd, MENSAGEM_DDD_OBRIGATORIO);
		validateAreaCode(ddd);
		this.ddd = ddd;
	}

	public String getNumero() {
		return numero;
	}

	public void setNumero(String numero) {
		validateRequired(numero, MENSAGEM_NUMERO_OBRIGATORIO);
		validatePhoneNumber(numero);
		this.numero = numero;
	}

	@Override
	public int hashCode() {
		return Objects.hash(ddd, numero);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (obj == null || getClass() != obj.getClass()) {
			return false;
		}
		Telefone other = (Telefone) obj;
		return ddd != null && numero != null && Objects.equals(ddd, other.ddd) && Objects.equals(numero, other.numero);
	}

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("Telefone [ddd=");
		builder.append(ddd);
		builder.append(", numero=");
		builder.append(numero);
		builder.append("]");
		return builder.toString();
	}
}
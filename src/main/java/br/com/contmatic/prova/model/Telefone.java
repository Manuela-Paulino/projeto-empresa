package br.com.contmatic.prova.model;

import java.util.Objects;

import br.com.contmatic.prova.constantes.TelefoneConstantes;
import br.com.contmatic.prova.util.TelefoneUtil;
import br.com.contmatic.prova.util.ValidacaoUtil;

public class Telefone extends Auditoria {

	private String ddd;
	private String numero;

	public String getDdd() {
		return ddd;
	}

	public void setDdd(String ddd) {
		ValidacaoUtil.validateRequired(ddd, TelefoneConstantes.MENSAGEM_DDD_OBRIGATORIO);
		TelefoneUtil.validateAreaCode(ddd);
		this.ddd = ddd;
	}

	public String getNumero() {
		return numero;
	}

	public void setNumero(String numero) {
		ValidacaoUtil.validateRequired(numero, TelefoneConstantes.MENSAGEM_NUMERO_OBRIGATORIO);
		TelefoneUtil.validatePhoneNumber(numero);
		this.numero = numero;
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
}
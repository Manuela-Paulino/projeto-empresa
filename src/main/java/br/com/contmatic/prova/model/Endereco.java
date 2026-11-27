package br.com.contmatic.prova.model;

import java.util.Objects;

import br.com.contmatic.prova.constantes.EnderecoConstantes;
import br.com.contmatic.prova.util.CepUtil;
import br.com.contmatic.prova.util.ValidacaoUtil;

public class Endereco { // List vai armazenar objetos da classe Endereco

	private String cep;
	private String logradouro;
	private String numero;
	private String complemento;
	private String bairro;
	private String cidade;
	private String estado;

	// get
	public String getCep() {
		return cep;
	}

	public void setCep(String cep) {
		ValidacaoUtil.validarObrigatorio(cep, EnderecoConstantes.MENSAGEM_CEP_OBRIGATORIO);
		CepUtil.validarCep(cep);
		this.cep = cep; // this.cep armazena o valor recebido no atributo
	}

	public String getLogradouro() {
		return logradouro;
	}

	public void setLogradouro(String logradouro) {
		ValidacaoUtil.validarObrigatorio(logradouro, EnderecoConstantes.MENSAGEM_LOGRADOURO_OBRIGATORIO);
		this.logradouro = logradouro;
	}

	public String getNumero() {
		return numero;
	}

	public void setNumero(String numero) {
		ValidacaoUtil.validarObrigatorio(numero, EnderecoConstantes.MENSAGEM_NUMERO_OBRIGATORIO);
		this.numero = numero;
	}

	public String getComplemento() {
		return complemento;
	}

	public void setComplemento(String complemento) {
		this.complemento = complemento;
	}

	public String getBairro() {
		return bairro;
	}

	public void setBairro(String bairro) {
		ValidacaoUtil.validarObrigatorio(bairro, EnderecoConstantes.MENSAGEM_BAIRRO_OBRIGATORIO);
		this.bairro = bairro;
	}

	public String getCidade() {
		return cidade;
	}

	public void setCidade(String cidade) {
		ValidacaoUtil.validarObrigatorio(cidade, EnderecoConstantes.MENSAGEM_CIDADE_OBRIGATORIA);
		this.cidade = cidade;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		ValidacaoUtil.validarObrigatorio(estado, EnderecoConstantes.MENSAGEM_ESTADO_OBRIGATORIO);
		this.estado = estado;
	}

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("Endereco [cep=");
		builder.append(cep);
		builder.append(", logradouro=");
		builder.append(logradouro);
		builder.append(", numero=");
		builder.append(numero);
		builder.append(", complemento=");
		builder.append(complemento);
		builder.append(", bairro=");
		builder.append(bairro);
		builder.append(", cidade=");
		builder.append(cidade);
		builder.append(", estado=");
		builder.append(estado);
		builder.append("]");
		return builder.toString();
	}

	@Override
	public int hashCode() {
		return Objects.hash(bairro, cep, cidade, complemento, estado, logradouro, numero);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (obj == null || getClass() != obj.getClass()) {
			return false;
		}
		Endereco other = (Endereco) obj;
		return Objects.equals(bairro, other.bairro) && Objects.equals(cep, other.cep)
				&& Objects.equals(cidade, other.cidade) && Objects.equals(complemento, other.complemento)
				&& Objects.equals(estado, other.estado) && Objects.equals(logradouro, other.logradouro)
				&& Objects.equals(numero, other.numero);
	}

}

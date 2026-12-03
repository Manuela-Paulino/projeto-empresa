
package br.com.contmatic.prova.model;

import static br.com.contmatic.prova.constantes.EmpresaConstantes.LIMITE_CAPITAL_SOCIAL;
import static br.com.contmatic.prova.constantes.EmpresaConstantes.LIMITE_MAXIMO_ENDERECOS;
import static br.com.contmatic.prova.constantes.EmpresaConstantes.LIMITE_MAXIMO_TELEFONES;
import static br.com.contmatic.prova.constantes.EmpresaConstantes.MENSAGEM_ATIVA_OBRIGATORIA;
import static br.com.contmatic.prova.constantes.EmpresaConstantes.MENSAGEM_CAPITAL_SOCIAL_LIMITE_EXCEDIDO;
import static br.com.contmatic.prova.constantes.EmpresaConstantes.MENSAGEM_CAPITAL_SOCIAL_NAO_POSITIVO;
import static br.com.contmatic.prova.constantes.EmpresaConstantes.MENSAGEM_CAPITAL_SOCIAL_OBRIGATORIO;
import static br.com.contmatic.prova.constantes.EmpresaConstantes.MENSAGEM_CNPJ_OBRIGATORIO;
import static br.com.contmatic.prova.constantes.EmpresaConstantes.MENSAGEM_DATA_ABERTURA_DEVE_SER_HOJE;
import static br.com.contmatic.prova.constantes.EmpresaConstantes.MENSAGEM_DATA_ABERTURA_OBRIGATORIA;
import static br.com.contmatic.prova.constantes.EmpresaConstantes.MENSAGEM_ENDERECOS_LIMITE_EXCEDIDO;
import static br.com.contmatic.prova.constantes.EmpresaConstantes.MENSAGEM_ENDERECOS_OBRIGATORIOS;
import static br.com.contmatic.prova.constantes.EmpresaConstantes.MENSAGEM_ENDERECOS_VAZIOS;
import static br.com.contmatic.prova.constantes.EmpresaConstantes.MENSAGEM_QUANTIDADE_FUNCIONARIOS_NEGATIVA;
import static br.com.contmatic.prova.constantes.EmpresaConstantes.MENSAGEM_QUANTIDADE_FUNCIONARIOS_OBRIGATORIA;
import static br.com.contmatic.prova.constantes.EmpresaConstantes.MENSAGEM_RAZAO_SOCIAL_OBRIGATORIA;
import static br.com.contmatic.prova.constantes.EmpresaConstantes.MENSAGEM_TELEFONES_LIMITE_EXCEDIDO;
import static br.com.contmatic.prova.constantes.EmpresaConstantes.MENSAGEM_TELEFONES_OBRIGATORIOS;
import static br.com.contmatic.prova.constantes.EmpresaConstantes.MENSAGEM_TELEFONES_VAZIOS;
import static br.com.contmatic.prova.util.CnpjUtil.normalizeCnpj;
import static br.com.contmatic.prova.util.CnpjUtil.validateCnpj;
import static br.com.contmatic.prova.util.ValidacaoUtil.validateMaximum;
import static br.com.contmatic.prova.util.ValidacaoUtil.validateNonNegative;
import static br.com.contmatic.prova.util.ValidacaoUtil.validateNotBlank;
import static br.com.contmatic.prova.util.ValidacaoUtil.validateNotEmpty;
import static br.com.contmatic.prova.util.ValidacaoUtil.validateNotNull;
import static br.com.contmatic.prova.util.ValidacaoUtil.validatePositive;
import static br.com.contmatic.prova.util.ValidacaoUtil.validateToday;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

public class Empresa extends Auditoria {
	private String cnpj;
	private String razaoSocial;
	private Integer quantidadeFuncionarios;
	private BigDecimal capitalSocial;
	private LocalDate dataAbertura;
	private Boolean ativa;
	private List<Endereco> enderecos = new ArrayList<>();
	private Set<Telefone> telefones = new HashSet<>();

	public String getCnpj() {
		return cnpj;
	}

	public void setCnpj(String cnpj) {
		validateNotNull(cnpj, MENSAGEM_CNPJ_OBRIGATORIO);
		validateNotBlank(cnpj, MENSAGEM_CNPJ_OBRIGATORIO);
		validateCnpj(cnpj);
		this.cnpj = normalizeCnpj(cnpj);
	}

	public String getRazaoSocial() {
		return razaoSocial;
	}

	public void setRazaoSocial(String razaoSocial) {
		validateNotNull(razaoSocial, MENSAGEM_RAZAO_SOCIAL_OBRIGATORIA);
		validateNotBlank(razaoSocial, MENSAGEM_RAZAO_SOCIAL_OBRIGATORIA);
		this.razaoSocial = razaoSocial;
	}

	public Integer getQuantidadeFuncionarios() {
		return quantidadeFuncionarios;
	}

	public void setQuantidadeFuncionarios(Integer quantidadeFuncionarios) {
		validateNotNull(quantidadeFuncionarios, MENSAGEM_QUANTIDADE_FUNCIONARIOS_OBRIGATORIA);
		validateNonNegative(quantidadeFuncionarios, MENSAGEM_QUANTIDADE_FUNCIONARIOS_NEGATIVA);
		this.quantidadeFuncionarios = quantidadeFuncionarios;
	}

	public BigDecimal getCapitalSocial() {
		return capitalSocial;
	}

	public void setCapitalSocial(BigDecimal capitalSocial) {
		validateNotNull(capitalSocial, MENSAGEM_CAPITAL_SOCIAL_OBRIGATORIO);
		validatePositive(capitalSocial, MENSAGEM_CAPITAL_SOCIAL_NAO_POSITIVO);
		validateMaximum(capitalSocial, LIMITE_CAPITAL_SOCIAL, MENSAGEM_CAPITAL_SOCIAL_LIMITE_EXCEDIDO);
		this.capitalSocial = capitalSocial;
	}

	public LocalDate getDataAbertura() {
		return dataAbertura;
	}

	public void setDataAbertura(LocalDate dataAbertura) {
		validateNotNull(dataAbertura, MENSAGEM_DATA_ABERTURA_OBRIGATORIA);
		validateToday(dataAbertura, MENSAGEM_DATA_ABERTURA_DEVE_SER_HOJE);
		this.dataAbertura = dataAbertura;
	}

	public Boolean getAtiva() {
		return ativa;
	}

	public void setAtiva(Boolean ativa) {
		validateNotNull(ativa, MENSAGEM_ATIVA_OBRIGATORIA);
		this.ativa = ativa;
	}

	public List<Endereco> getEnderecos() {
		return enderecos;
	}

	public void setEnderecos(List<Endereco> enderecos) {
		validateNotNull(enderecos, MENSAGEM_ENDERECOS_OBRIGATORIOS);
		validateNotEmpty(enderecos, MENSAGEM_ENDERECOS_VAZIOS);
		validateMaximum(enderecos, LIMITE_MAXIMO_ENDERECOS, MENSAGEM_ENDERECOS_LIMITE_EXCEDIDO);
		this.enderecos = enderecos;
	}

	public Set<Telefone> getTelefones() {
		return telefones;
	}

	public void setTelefones(Set<Telefone> telefones) {
		validateNotNull(telefones, MENSAGEM_TELEFONES_OBRIGATORIOS);
		validateNotEmpty(telefones, MENSAGEM_TELEFONES_VAZIOS);
		validateMaximum(telefones, LIMITE_MAXIMO_TELEFONES, MENSAGEM_TELEFONES_LIMITE_EXCEDIDO);
		this.telefones = telefones;
	}

	@Override
	public int hashCode() {
		return Objects.hash(cnpj);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (obj == null || getClass() != obj.getClass()) {
			return false;
		}
		Empresa other = (Empresa) obj;
		return cnpj != null && Objects.equals(cnpj, other.cnpj);
	}

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("Empresa [cnpj=");
		builder.append(cnpj);
		builder.append(", razaoSocial=");
		builder.append(razaoSocial);
		builder.append(", quantidadeFuncionarios=");
		builder.append(quantidadeFuncionarios);
		builder.append(", capitalSocial=");
		builder.append(capitalSocial);
		builder.append(", dataAbertura=");
		builder.append(dataAbertura);
		builder.append(", ativa=");
		builder.append(ativa);
		builder.append(", enderecos=");
		builder.append(enderecos);
		builder.append(", telefones=");
		builder.append(telefones);
		builder.append("]");
		return builder.toString();
	}
}

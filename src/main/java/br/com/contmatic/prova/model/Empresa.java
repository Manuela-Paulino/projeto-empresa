package br.com.contmatic.prova.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

import br.com.contmatic.prova.constantes.EmpresaConstantes;
import br.com.contmatic.prova.util.CnpjUtil;
import br.com.contmatic.prova.util.ValidacaoUtil;

public class Empresa {
	// TODO lista de endereço, telefone
	private String cnpj;
	private String razaoSocial;
	private Integer quantidadeFuncionarios;
	private BigDecimal capitalSocial;
	private LocalDate dataAbertura;
	private Boolean ativa; // classe wrapper do primitivo boolean, assim como Integer
	private List<Endereco> enderecos = new ArrayList<>();
	private Set<Telefone> telefones = new HashSet<>(); // permite varios telefones mas nao aceita duplicados
	private Auditoria auditoria;

	public String getCnpj() { // consultar/ obter um valor
		return cnpj;
	}

	public void setCnpj(String cnpj) { // armazenar/ definir um valor
		ValidacaoUtil.validarObrigatorio(cnpj, EmpresaConstantes.MENSAGEM_CNPJ_OBRIGATORIO);
		CnpjUtil.validarCnpj(cnpj); // TODO 1 método = 1 função
		this.cnpj = CnpjUtil.normalizarCnpj(cnpj);
	}

	public String getRazaoSocial() {
		return razaoSocial;
	}

	public void setRazaoSocial(String razaoSocial) {
		ValidacaoUtil.validarObrigatorio(razaoSocial, EmpresaConstantes.MENSAGEM_RAZAO_SOCIAL_OBRIGATORIA);
		this.razaoSocial = razaoSocial;
	}

	public Integer getQuantidadeFuncionarios() { // devolve a qtd de funcionarios armazenada no atributo
		return quantidadeFuncionarios;
	}

	public void setQuantidadeFuncionarios(Integer quantidadeFuncionarios) { // recebe uma qtd e armazena no atributo da empresa
		ValidacaoUtil.validarNaoNegativo(quantidadeFuncionarios,
				EmpresaConstantes.MENSAGEM_QUANTIDADE_FUNCIONARIOS_NEGATIVA);
		this.quantidadeFuncionarios = quantidadeFuncionarios;
	}

	public BigDecimal getCapitalSocial() {
		return capitalSocial;
	}

	public void setCapitalSocial(BigDecimal capitalSocial) {
		ValidacaoUtil.validarNaoNegativo(capitalSocial, EmpresaConstantes.MENSAGEM_CAPITAL_SOCIAL_NEGATIVO);
		this.capitalSocial = capitalSocial;
	}

	public LocalDate getDataAbertura() {
		return dataAbertura;
	}

	public void setDataAbertura(LocalDate dataAbertura) {
		this.dataAbertura = dataAbertura;
	}

	public Boolean getAtiva() {
		return ativa;
	}

	public void setAtiva(Boolean ativa) {
		this.ativa = ativa;
	}

	public List<Endereco> getEnderecos() {
		return enderecos;
	}

	public void setEnderecos(List<Endereco> enderecos) {
		this.enderecos = enderecos == null ? new ArrayList<>() : new ArrayList<>(enderecos);
	}

	public Set<Telefone> getTelefones() {
		return telefones;
	}

	public void setTelefones(Set<Telefone> telefones) {
		this.telefones = telefones == null ? new HashSet<>() : new HashSet<>(telefones);
	}

	public Auditoria getAuditoria() {
		return auditoria;
	}

	public void setAuditoria(Auditoria auditoria) {
		this.auditoria = auditoria;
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
		builder.append(", auditoria=");
		builder.append(auditoria);
		builder.append("]");
		return builder.toString();
	}

	@Override
	public int hashCode() { // faz otimização de busca
		return Objects.hash(cnpj);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (obj == null || getClass() != obj.getClass()) { // getClass verifica se o obj recebido pertence à mesma
															// classe do obj atual
			return false; // obj.getClass() devolve a classe do obj recebido
		}
		Empresa other = (Empresa) obj; // converte obj para o tipo Empresa
		return cnpj != null && Objects.equals(cnpj, other.cnpj);
	}
	// TODO primeiro validação e modelagem, depois os testes
	// TODO json e regex
	// TODO equals e hashcode precisam ter os mesmos campos
	// TODO == compara o endereço da memória, não o valor
	// TODO todas as classes de modelagem precisa ter toString, Equals e HashCode
	// TODO StringBuilder com append ao invés do +
	// TODO não pode número mágico
	// TODO tem que retornar se é true ou false, e com base nisso retornar a exceção
}

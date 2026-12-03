
package br.com.contmatic.prova.model;

import static br.com.contmatic.prova.constantes.EmpresaConstantes.LIMITE_CAPITAL_SOCIAL;
import static br.com.contmatic.prova.constantes.EmpresaConstantes.LIMITE_MAXIMO_ENDERECOS;
import static br.com.contmatic.prova.constantes.EmpresaConstantes.LIMITE_MAXIMO_TELEFONES;
import static br.com.contmatic.prova.constantes.EmpresaConstantes.MENSAGEM_ATIVA_OBRIGATORIA;
import static br.com.contmatic.prova.constantes.EmpresaConstantes.MENSAGEM_CAPITAL_SOCIAL_LIMITE_EXCEDIDO;
import static br.com.contmatic.prova.constantes.EmpresaConstantes.MENSAGEM_CAPITAL_SOCIAL_NAO_POSITIVO;
import static br.com.contmatic.prova.constantes.EmpresaConstantes.MENSAGEM_CAPITAL_SOCIAL_OBRIGATORIO;
import static br.com.contmatic.prova.constantes.EmpresaConstantes.MENSAGEM_CNPJ_INVALIDO;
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
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Stream;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

public class EmpresaTest {

	private Empresa empresa;
	private static final String DDD_VALIDO_TESTE = "11";
	private static final String PREFIXO_NUMERO_MOVEL_TESTE = "9";
	private static final int PRIMEIRO_INDICE_NUMERO_TESTE = 0;
	private static final String FORMATO_NUMERO_MOVEL_TESTE = "%s%08d";

	@BeforeEach
	void criarEmpresa() {
		empresa = new Empresa();
	}

	@Test
	void deve_guardar_a_razao_social_informada() {
		empresa.setRazaoSocial("Padaria Pão Bom");
		assertThat(empresa.getRazaoSocial(), is("Padaria Pão Bom"));
	}

	@ParameterizedTest
	@MethodSource("razoesSociaisInvalidas")
	void nao_deve_aceitar_razao_social_invalida(String razaoSocial) {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
				() -> empresa.setRazaoSocial(razaoSocial));
		assertEquals(MENSAGEM_RAZAO_SOCIAL_OBRIGATORIA, erro.getMessage());
	}

	private static Stream<String> razoesSociaisInvalidas() {
		return Stream.of((String) null, "", "  ");
	}

	@Test
	void deve_guardar_cnpj_valido() {
		empresa.setCnpj("11.222.333/0001-81");
		assertThat(empresa.getCnpj(), is("11222333000181"));
	}

	@Test
	void nao_deve_aceitar_cnpj_invalido() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
				() -> empresa.setCnpj("11.222.333/0001-82"));
		assertEquals(MENSAGEM_CNPJ_INVALIDO, erro.getMessage());
	}

	@ParameterizedTest
	@MethodSource("cnpjsObrigatorios")
	void nao_deve_aceitar_cnpj_nulo_ou_em_branco(String cnpj) {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> empresa.setCnpj(cnpj));
		assertEquals(MENSAGEM_CNPJ_OBRIGATORIO, erro.getMessage());
	}

	private static Stream<String> cnpjsObrigatorios() {
		return Stream.of((String) null, "", "  ");
	}

	@Test
	void deve_normalizar_cnpj_com_letras_minusculas() {
		empresa.setCnpj("12.abc.345/01de-35");
		assertEquals("12ABC34501DE35", empresa.getCnpj());
	}

	@Test
	void deve_remover_espacos_externos_do_cnpj() {
		empresa.setCnpj("  11.222.333/0001-81  ");
		assertEquals("11222333000181", empresa.getCnpj());
	}

	@Test
	void deve_guardar_quantidade_de_funcionarios_informada() {
		empresa.setQuantidadeFuncionarios(25);
		assertEquals(25, empresa.getQuantidadeFuncionarios());
	}

	@Test
	void deve_aceitar_zero_funcionarios() {
		empresa.setQuantidadeFuncionarios(0);
		assertEquals(0, empresa.getQuantidadeFuncionarios());
	}

	@Test
	void nao_deve_aceitar_quantidade_de_funcionarios_negativa() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
				() -> empresa.setQuantidadeFuncionarios(-5));
		assertEquals(MENSAGEM_QUANTIDADE_FUNCIONARIOS_NEGATIVA, erro.getMessage());
	}

	@Test
	void nao_deve_aceitar_quantidade_de_funcionarios_nula() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
				() -> empresa.setQuantidadeFuncionarios(null));
		assertEquals(MENSAGEM_QUANTIDADE_FUNCIONARIOS_OBRIGATORIA, erro.getMessage());
	}

	@Test
	void deve_guardar_capital_social_informado() {
		BigDecimal capitalSocial = new BigDecimal("1500.50");
		empresa.setCapitalSocial(capitalSocial);
		assertEquals(capitalSocial, empresa.getCapitalSocial());
	}

	@Test
	void nao_deve_aceitar_capital_social_igual_a_zero() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
				() -> empresa.setCapitalSocial(BigDecimal.ZERO));
		assertEquals(MENSAGEM_CAPITAL_SOCIAL_NAO_POSITIVO, erro.getMessage());
	}

	@Test
	void nao_deve_aceitar_capital_social_negativo() {
		BigDecimal capitalSocialNegativo = new BigDecimal("-100.00");
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
				() -> empresa.setCapitalSocial(capitalSocialNegativo));
		assertEquals(MENSAGEM_CAPITAL_SOCIAL_NAO_POSITIVO, erro.getMessage());
	}

	@Test
	void nao_deve_aceitar_capital_social_nulo() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
				() -> empresa.setCapitalSocial(null));
		assertEquals(MENSAGEM_CAPITAL_SOCIAL_OBRIGATORIO, erro.getMessage());
	}

	@Test
	void deve_aceitar_capital_social_igual_ao_limite_maximo() {
		BigDecimal limite = LIMITE_CAPITAL_SOCIAL;
		empresa.setCapitalSocial(limite);
		assertEquals(limite, empresa.getCapitalSocial());
	}

	@Test
	void nao_deve_aceitar_capital_social_acima_do_limite_maximo() {
		BigDecimal valorAcimaDoLimite = LIMITE_CAPITAL_SOCIAL.add(BigDecimal.ONE);
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
				() -> empresa.setCapitalSocial(valorAcimaDoLimite));
		assertEquals(MENSAGEM_CAPITAL_SOCIAL_LIMITE_EXCEDIDO, erro.getMessage());
	}

	@Test
	void deve_guardar_data_abertura_atual() {
		LocalDate hoje = LocalDate.now();
		empresa.setDataAbertura(hoje);
		assertEquals(hoje, empresa.getDataAbertura());
	}

	@Test
	void nao_deve_aceitar_data_abertura_nula() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
				() -> empresa.setDataAbertura(null));
		assertEquals(MENSAGEM_DATA_ABERTURA_OBRIGATORIA, erro.getMessage());
	}

	@Test
	void nao_deve_aceitar_data_abertura_anterior_a_hoje() {
		LocalDate ontem = LocalDate.now().minusDays(1);
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
				() -> empresa.setDataAbertura(ontem));
		assertEquals(MENSAGEM_DATA_ABERTURA_DEVE_SER_HOJE, erro.getMessage());
	}

	@Test
	void nao_deve_aceitar_data_abertura_posterior_a_hoje() {
		LocalDate amanha = LocalDate.now().plusDays(1);
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
				() -> empresa.setDataAbertura(amanha));
		assertEquals(MENSAGEM_DATA_ABERTURA_DEVE_SER_HOJE, erro.getMessage());
	}

	@Test
	void deve_definir_empresa_como_ativa() {
		empresa.setAtiva(true);
		assertEquals(Boolean.TRUE, empresa.getAtiva());
	}

	@Test
	void deve_definir_empresa_como_inativa() {
		empresa.setAtiva(false);
		assertEquals(Boolean.FALSE, empresa.getAtiva());
	}

	@Test
	void nao_deve_aceitar_situacao_ativa_nula() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> empresa.setAtiva(null));
		assertEquals(MENSAGEM_ATIVA_OBRIGATORIA, erro.getMessage());
	}

	@Test
	void deve_retornar_lista_de_enderecos_vazia_inicialmente() {
		assertTrue(empresa.getEnderecos().isEmpty());
	}

	@Test
	void deve_guardar_lista_de_enderecos_informada() {
		List<Endereco> enderecos = new ArrayList<>();
		Endereco endereco = criarEnderecoValido();
		enderecos.add(endereco);
		empresa.setEnderecos(enderecos);
		assertEquals(1, empresa.getEnderecos().size());
		assertTrue(empresa.getEnderecos().contains(endereco));
	}

	@Test
	void nao_deve_aceitar_lista_de_enderecos_nula() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> empresa.setEnderecos(null));
		assertEquals(MENSAGEM_ENDERECOS_OBRIGATORIOS, erro.getMessage());
	}

	@Test
	void nao_deve_aceitar_lista_de_enderecos_vazia() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
				() -> empresa.setEnderecos(new ArrayList<>()));
		assertEquals(MENSAGEM_ENDERECOS_VAZIOS, erro.getMessage());
	}

	@Test
	void deve_manter_a_mesma_lista_de_enderecos_recebida() {
		List<Endereco> enderecos = new ArrayList<>();
		enderecos.add(criarEnderecoValido());
		empresa.setEnderecos(enderecos);
		assertSame(enderecos, empresa.getEnderecos());
	}

	@Test
	void deve_retornar_conjunto_de_telefones_vazio_inicialmente() {
		assertTrue(empresa.getTelefones().isEmpty());
	}

	@Test
	void deve_guardar_conjunto_de_telefones_informado() {
		Set<Telefone> telefones = new HashSet<>();
		Telefone telefone = criarTelefoneValido();
		telefones.add(telefone);
		empresa.setTelefones(telefones);
		assertEquals(1, empresa.getTelefones().size());
		assertTrue(empresa.getTelefones().contains(telefone));
	}

	@Test
	void nao_deve_aceitar_conjunto_de_telefones_nulo() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> empresa.setTelefones(null));
		assertEquals(MENSAGEM_TELEFONES_OBRIGATORIOS, erro.getMessage());
	}

	@Test
	void nao_deve_aceitar_conjunto_de_telefones_vazio() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
				() -> empresa.setTelefones(new HashSet<>()));
		assertEquals(MENSAGEM_TELEFONES_VAZIOS, erro.getMessage());
	}

	@Test
	void deve_manter_o_mesmo_conjunto_de_telefones_recebido() {
		Set<Telefone> telefones = new HashSet<>();
		telefones.add(criarTelefoneValido());
		empresa.setTelefones(telefones);
		assertSame(telefones, empresa.getTelefones());
	}

	@Test
	void deve_aceitar_lista_de_enderecos_no_limite_maximo() {
		List<Endereco> enderecos = new ArrayList<>();
		for (int indice = 0; indice < LIMITE_MAXIMO_ENDERECOS; indice++) {
			enderecos.add(criarEnderecoValido());
		}
		empresa.setEnderecos(enderecos);
		assertEquals(LIMITE_MAXIMO_ENDERECOS, empresa.getEnderecos().size());
	}

	@Test
	void nao_deve_aceitar_lista_de_enderecos_acima_do_limite_maximo() {
		List<Endereco> enderecos = new ArrayList<>();
		for (int indice = 0; indice <= LIMITE_MAXIMO_ENDERECOS; indice++) {
			enderecos.add(criarEnderecoValido());
		}
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
				() -> empresa.setEnderecos(enderecos));
		assertEquals(MENSAGEM_ENDERECOS_LIMITE_EXCEDIDO, erro.getMessage());
	}

	@Test
	void deve_aceitar_conjunto_de_telefones_no_limite_maximo() {
		Set<Telefone> telefones = new HashSet<>();
		for (int indice = 0; indice < LIMITE_MAXIMO_TELEFONES; indice++) {
			telefones.add(criarTelefoneValido(gerarNumeroMovel(indice)));
		}
		empresa.setTelefones(telefones);
		assertEquals(LIMITE_MAXIMO_TELEFONES, empresa.getTelefones().size());
	}

	@Test
	void nao_deve_aceitar_conjunto_de_telefones_acima_do_limite_maximo() {
		Set<Telefone> telefones = new HashSet<>();
		for (int indice = 0; indice <= LIMITE_MAXIMO_TELEFONES; indice++) {
			telefones.add(criarTelefoneValido(gerarNumeroMovel(indice)));
		}
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
				() -> empresa.setTelefones(telefones));
		assertEquals(MENSAGEM_TELEFONES_LIMITE_EXCEDIDO, erro.getMessage());
	}

	@Test
	void deve_retornar_to_string_com_atributos_nulos() {
		assertEquals(
				"Empresa [cnpj=null, razaoSocial=null, quantidadeFuncionarios=null, capitalSocial=null, dataAbertura=null, ativa=null, "
						+ "enderecos=[], telefones=[]]",
				empresa.toString());
	}

	@Test
	void deve_retornar_to_string_com_atributos_preenchidos() {
		LocalDate dataAbertura = LocalDate.now();
		empresa.setCnpj("11.222.333/0001-81");
		empresa.setRazaoSocial("Padaria Pão Bom");
		empresa.setQuantidadeFuncionarios(25);
		empresa.setCapitalSocial(new BigDecimal("1500.50"));
		empresa.setDataAbertura(dataAbertura);
		empresa.setAtiva(true);
		String resultadoEsperado = String.format(
				"Empresa [cnpj=11222333000181, razaoSocial=Padaria Pão Bom, quantidadeFuncionarios=25, capitalSocial=1500.50, dataAbertura=%s, ativa=true, enderecos=[], telefones=[]]",
				dataAbertura);
		assertEquals(resultadoEsperado, empresa.toString());
	}

	@Test
	void deve_considerar_iguais_empresas_com_o_mesmo_cnpj() {
		empresa.setCnpj("11.222.333/0001-81");
		Empresa outraEmpresa = new Empresa();
		outraEmpresa.setCnpj("11.222.333/0001-81");
		assertEquals(empresa, outraEmpresa);
	}

	@Test
	void deve_considerar_iguais_empresas_com_cnpj_normalizado() {
		empresa.setCnpj("11.222.333/0001-81");
		Empresa outraEmpresa = new Empresa();
		outraEmpresa.setCnpj("  11.222.333/0001-81  ");
		assertEquals(empresa, outraEmpresa);
	}

	@Test
	void deve_considerar_iguais_empresas_com_mesmo_cnpj_e_dados_diferentes() {
		empresa.setCnpj("11.222.333/0001-81");
		empresa.setRazaoSocial("Padaria Pão Bom");
		Empresa outraEmpresa = new Empresa();
		outraEmpresa.setCnpj("11.222.333/0001-81");
		outraEmpresa.setRazaoSocial("Mercado Central");
		assertEquals(empresa, outraEmpresa);
	}

	@Test
	void nao_deve_considerar_iguais_empresas_com_cnpj_diferente() {
		empresa.setCnpj("11.222.333/0001-81");
		Empresa outraEmpresa = new Empresa();
		outraEmpresa.setCnpj("86.000.470/3154-06");
		assertNotEquals(empresa, outraEmpresa);
	}

	@Test
	void nao_deve_considerar_iguais_empresas_sem_cnpj() {
		Empresa outraEmpresa = new Empresa();
		assertNotEquals(empresa, outraEmpresa);
	}

	@Test
	void deve_considerar_igual_a_propria_empresa() {
		assertThat(empresa.equals(empresa), is(true));
	}

	@Test
	void nao_deve_considerar_igual_a_objeto_nulo() {
		assertNotEquals(null, empresa);
	}

	@Test
	void nao_deve_considerar_igual_a_objeto_de_outra_classe() {
		assertNotEquals(empresa, new Object());
	}

	@Test
	void deve_gerar_mesmo_hashcode_para_empresas_com_mesmo_cnpj() {
		empresa.setCnpj("11.222.333/0001-81");
		Empresa outraEmpresa = new Empresa();
		outraEmpresa.setCnpj("11.222.333/0001-81");
		assertEquals(empresa.hashCode(), outraEmpresa.hashCode());
	}

	private Endereco criarEnderecoValido() {
		Endereco endereco = new Endereco();
		endereco.setCep("12345-678");
		endereco.setLogradouro("Rua das Flores");
		endereco.setNumero("100");
		endereco.setBairro("Centro");
		endereco.setCidade("São Paulo");
		endereco.setEstado("SP");
		preencherAuditoria(endereco);
		return endereco;
	}

	private Telefone criarTelefoneValido() {
		return criarTelefoneValido(gerarNumeroMovel(PRIMEIRO_INDICE_NUMERO_TESTE));
	}

	private Telefone criarTelefoneValido(String numero) {
		Telefone telefone = new Telefone();
		telefone.setDdd(DDD_VALIDO_TESTE);
		telefone.setNumero(numero);
		preencherAuditoria(telefone);
		return telefone;
	}

	private String gerarNumeroMovel(int indice) {
		return String.format(FORMATO_NUMERO_MOVEL_TESTE, PREFIXO_NUMERO_MOVEL_TESTE, indice);
	}

	private void preencherAuditoria(Auditoria auditoria) {
		LocalDateTime dataHora = LocalDateTime.now();
		auditoria.setUsuarioCriacao("Manuela");
		auditoria.setUsuarioAlteracao("Manuela");
		auditoria.setIpCriacao("192.168.0.1");
		auditoria.setIpAlteracao("192.168.0.2");
		auditoria.setDataHoraCriacao(dataHora);
		auditoria.setDataHoraAlteracao(dataHora);
	}
}

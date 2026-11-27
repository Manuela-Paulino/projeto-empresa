package br.com.contmatic.prova.model;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;
import static org.junit.jupiter.api.Assertions.assertEquals; //isEmpty() verifica se a coleção está vazia
import static org.junit.jupiter.api.Assertions.assertFalse; //size() retorna a uantidade de elementos
import static org.junit.jupiter.api.Assertions.assertNull; //contains() verifica se determinado elemento está na coleção
import static org.junit.jupiter.api.Assertions.assertThrows; //clear() remove todos os elementos da coleção
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import br.com.contmatic.prova.constantes.EmpresaConstantes;

public class EmpresaTest {
	private Empresa empresa;

	@BeforeEach // roda antes de CADA teste: empresa nova
	void criarEmpresa() {
		empresa = new Empresa();
	}

	@Test
	void deve_guardar_a_razao_social_informada() {
		empresa.setRazaoSocial("Padaria Pão Bom"); // armazenar
		assertThat(empresa.getRazaoSocial(), is("Padaria Pão Bom")); // verificar se o valor obtido (primeiro) é igual
																		// ao esperado (segundo)
	}

	@Test
	void nao_deve_aceitar_razao_social_em_branco() {
		IllegalArgumentException erro = assertThrows( // assertThrows executa o cód informado e devolve a exceção que
														// foi lançada
				IllegalArgumentException.class, // .class: verifica o tipo da exceção, não a classe que executou a
												// validação
				() -> empresa.setRazaoSocial("  ")); // () não recebe parâmetro -> (representa a ação que será executada
														// pelo assertThrows())
		assertEquals(EmpresaConstantes.MENSAGEM_RAZAO_SOCIAL_OBRIGATORIA, // confere se as mensagens são as mesmas
				erro.getMessage());
	}

	@Test
	void nao_deve_aceitar_razao_social_nula() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
				() -> empresa.setRazaoSocial(null));
		assertEquals(EmpresaConstantes.MENSAGEM_RAZAO_SOCIAL_OBRIGATORIA, erro.getMessage());
	}

	@Test
	void nao_deve_aceitar_razao_social_vazia() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> empresa.setRazaoSocial(""));
		assertEquals(EmpresaConstantes.MENSAGEM_RAZAO_SOCIAL_OBRIGATORIA, erro.getMessage());
	}

	@Test
	void deve_guardar_cnpj_valido() {
		empresa.setCnpj("11.222.333/0001-81"); // armazenar
		assertThat(empresa.getCnpj(), is("11222333000181"));
	}

	@Test
	void nao_deve_aceitar_cnpj_invalido() {
		IllegalArgumentException erro = assertThrows( // assertThrows executa o cód informado e devolve a exceção que
														// foi lançada
				IllegalArgumentException.class, // .class: verifica o tipo da exceção, não a classe que executou a
												// validação
				() -> empresa.setCnpj("11.222.333/0001-82")); // () não recebe parâmetro -> (representa a ação que será
																// executada pelo assertThrows())
		assertEquals(EmpresaConstantes.MENSAGEM_CNPJ_INVALIDO, // confere se as mensagens são as mesmas
				erro.getMessage());
	}

	@Test
	void nao_deve_aceitar_cnpj_nulo() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> empresa.setCnpj(null));
		assertEquals(EmpresaConstantes.MENSAGEM_CNPJ_OBRIGATORIO, erro.getMessage());
	}

	@Test
	void nao_deve_aceitar_cnpj_vazio() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> empresa.setCnpj(""));
		assertEquals(EmpresaConstantes.MENSAGEM_CNPJ_OBRIGATORIO, erro.getMessage());
	}

	@Test
	void nao_deve_aceitar_cnpj_em_branco() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> empresa.setCnpj("  "));
		assertEquals(EmpresaConstantes.MENSAGEM_CNPJ_OBRIGATORIO, erro.getMessage());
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
				() -> empresa.setQuantidadeFuncionarios(-5)); // .class: verifica o tipo da exceção, não a classe que
																// executou a validação
		assertEquals(EmpresaConstantes.MENSAGEM_QUANTIDADE_FUNCIONARIOS_NEGATIVA, erro.getMessage());
	}

	@Test
	void deve_aceitar_quantidade_de_funcionarios_nao_informada() {
		empresa.setQuantidadeFuncionarios(null);
		assertNull(empresa.getQuantidadeFuncionarios());
	}

	@Test
	void deve_guardar_capital_social_informado() {
		empresa.setCapitalSocial(new BigDecimal("1500.50"));
		assertEquals(new BigDecimal("1500.50"), empresa.getCapitalSocial());
	}

	@Test
	void deve_aceitar_capital_social_igual_a_zero() {
		empresa.setCapitalSocial(BigDecimal.ZERO);
		assertEquals(BigDecimal.ZERO, empresa.getCapitalSocial());
	}

	@Test
	void nao_deve_aceitar_capital_social_negativo() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
				() -> empresa.setCapitalSocial(new BigDecimal("-1500.50")));
		assertEquals(EmpresaConstantes.MENSAGEM_CAPITAL_SOCIAL_NEGATIVO, erro.getMessage());
	}

	@Test
	void deve_aceitar_capital_social_nao_informado() {
		empresa.setCapitalSocial(null);
		assertNull(empresa.getCapitalSocial());
	}

	@Test
	void deve_guardar_data_abertura_informada() {
		LocalDate data = LocalDate.of(2020, 3, 15);
		empresa.setDataAbertura(data);
		assertEquals(data, empresa.getDataAbertura());
	}

	@Test
	void deve_aceitar_data_abertura_nao_informada() {
		empresa.setDataAbertura(null);
		assertNull(empresa.getDataAbertura());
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
	void deve_aceitar_situacao_ativa_nao_informada() {
		empresa.setAtiva(null);
		assertNull(empresa.getAtiva());
	}

	@Test
	void deve_retornar_lista_de_enderecos_vazia_inicialmente() {
		assertTrue(empresa.getEnderecos().isEmpty());
	}

	@Test
	void deve_guardar_lista_de_enderecos_informada() {
		List<Endereco> enderecos = new ArrayList<>();
		Endereco endereco = new Endereco();
		enderecos.add(endereco);
		empresa.setEnderecos(enderecos);
		assertEquals(1, empresa.getEnderecos().size());
		assertTrue(empresa.getEnderecos().contains(endereco));
	}

	@Test
	void deve_criar_lista_vazia_quando_enderecos_for_nulo() {
		empresa.setEnderecos(null);
		assertTrue(empresa.getEnderecos().isEmpty());
	}

	@Test
	void deve_criar_copia_da_lista_de_enderecos_recebida() {
		List<Endereco> enderecos = new ArrayList<>();
		Endereco endereco = new Endereco();
		enderecos.add(endereco);
		empresa.setEnderecos(enderecos);
		enderecos.clear();
		assertEquals(1, empresa.getEnderecos().size());
		assertTrue(empresa.getEnderecos().contains(endereco));
	}

	@Test
	void deve_retornar_conjunto_de_telefones_vazio_inicialmente() {
		assertTrue(empresa.getTelefones().isEmpty());
	}

	@Test
	void deve_guardar_conjunto_de_telefones_informado() {
		Set<Telefone> telefones = new HashSet<>();
		Telefone telefone = new Telefone();
		telefones.add(telefone);
		empresa.setTelefones(telefones);
		assertEquals(1, empresa.getTelefones().size());
		assertTrue(empresa.getTelefones().contains(telefone));
	}

	@Test
	void deve_criar_conjunto_vazio_quando_telefones_for_nulo() {
		empresa.setTelefones(null);
		assertTrue(empresa.getTelefones().isEmpty());
	}

	@Test
	void deve_criar_copia_do_conjunto_de_telefones_recebido() {
		Set<Telefone> telefones = new HashSet<>();
		Telefone telefone = new Telefone();
		telefones.add(telefone);
		empresa.setTelefones(telefones);
		telefones.clear();
		assertEquals(1, empresa.getTelefones().size());
		assertTrue(empresa.getTelefones().contains(telefone));
	}

	@Test
	void deve_guardar_auditoria_informada() {
		Auditoria auditoria = new Auditoria();
		empresa.setAuditoria(auditoria);
		assertEquals(auditoria, empresa.getAuditoria());
	}

	@Test
	void deve_aceitar_auditoria_nao_informada() {
		empresa.setAuditoria(null);
		assertNull(empresa.getAuditoria());
	}

	@Test
	void deve_retornar_to_string_com_atributos_nulos() {
		assertEquals(
				"Empresa [cnpj=null, razaoSocial=null, quantidadeFuncionarios=null, capitalSocial=null, dataAbertura=null, ativa=null, enderecos=[], telefones=[], auditoria=null]",
				empresa.toString());
	}

	@Test
	void deve_retornar_to_string_com_atributos_preenchidos() {
		empresa.setCnpj("11.222.333/0001-81");
		empresa.setRazaoSocial("Padaria Pão Bom");
		empresa.setQuantidadeFuncionarios(25);
		empresa.setCapitalSocial(new BigDecimal("1500.50"));
		empresa.setDataAbertura(LocalDate.of(2020, 3, 15));
		empresa.setAtiva(true);
		assertEquals(
				"Empresa [cnpj=11222333000181, razaoSocial=Padaria Pão Bom, quantidadeFuncionarios=25, capitalSocial=1500.50, dataAbertura=2020-03-15, ativa=true, enderecos=[], telefones=[], auditoria=null]",
				empresa.toString());
	}

	@Test
	void deve_considerar_iguais_empresas_com_o_mesmo_cnpj() {
		empresa.setCnpj("11.222.333/0001-81");
		Empresa outraEmpresa = new Empresa();
		outraEmpresa.setCnpj("11.222.333/0001-81");
		assertTrue(empresa.equals(outraEmpresa));
	}

	@Test
	void deve_considerar_iguais_empresas_com_cnpj_normalizado() {
		empresa.setCnpj("11.222.333/0001-81");
		Empresa outraEmpresa = new Empresa();
		outraEmpresa.setCnpj("  11.222.333/0001-81  ");
		assertTrue(empresa.equals(outraEmpresa));
	}

	@Test
	void deve_considerar_iguais_empresas_com_mesmo_cnpj_e_dados_diferentes() {
		empresa.setCnpj("11.222.333/0001-81");
		empresa.setRazaoSocial("Padaria Pão Bom");
		Empresa outraEmpresa = new Empresa();
		outraEmpresa.setCnpj("11.222.333/0001-81");
		outraEmpresa.setRazaoSocial("Mercado Central");
		assertTrue(empresa.equals(outraEmpresa));
	}

	@Test
	void nao_deve_considerar_iguais_empresas_com_cnpj_diferente() {
		empresa.setCnpj("11.222.333/0001-81");
		Empresa outraEmpresa = new Empresa();
		outraEmpresa.setCnpj("86.000.470/3154-06");
		assertFalse(empresa.equals(outraEmpresa));
	}

	@Test
	void nao_deve_considerar_iguais_empresas_sem_cnpj() {
		Empresa outraEmpresa = new Empresa();
		assertFalse(empresa.equals(outraEmpresa));
	}

	@Test
	void deve_considerar_igual_a_propria_empresa() {
		assertTrue(empresa.equals(empresa));
	}

	@Test
	void nao_deve_considerar_igual_a_objeto_nulo() {
		assertFalse(empresa.equals(null));
	}

	@Test
	void nao_deve_considerar_igual_a_objeto_de_outra_classe() {
		assertFalse(empresa.equals(new Object()));
	}

	@Test
	void deve_gerar_mesmo_hashcode_para_empresas_com_mesmo_cnpj() {
		empresa.setCnpj("11.222.333/0001-81");
		Empresa outraEmpresa = new Empresa();
		outraEmpresa.setCnpj("11.222.333/0001-81");
		assertEquals(empresa.hashCode(), outraEmpresa.hashCode());
	}
}
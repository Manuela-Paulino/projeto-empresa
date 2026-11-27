package br.com.contmatic.prova.model;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import br.com.contmatic.prova.constantes.EnderecoConstantes;

public class EnderecoTest {

	private Endereco endereco;

	@BeforeEach
	void criarEndereco() {
		endereco = new Endereco();
	}

	// GETTERS E SETTERS

	@Test
	void deve_guardar_a_cidade_informada() {
		endereco.setCidade("São Paulo");
		assertThat(endereco.getCidade(), is("São Paulo"));
	}

	@Test
	void nao_deve_aceitar_cidade_em_branco() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> endereco.setCidade(" "));
		assertEquals(EnderecoConstantes.MENSAGEM_CIDADE_OBRIGATORIA, erro.getMessage());
	}

	@Test
	void nao_deve_aceitar_cidade_nula() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> endereco.setCidade(null));
		assertEquals(EnderecoConstantes.MENSAGEM_CIDADE_OBRIGATORIA, erro.getMessage());
	}

	@Test
	void nao_deve_aceitar_cidade_vazia() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> endereco.setCidade(""));
		assertEquals(EnderecoConstantes.MENSAGEM_CIDADE_OBRIGATORIA, erro.getMessage());
	}

	@Test
	void deve_guardar_o_logradouro_informado() {
		endereco.setLogradouro("Avenida Paulista");
		assertThat(endereco.getLogradouro(), is("Avenida Paulista"));
	}

	@Test
	void nao_deve_aceitar_logradouro_em_branco() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> endereco.setLogradouro(" "));
		assertEquals(EnderecoConstantes.MENSAGEM_LOGRADOURO_OBRIGATORIO, erro.getMessage());
	}

	@Test
	void nao_deve_aceitar_logradouro_nulo() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
				() -> endereco.setLogradouro(null));
		assertEquals(EnderecoConstantes.MENSAGEM_LOGRADOURO_OBRIGATORIO, erro.getMessage());
	}

	@Test
	void nao_deve_aceitar_logradouro_vazio() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> endereco.setLogradouro(""));
		assertEquals(EnderecoConstantes.MENSAGEM_LOGRADOURO_OBRIGATORIO, erro.getMessage());
	}

	@Test
	void deve_guardar_cep_valido() {
		endereco.setCep("01001-000");
		assertThat(endereco.getCep(), is("01001-000"));
	}

	@Test
	void nao_deve_aceitar_cep_em_branco() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> endereco.setCep(" "));
		assertEquals(EnderecoConstantes.MENSAGEM_CEP_OBRIGATORIO, erro.getMessage());
	}

	@Test
	void nao_deve_aceitar_cep_com_formato_invalido() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
				() -> endereco.setCep("0100-1000"));
		assertEquals(EnderecoConstantes.MENSAGEM_CEP_INVALIDO, erro.getMessage());
	}

	@Test
	void nao_deve_aceitar_cep_nulo() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> endereco.setCep(null));
		assertEquals(EnderecoConstantes.MENSAGEM_CEP_OBRIGATORIO, erro.getMessage());
	}

	@Test
	void nao_deve_aceitar_cep_vazio() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> endereco.setCep(""));
		assertEquals(EnderecoConstantes.MENSAGEM_CEP_OBRIGATORIO, erro.getMessage());
	}

	@Test
	void nao_deve_aceitar_cep_com_espacos_externos() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
				() -> endereco.setCep(" 01001-000 "));
		assertEquals(EnderecoConstantes.MENSAGEM_CEP_INVALIDO, erro.getMessage());
	}

	@Test
	void deve_guardar_numero_informado() {
		endereco.setNumero("123");
		assertThat(endereco.getNumero(), is("123"));
	}

	@Test
	void nao_deve_aceitar_numero_nulo() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> endereco.setNumero(null));
		assertEquals(EnderecoConstantes.MENSAGEM_NUMERO_OBRIGATORIO, erro.getMessage());
	}

	@Test
	void nao_deve_aceitar_numero_vazio() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> endereco.setNumero(""));
		assertEquals(EnderecoConstantes.MENSAGEM_NUMERO_OBRIGATORIO, erro.getMessage());
	}

	@Test
	void nao_deve_aceitar_numero_em_branco() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> endereco.setNumero("   "));
		assertEquals(EnderecoConstantes.MENSAGEM_NUMERO_OBRIGATORIO, erro.getMessage());
	}

	@Test
	void deve_guardar_complemento_informado() {
		endereco.setComplemento("Apto 10");
		assertThat(endereco.getComplemento(), is("Apto 10"));
	}

	@Test
	void deve_aceitar_complemento_nulo() {
		endereco.setComplemento(null);
		assertNull(endereco.getComplemento());
	}

	@Test
	void deve_guardar_bairro_informado() {
		endereco.setBairro("Centro");
		assertThat(endereco.getBairro(), is("Centro"));
	}

	@Test
	void nao_deve_aceitar_bairro_nulo() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> endereco.setBairro(null));
		assertEquals(EnderecoConstantes.MENSAGEM_BAIRRO_OBRIGATORIO, erro.getMessage());
	}

	@Test
	void nao_deve_aceitar_bairro_vazio() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> endereco.setBairro(""));
		assertEquals(EnderecoConstantes.MENSAGEM_BAIRRO_OBRIGATORIO, erro.getMessage());
	}

	@Test
	void nao_deve_aceitar_bairro_em_branco() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> endereco.setBairro("   "));
		assertEquals(EnderecoConstantes.MENSAGEM_BAIRRO_OBRIGATORIO, erro.getMessage());
	}

	@Test
	void deve_guardar_estado_informado() {
		endereco.setEstado("SP");
		assertThat(endereco.getEstado(), is("SP"));
	}

	@Test
	void nao_deve_aceitar_estado_nulo() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> endereco.setEstado(null));
		assertEquals(EnderecoConstantes.MENSAGEM_ESTADO_OBRIGATORIO, erro.getMessage());
	}

	@Test
	void nao_deve_aceitar_estado_vazio() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> endereco.setEstado(""));
		assertEquals(EnderecoConstantes.MENSAGEM_ESTADO_OBRIGATORIO, erro.getMessage());
	}

	@Test
	void nao_deve_aceitar_estado_em_branco() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> endereco.setEstado("   "));
		assertEquals(EnderecoConstantes.MENSAGEM_ESTADO_OBRIGATORIO, erro.getMessage());
	}

	// TOSTRING

	@Test
	void deve_retornar_representacao_textual_do_endereco() {
		preencherEndereco(endereco);
		assertEquals(
				"Endereco [cep=01001-000, logradouro=Avenida Paulista, "
						+ "numero=123, complemento=Apto 10, bairro=Centro, " + "cidade=São Paulo, estado=SP]",
				endereco.toString());
	}

	@Test
	void deve_retornar_verdadeiro_quando_comparar_objeto_com_ele_mesmo() {
		assertTrue(endereco.equals(endereco));
	}

	@Test
	void nao_deve_considerar_igual_a_objeto_nulo() {
		assertFalse(endereco.equals(null));
	}

	@Test
	void nao_deve_considerar_igual_a_objeto_de_outra_classe() {
		assertFalse(endereco.equals(new Object()));
	}

	@Test
	void deve_considerar_iguais_enderecos_com_os_mesmos_dados() {
		preencherEndereco(endereco);
		Endereco endereco2 = new Endereco();
		preencherEndereco(endereco2);
		assertTrue(endereco.equals(endereco2));
	}

	@Test
	void nao_deve_considerar_iguais_enderecos_com_bairro_diferente() {
		preencherEndereco(endereco);
		Endereco endereco2 = new Endereco();
		preencherEndereco(endereco2);
		endereco2.setBairro("Jardins");
		assertFalse(endereco.equals(endereco2));
	}

	@Test
	void nao_deve_considerar_iguais_enderecos_com_cep_diferente() {
		preencherEndereco(endereco);
		Endereco endereco2 = new Endereco();
		preencherEndereco(endereco2);
		endereco2.setCep("01002-000");
		assertFalse(endereco.equals(endereco2));
	}

	@Test
	void nao_deve_considerar_iguais_enderecos_com_cidade_diferente() {
		preencherEndereco(endereco);
		Endereco endereco2 = new Endereco();
		preencherEndereco(endereco2);
		endereco2.setCidade("Guarulhos");
		assertFalse(endereco.equals(endereco2));
	}

	@Test
	void nao_deve_considerar_iguais_enderecos_com_complemento_diferente() {
		preencherEndereco(endereco);
		Endereco endereco2 = new Endereco();
		preencherEndereco(endereco2);
		endereco2.setComplemento("Casa");
		assertFalse(endereco.equals(endereco2));
	}

	@Test
	void deve_considerar_iguais_enderecos_com_complemento_nulo() {
		endereco.setCep("01001-000");
		endereco.setLogradouro("Avenida Paulista");
		endereco.setNumero("123");
		endereco.setBairro("Centro");
		endereco.setCidade("São Paulo");
		endereco.setEstado("SP");
		Endereco endereco2 = new Endereco();
		endereco2.setCep("01001-000");
		endereco2.setLogradouro("Avenida Paulista");
		endereco2.setNumero("123");
		endereco2.setBairro("Centro");
		endereco2.setCidade("São Paulo");
		endereco2.setEstado("SP");
		assertTrue(endereco.equals(endereco2));
	}

	@Test
	void nao_deve_considerar_iguais_enderecos_com_estado_diferente() {
		preencherEndereco(endereco);
		Endereco endereco2 = new Endereco();
		preencherEndereco(endereco2);
		endereco2.setEstado("RJ");
		assertFalse(endereco.equals(endereco2));
	}

	@Test
	void nao_deve_considerar_iguais_enderecos_com_logradouro_diferente() {
		preencherEndereco(endereco);
		Endereco endereco2 = new Endereco();
		preencherEndereco(endereco2);
		endereco2.setLogradouro("Rua das Flores");
		assertFalse(endereco.equals(endereco2));
	}

	@Test
	void nao_deve_considerar_iguais_enderecos_com_numero_diferente() {
		preencherEndereco(endereco);
		Endereco endereco2 = new Endereco();
		preencherEndereco(endereco2);
		endereco2.setNumero("456");
		assertFalse(endereco.equals(endereco2));
	}

	@Test
	void deve_gerar_hashcode_igual_para_enderecos_iguais() {
		preencherEndereco(endereco);
		Endereco endereco2 = new Endereco();
		preencherEndereco(endereco2);
		assertEquals(endereco.hashCode(), endereco2.hashCode());
	}

	private void preencherEndereco(Endereco endereco) {
		endereco.setCep("01001-000");
		endereco.setLogradouro("Avenida Paulista");
		endereco.setNumero("123");
		endereco.setComplemento("Apto 10");
		endereco.setBairro("Centro");
		endereco.setCidade("São Paulo");
		endereco.setEstado("SP");
	}
}
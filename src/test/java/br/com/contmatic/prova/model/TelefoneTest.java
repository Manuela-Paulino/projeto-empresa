package br.com.contmatic.prova.model;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import br.com.contmatic.prova.constantes.TelefoneConstantes;

public class TelefoneTest {

	private Telefone telefone;

	@BeforeEach
	void criarTelefone() {
		telefone = new Telefone();
	}

	@Test
	void deve_armazenar_ddd_valido() {
		telefone.setDdd("11");
		assertThat(telefone.getDdd(), is("11"));
	}

	@Test
	void nao_deve_aceitar_ddd_nulo() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> telefone.setDdd(null));
		assertEquals(TelefoneConstantes.MENSAGEM_DDD_OBRIGATORIO, erro.getMessage());
	}

	@Test
	void nao_deve_aceitar_ddd_vazio() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> telefone.setDdd(""));
		assertEquals(TelefoneConstantes.MENSAGEM_DDD_OBRIGATORIO, erro.getMessage());
	}

	@Test
	void nao_deve_aceitar_ddd_em_branco() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> telefone.setDdd("   "));
		assertEquals(TelefoneConstantes.MENSAGEM_DDD_OBRIGATORIO, erro.getMessage());
	}

	@Test
	void nao_deve_aceitar_ddd_com_formato_invalido() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> telefone.setDdd("1A"));
		assertEquals(TelefoneConstantes.MENSAGEM_DDD_INVALIDO, erro.getMessage());
	}

	@Test
	void deve_armazenar_telefone_fixo_valido() {
		telefone.setNumero("3333-4444");
		assertThat(telefone.getNumero(), is("3333-4444"));
	}

	@Test
	void deve_armazenar_telefone_movel_valido() {
		telefone.setNumero("99999-4444");
		assertThat(telefone.getNumero(), is("99999-4444"));
	}

	@Test
	void nao_deve_aceitar_numero_nulo() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> telefone.setNumero(null));
		assertEquals(TelefoneConstantes.MENSAGEM_NUMERO_OBRIGATORIO, erro.getMessage());
	}

	@Test
	void nao_deve_aceitar_numero_vazio() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> telefone.setNumero(""));
		assertEquals(TelefoneConstantes.MENSAGEM_NUMERO_OBRIGATORIO, erro.getMessage());
	}

	@Test
	void nao_deve_aceitar_numero_em_branco() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> telefone.setNumero("   "));
		assertEquals(TelefoneConstantes.MENSAGEM_NUMERO_OBRIGATORIO, erro.getMessage());
	}

	@Test
	void nao_deve_aceitar_numero_com_formato_invalido() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
				() -> telefone.setNumero("333A-4444"));
		assertEquals(TelefoneConstantes.MENSAGEM_NUMERO_INVALIDO, erro.getMessage());
	}

	@Test
	void deve_retornar_representacao_textual_do_telefone() {
		telefone.setDdd("11");
		telefone.setNumero("3333-4444");
		assertEquals("Telefone [ddd=11, numero=3333-4444]", telefone.toString());
	}

	@Test
	void deve_retornar_verdadeiro_quando_comparar_objeto_com_ele_mesmo() {
		assertTrue(telefone.equals(telefone));
	}

	@Test
	void nao_deve_considerar_igual_a_objeto_nulo() {
		assertFalse(telefone.equals(null));
	}

	@Test
	void nao_deve_considerar_igual_a_objeto_de_outra_classe() {
		assertFalse(telefone.equals(new Object()));
	}

	@Test
	void deve_considerar_iguais_telefones_com_os_mesmos_dados() {
		telefone.setDdd("11");
		telefone.setNumero("3333-4444");
		Telefone telefone2 = new Telefone();
		telefone2.setDdd("11");
		telefone2.setNumero("3333-4444");
		assertTrue(telefone.equals(telefone2));
	}

	@Test
	void nao_deve_considerar_iguais_telefones_com_ddd_diferente() {
		telefone.setDdd("11");
		telefone.setNumero("3333-4444");
		Telefone telefone2 = new Telefone();
		telefone2.setDdd("21");
		telefone2.setNumero("3333-4444");
		assertFalse(telefone.equals(telefone2));
	}

	@Test
	void nao_deve_considerar_iguais_telefones_com_numero_diferente() {
		telefone.setDdd("11");
		telefone.setNumero("3333-4444");
		Telefone telefone2 = new Telefone();
		telefone2.setDdd("11");
		telefone2.setNumero("3333-5555");
		assertFalse(telefone.equals(telefone2));
	}

	@Test
	void nao_deve_considerar_iguais_telefones_sem_ddd() {
		telefone.setNumero("3333-4444");
		Telefone telefone2 = new Telefone();
		telefone2.setNumero("3333-4444");
		assertFalse(telefone.equals(telefone2));
	}

	@Test
	void nao_deve_considerar_iguais_telefones_sem_numero() {
		telefone.setDdd("11");
		Telefone telefone2 = new Telefone();
		telefone2.setDdd("11");
		assertFalse(telefone.equals(telefone2));
	}

	@Test
	void deve_gerar_hashcode_igual_para_telefones_iguais() {
		telefone.setDdd("11");
		telefone.setNumero("3333-4444");
		Telefone telefone2 = new Telefone();
		telefone2.setDdd("11");
		telefone2.setNumero("3333-4444");
		assertEquals(telefone.hashCode(), telefone2.hashCode());
	}
}
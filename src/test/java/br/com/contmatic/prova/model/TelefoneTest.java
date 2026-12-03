package br.com.contmatic.prova.model;

import static br.com.contmatic.prova.constantes.TelefoneConstantes.MENSAGEM_DDD_INVALIDO;
import static br.com.contmatic.prova.constantes.TelefoneConstantes.MENSAGEM_DDD_OBRIGATORIO;
import static br.com.contmatic.prova.constantes.TelefoneConstantes.MENSAGEM_NUMERO_INVALIDO;
import static br.com.contmatic.prova.constantes.TelefoneConstantes.MENSAGEM_NUMERO_OBRIGATORIO;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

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
		assertEquals(MENSAGEM_DDD_OBRIGATORIO, erro.getMessage());
	}

	@Test
	void nao_deve_aceitar_ddd_em_branco() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> telefone.setDdd("   "));
		assertEquals(MENSAGEM_DDD_OBRIGATORIO, erro.getMessage());
	}

	@Test
	void nao_deve_aceitar_ddd_com_formato_invalido() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> telefone.setDdd("1A"));
		assertEquals(MENSAGEM_DDD_INVALIDO, erro.getMessage());
	}

	@Test
	void deve_armazenar_telefone_fixo_valido() {
		telefone.setNumero("3333-4444");
		assertThat(telefone.getNumero(), is("3333-4444"));
	}

	@Test
	void deve_armazenar_telefone_fixo_valido_sem_hifen() {
		telefone.setNumero("33334444");
		assertThat(telefone.getNumero(), is("33334444"));
	}

	@Test
	void deve_armazenar_telefone_movel_valido() {
		telefone.setNumero("99999-4444");
		assertThat(telefone.getNumero(), is("99999-4444"));
	}

	@Test
	void deve_armazenar_telefone_movel_valido_sem_hifen() {
		telefone.setNumero("999994444");
		assertThat(telefone.getNumero(), is("999994444"));
	}

	@Test
	void nao_deve_aceitar_numero_nulo() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> telefone.setNumero(null));
		assertEquals(MENSAGEM_NUMERO_OBRIGATORIO, erro.getMessage());
	}

	@Test
	void nao_deve_aceitar_numero_em_branco() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> telefone.setNumero("   "));
		assertEquals(MENSAGEM_NUMERO_OBRIGATORIO, erro.getMessage());
	}

	@Test
	void nao_deve_aceitar_numero_com_formato_invalido() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
				() -> telefone.setNumero("333A-4444"));
		assertEquals(MENSAGEM_NUMERO_INVALIDO, erro.getMessage());
	}

	@Test
	void deve_retornar_representacao_textual_do_telefone() {
		telefone.setDdd("11");
		telefone.setNumero("3333-4444");
		assertEquals("Telefone [ddd=11, numero=3333-4444]", telefone.toString());
	}

	@Test
	void deve_retornar_verdadeiro_quando_comparar_objeto_com_ele_mesmo() {
		assertThat(telefone.equals(telefone), is(true));
	}

	@Test
	void nao_deve_considerar_igual_a_objeto_nulo() {
		assertNotEquals(null, telefone);
	}

	@Test
	void nao_deve_considerar_igual_a_objeto_de_outra_classe() {
		assertNotEquals(telefone, new Object());
	}

	@Test
	void deve_considerar_iguais_telefones_com_os_mesmos_dados() {
		telefone.setDdd("11");
		telefone.setNumero("3333-4444");
		Telefone telefone2 = new Telefone();
		telefone2.setDdd("11");
		telefone2.setNumero("3333-4444");
		assertEquals(telefone, telefone2);
	}

	@Test
	void nao_deve_considerar_iguais_telefones_com_ddd_diferente() {
		telefone.setDdd("11");
		telefone.setNumero("3333-4444");
		Telefone telefone2 = new Telefone();
		telefone2.setDdd("21");
		telefone2.setNumero("3333-4444");
		assertNotEquals(telefone, telefone2);
	}

	@Test
	void nao_deve_considerar_iguais_telefones_com_numero_diferente() {
		telefone.setDdd("11");
		telefone.setNumero("3333-4444");
		Telefone telefone2 = new Telefone();
		telefone2.setDdd("11");
		telefone2.setNumero("3333-5555");
		assertNotEquals(telefone, telefone2);
	}

	@Test
	void nao_deve_considerar_iguais_telefones_sem_ddd() {
		telefone.setNumero("3333-4444");
		Telefone telefone2 = new Telefone();
		telefone2.setNumero("3333-4444");
		assertNotEquals(telefone, telefone2);
	}

	@Test
	void nao_deve_considerar_iguais_telefones_sem_numero() {
		telefone.setDdd("11");
		Telefone telefone2 = new Telefone();
		telefone2.setDdd("11");
		assertNotEquals(telefone, telefone2);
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
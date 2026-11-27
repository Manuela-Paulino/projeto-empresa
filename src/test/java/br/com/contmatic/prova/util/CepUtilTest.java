package br.com.contmatic.prova.util;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import br.com.contmatic.prova.constantes.EnderecoConstantes;

public class CepUtilTest {

	@Test
	void deve_aceitar_cep_sem_hifen() {
		assertDoesNotThrow( // verifica se a validação termina sem lançar exceção
				() -> CepUtil.validarCep("01001000"));
	}

	@Test
	void deve_aceitar_cep_com_hifen() {
		assertDoesNotThrow(() -> CepUtil.validarCep("01001-000"));
	}

	@Test
	void nao_deve_aceitar_cep_nulo() {

		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> CepUtil.validarCep(null));
		assertEquals(EnderecoConstantes.MENSAGEM_CEP_INVALIDO, erro.getMessage());
	}

	@Test
	void nao_deve_aceitar_cep_vazio() {

		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> CepUtil.validarCep(""));
		assertEquals(EnderecoConstantes.MENSAGEM_CEP_INVALIDO, erro.getMessage());
	} // () -> não recebe parâmetro, representa a ação que será executada pelo
		// assertThrows

	@Test
	void nao_deve_aceitar_cep_em_branco() {

		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> CepUtil.validarCep("  "));
		assertEquals(EnderecoConstantes.MENSAGEM_CEP_INVALIDO, erro.getMessage());
	}

	@Test
	void nao_deve_aceitar_cep_com_menos_de_oito_digitos() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
				() -> CepUtil.validarCep("0100100"));
		assertEquals(EnderecoConstantes.MENSAGEM_CEP_INVALIDO, erro.getMessage());
	}

	@Test
	void nao_deve_aceitar_cep_com_mais_de_oito_digitos() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
				() -> CepUtil.validarCep("010010000"));
		assertEquals(EnderecoConstantes.MENSAGEM_CEP_INVALIDO, erro.getMessage());
	}

	@Test
	void nao_deve_aceitar_cep_com_letras() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
				() -> CepUtil.validarCep("01A01-000"));
		assertEquals(EnderecoConstantes.MENSAGEM_CEP_INVALIDO, erro.getMessage());
	}

	@Test
	void nao_deve_aceitar_cep_com_hifen_em_posicao_incorreta() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
				() -> CepUtil.validarCep("0100-1000"));
		assertEquals(EnderecoConstantes.MENSAGEM_CEP_INVALIDO, erro.getMessage());
	}

	@Test
	void nao_deve_aceitar_cep_com_caracteres_especiais() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
				() -> CepUtil.validarCep("01001@000"));
		assertEquals(EnderecoConstantes.MENSAGEM_CEP_INVALIDO, erro.getMessage());
	}

	@Test
	void nao_deve_aceitar_cep_com_espacos_externos() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
				() -> CepUtil.validarCep(" 01001-000 "));
		assertEquals(EnderecoConstantes.MENSAGEM_CEP_INVALIDO, erro.getMessage());
	} // trim() remove os espaços em branco do começo e do final de um texto
}

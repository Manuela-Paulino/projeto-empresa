package br.com.contmatic.prova.util;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import br.com.contmatic.prova.constantes.TelefoneConstantes;

public class TelefoneUtilTest {

	@Test
	void deve_aceitar_ddd_valido() {
		assertDoesNotThrow(() -> TelefoneUtil.validateAreaCode("11"));
	}

	@Test
	void nao_deve_aceitar_ddd_nulo() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
				() -> TelefoneUtil.validateAreaCode(null));
		assertEquals(TelefoneConstantes.MENSAGEM_DDD_INVALIDO, erro.getMessage());
	}

	@Test
	void nao_deve_aceitar_ddd_vazio() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> TelefoneUtil.validateAreaCode(""));
		assertEquals(TelefoneConstantes.MENSAGEM_DDD_INVALIDO, erro.getMessage());
	}

	@Test
	void nao_deve_aceitar_ddd_em_branco() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
				() -> TelefoneUtil.validateAreaCode("  "));
		assertEquals(TelefoneConstantes.MENSAGEM_DDD_INVALIDO, erro.getMessage());
	}

	@Test
	void nao_deve_aceitar_ddd_iniciado_em_zero() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
				() -> TelefoneUtil.validateAreaCode("01"));
		assertEquals(TelefoneConstantes.MENSAGEM_DDD_INVALIDO, erro.getMessage());
	}

	@Test
	void nao_deve_aceitar_ddd_com_quantidade_incorreta_de_digitos() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
				() -> TelefoneUtil.validateAreaCode("1"));
		assertEquals(TelefoneConstantes.MENSAGEM_DDD_INVALIDO, erro.getMessage());
	}

	@Test
	void nao_deve_aceitar_ddd_com_letras() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
				() -> TelefoneUtil.validateAreaCode("1A"));
		assertEquals(TelefoneConstantes.MENSAGEM_DDD_INVALIDO, erro.getMessage());
	}

	@Test
	void nao_deve_aceitar_ddd_com_espacos_externos() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
				() -> TelefoneUtil.validateAreaCode(" 11 "));
		assertEquals(TelefoneConstantes.MENSAGEM_DDD_INVALIDO, erro.getMessage());
	}

	@Test
	void deve_aceitar_telefone_fixo_com_hifen() {
		assertDoesNotThrow(() -> TelefoneUtil.validatePhoneNumber("3333-4444"));
	}

	@Test
	void deve_aceitar_telefone_fixo_sem_hifen() {
		assertDoesNotThrow(() -> TelefoneUtil.validatePhoneNumber("33334444"));
	}

	@Test
	void nao_deve_aceitar_telefone_fixo_iniciado_fora_da_faixa_permitida() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
				() -> TelefoneUtil.validatePhoneNumber("1333-4444"));
		assertEquals(TelefoneConstantes.MENSAGEM_NUMERO_INVALIDO, erro.getMessage());
	}

	@Test
	void deve_aceitar_telefone_movel_com_hifen() {
		assertDoesNotThrow(() -> TelefoneUtil.validatePhoneNumber("99999-4444"));
	}

	@Test
	void deve_aceitar_telefone_movel_sem_hifen() {
		assertDoesNotThrow(() -> TelefoneUtil.validatePhoneNumber("999994444"));
	}

	@Test
	void nao_deve_aceitar_telefone_movel_iniciado_fora_da_faixa_permitida() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
				() -> TelefoneUtil.validatePhoneNumber("69999-4444"));
		assertEquals(TelefoneConstantes.MENSAGEM_NUMERO_INVALIDO, erro.getMessage());
	}

	@Test
	void nao_deve_aceitar_numero_nulo() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
				() -> TelefoneUtil.validatePhoneNumber(null));
		assertEquals(TelefoneConstantes.MENSAGEM_NUMERO_INVALIDO, erro.getMessage());
	}

	@Test
	void nao_deve_aceitar_numero_vazio() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
				() -> TelefoneUtil.validatePhoneNumber(""));
		assertEquals(TelefoneConstantes.MENSAGEM_NUMERO_INVALIDO, erro.getMessage());
	}

	@Test
	void nao_deve_aceitar_numero_em_branco() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
				() -> TelefoneUtil.validatePhoneNumber("  "));
		assertEquals(TelefoneConstantes.MENSAGEM_NUMERO_INVALIDO, erro.getMessage());
	}

	@Test
	void nao_deve_aceitar_numero_com_letras() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
				() -> TelefoneUtil.validatePhoneNumber("333A-4444"));
		assertEquals(TelefoneConstantes.MENSAGEM_NUMERO_INVALIDO, erro.getMessage());
	}

	@Test
	void nao_deve_aceitar_numero_com_quantidade_incorreta_de_digitos() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
				() -> TelefoneUtil.validatePhoneNumber("333-444"));
		assertEquals(TelefoneConstantes.MENSAGEM_NUMERO_INVALIDO, erro.getMessage());
	}

	@Test
	void nao_deve_aceitar_numero_com_hifen_em_posicao_incorreta() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
				() -> TelefoneUtil.validatePhoneNumber("33-334444"));
		assertEquals(TelefoneConstantes.MENSAGEM_NUMERO_INVALIDO, erro.getMessage());
	}

	@Test
	void nao_deve_aceitar_numero_com_espacos_externos() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
				() -> TelefoneUtil.validatePhoneNumber(" 3333-4444 "));
		assertEquals(TelefoneConstantes.MENSAGEM_NUMERO_INVALIDO, erro.getMessage());
	}
}

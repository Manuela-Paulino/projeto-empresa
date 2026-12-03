package br.com.contmatic.prova.util;

import static br.com.contmatic.prova.constantes.TelefoneConstantes.MENSAGEM_DDD_INVALIDO;
import static br.com.contmatic.prova.constantes.TelefoneConstantes.MENSAGEM_NUMERO_INVALIDO;
import static br.com.contmatic.prova.util.TelefoneUtil.validateAreaCode;
import static br.com.contmatic.prova.util.TelefoneUtil.validatePhoneNumber;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

public class TelefoneUtilTest {

	@Test
	void deve_aceitar_ddd_valido() {
		assertDoesNotThrow(() -> validateAreaCode("11"));
	}

	@ParameterizedTest
	@MethodSource("dddsInvalidos")
	void nao_deve_aceitar_ddd_invalido(String ddd) {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> validateAreaCode(ddd));
		assertEquals(MENSAGEM_DDD_INVALIDO, erro.getMessage());
	}

	private static Stream<String> dddsInvalidos() {
		return Stream.of((String) null, "  ", "01", "1", "1A", " 11 ");
	}

	@Test
	void deve_aceitar_telefone_fixo_com_hifen() {
		assertDoesNotThrow(() -> validatePhoneNumber("3333-4444"));
	}

	@Test
	void deve_aceitar_telefone_fixo_sem_hifen() {
		assertDoesNotThrow(() -> validatePhoneNumber("33334444"));
	}

	@Test
	void deve_aceitar_telefone_movel_com_hifen() {
		assertDoesNotThrow(() -> validatePhoneNumber("99999-4444"));
	}

	@Test
	void deve_aceitar_telefone_movel_sem_hifen() {
		assertDoesNotThrow(() -> validatePhoneNumber("999994444"));
	}

	@ParameterizedTest
	@MethodSource("numerosInvalidos")
	void nao_deve_aceitar_numero_de_telefone_invalido(String numero) {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> validatePhoneNumber(numero));
		assertEquals(MENSAGEM_NUMERO_INVALIDO, erro.getMessage());
	}

	private static Stream<String> numerosInvalidos() {
		return Stream.of((String) null, "  ", "1333-4444", "69999-4444", "333A-4444", "333-444", "33-334444",
				" 3333-4444 ");
	}
}

package br.com.contmatic.prova.util;

import static br.com.contmatic.prova.constantes.EnderecoConstantes.MENSAGEM_CEP_INVALIDO;
import static br.com.contmatic.prova.util.CepUtil.validateZipCode;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

public class CepUtilTest {

	@Test
	void deve_aceitar_cep_sem_hifen() {
		assertDoesNotThrow(() -> validateZipCode("01001000"));
	}

	@Test
	void deve_aceitar_cep_com_hifen() {
		assertDoesNotThrow(() -> validateZipCode("01001-000"));
	}

	@ParameterizedTest
	@MethodSource("cepsInvalidos")
	void nao_deve_aceitar_cep_invalido(String cep) {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> validateZipCode(cep));
		assertEquals(MENSAGEM_CEP_INVALIDO, erro.getMessage());
	}

	private static Stream<String> cepsInvalidos() {
		return Stream.of((String) null, "  ", "0100100", "010010000", "01A01-000", "0100-1000", "01001@000",
				" 01001-000 ");
	}
}

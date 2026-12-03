package br.com.contmatic.prova.util;

import static br.com.contmatic.prova.constantes.EmpresaConstantes.MENSAGEM_CNPJ_INVALIDO;
import static br.com.contmatic.prova.util.CnpjUtil.normalizeCnpj;
import static br.com.contmatic.prova.util.CnpjUtil.validateCnpj;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

public class CnpjUtilTest {

	@Test
	void deve_aceitar_cnpj_numerico_valido() {
		assertDoesNotThrow(() -> validateCnpj("11.222.333/0001-81"));
	}

	@Test
	void deve_aceitar_cnpj_alfanumerico_valido() {
		assertDoesNotThrow(() -> validateCnpj("12.ABC.345/01DE-35"));
	}

	@Test
	void deve_aceitar_cnpj_alfanumerico_em_minusculas() {
		assertDoesNotThrow(() -> validateCnpj("12.abc.345/01de-35"));
	}

	@Test
	void deve_aceitar_cnpj_numerico_sem_formatacao() {
		assertDoesNotThrow(() -> validateCnpj("11222333000181"));
	}

	@Test
	void deve_aceitar_cnpj_alfanumerico_sem_formatacao() {
		assertDoesNotThrow(() -> validateCnpj("12ABC34501DE35"));
	}

	@Test
	void deve_normalizar_cnpj_alfanumerico() {
		String resultado = normalizeCnpj("12.abc.345/01de-35");
		assertEquals("12ABC34501DE35", resultado);
	}

	@Test
	void deve_aceitar_cnpj_com_primeiro_digito_verificador_zero() {
		assertDoesNotThrow(() -> validateCnpj("86.000.470/3154-06"));
	}

	@Test
	void deve_aceitar_cnpj_com_espacos_externos() {
		assertDoesNotThrow(() -> validateCnpj(" 12.ABC.345/01DE-35 "));
	}

	@ParameterizedTest
	@MethodSource("cnpjsInvalidos")
	void nao_deve_aceitar_cnpj_invalido(String cnpj) {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> validateCnpj(cnpj));
		assertEquals(MENSAGEM_CNPJ_INVALIDO, erro.getMessage());
	}

	private static Stream<String> cnpjsInvalidos() {
		return Stream.of((String) null, "  ", "11.222.333/0001-82", "12.ABC.345/01DE-36", "11.111.111/1111-11",
				"12.ABC.345-01DE-35", "11.222.333/0001-91");
	}
}

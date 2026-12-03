package br.com.contmatic.prova.util;

import static br.com.contmatic.prova.util.CpfUtil.validateCpf;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

public class CpfUtilTest {

	private static final String MENSAGEM_CPF_INVALIDO_ESPERADA = "O CPF informado é inválido";

	@Test
	void deve_aceitar_cpf_formatado() {
		assertDoesNotThrow(() -> validateCpf("511.572.358-16"));
	}

	@Test
	void deve_aceitar_cpf_sem_formatacao() {
		assertDoesNotThrow(() -> validateCpf("51157235816"));
	}

	@Test
	void deve_aceitar_cpf_com_primeiro_digito_verificador_zero() {
		assertDoesNotThrow(() -> validateCpf("869.526.632-07"));
	}

	@Test
	void deve_aceitar_cpf_com_segundo_digito_verificador_zero() {
		assertDoesNotThrow(() -> validateCpf("094.124.212-90"));
	}

	@Test
	void deve_aceitar_cpf_com_espacos_externos() {
		assertDoesNotThrow(() -> validateCpf(" 529.982.247-25 "));
	}

	@ParameterizedTest
	@MethodSource("cpfsInvalidos")
	void nao_deve_aceitar_cpf_invalido(String cpf) {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> validateCpf(cpf));
		assertEquals(MENSAGEM_CPF_INVALIDO_ESPERADA, erro.getMessage());
	}

	private static Stream<String> cpfsInvalidos() {
		return Stream.of((String) null, "   ", "5299822472", "529.98A.247-25", "529-982.247.25", "529.982.247-35",
				"529.982.247-26", "111.111.111-11");
	}
}

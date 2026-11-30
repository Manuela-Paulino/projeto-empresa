package br.com.contmatic.prova.util;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.junit.jupiter.api.Test;

public class ValidacaoUtilTest {

	@Test
	void deve_aceitar_texto_preenchido() {
		assertDoesNotThrow(() -> ValidacaoUtil.validateRequired("Contmatic", "Mensagem de erro"));
	}

	@Test
	void nao_deve_aceitar_texto_nulo() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
				() -> ValidacaoUtil.validateRequired((String) null, "Campo obrigatório"));
		assertThat(erro.getMessage(), is("Campo obrigatório"));
	}

	@Test
	void nao_deve_aceitar_texto_em_branco() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
				() -> ValidacaoUtil.validateRequired("   ", "Campo obrigatório"));
		assertThat(erro.getMessage(), is("Campo obrigatório"));
	}

	@Test
	void deve_aceitar_data_hora_preenchida() {
		LocalDateTime dataHora = LocalDateTime.now();
		assertDoesNotThrow(() -> ValidacaoUtil.validateRequired(dataHora, "Data e hora obrigatória"));
	}

	@Test
	void nao_deve_aceitar_data_hora_nula() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
				() -> ValidacaoUtil.validateRequired((LocalDateTime) null, "Data e hora obrigatória"));
		assertThat(erro.getMessage(), is("Data e hora obrigatória"));
	}

	@Test
	void deve_aceitar_numero_inteiro_positivo() {
		assertDoesNotThrow(() -> ValidacaoUtil.validateNonNegative(10, "O valor não pode ser negativo"));
	}

	@Test
	void deve_aceitar_zero_como_numero_inteiro() {
		assertDoesNotThrow(() -> ValidacaoUtil.validateNonNegative(0, "O valor não pode ser negativo"));
	}

	@Test
	void deve_aceitar_numero_inteiro_nulo() {
		assertDoesNotThrow(() -> ValidacaoUtil.validateNonNegative((Integer) null, "O valor não pode ser negativo"));
	}

	@Test
	void nao_deve_aceitar_numero_inteiro_negativo() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
				() -> ValidacaoUtil.validateNonNegative(-1, "O valor não pode ser negativo"));
		assertThat(erro.getMessage(), is("O valor não pode ser negativo"));
	}

	@Test
	void deve_aceitar_bigdecimal_positivo() {
		assertDoesNotThrow(
				() -> ValidacaoUtil.validateNonNegative(new BigDecimal("1500.50"), "O valor não pode ser negativo"));
	}

	@Test
	void deve_aceitar_zero_como_bigdecimal() {
		assertDoesNotThrow(() -> ValidacaoUtil.validateNonNegative(BigDecimal.ZERO, "O valor não pode ser negativo"));
	}

	@Test
	void deve_aceitar_bigdecimal_nulo() {
		assertDoesNotThrow(() -> ValidacaoUtil.validateNonNegative((BigDecimal) null, "O valor não pode ser negativo"));
	}

	@Test
	void nao_deve_aceitar_bigdecimal_negativo() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
				() -> ValidacaoUtil.validateNonNegative(new BigDecimal("-150.50"), "O valor não pode ser negativo"));
		assertThat(erro.getMessage(), is("O valor não pode ser negativo"));
	}
}

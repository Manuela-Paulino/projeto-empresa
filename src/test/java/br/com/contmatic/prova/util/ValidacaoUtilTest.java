package br.com.contmatic.prova.util;

import static br.com.contmatic.prova.util.ValidacaoUtil.validateMaximum;
import static br.com.contmatic.prova.util.ValidacaoUtil.validateNonNegative;
import static br.com.contmatic.prova.util.ValidacaoUtil.validateNotBlank;
import static br.com.contmatic.prova.util.ValidacaoUtil.validateNotEmpty;
import static br.com.contmatic.prova.util.ValidacaoUtil.validatePositive;
import static br.com.contmatic.prova.util.ValidacaoUtil.validateRequired;
import static br.com.contmatic.prova.util.ValidacaoUtil.validateToday;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

public class ValidacaoUtilTest {

	private static final int LIMITE_COLECAO_TESTE = 2;
	private static final BigDecimal LIMITE_VALOR_TESTE = new BigDecimal("1000.00");

	@Test
	void deve_aceitar_texto_preenchido() {
		assertDoesNotThrow(() -> validateRequired("Contmatic", "Mensagem de erro"));
	}

	@Test
	void nao_deve_aceitar_texto_nulo() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
				() -> validateRequired((String) null, "Campo obrigatório"));
		assertThat(erro.getMessage(), is("Campo obrigatório"));
	}

	@Test
	void nao_deve_aceitar_texto_em_branco() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
				() -> validateRequired("   ", "Campo obrigatório"));
		assertThat(erro.getMessage(), is("Campo obrigatório"));
	}

	@Test
	void deve_aceitar_data_hora_preenchida() {
		LocalDateTime dataHora = LocalDateTime.now();
		assertDoesNotThrow(() -> validateRequired(dataHora, "Data e hora obrigatória"));
	}

	@Test
	void nao_deve_aceitar_data_hora_nula() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
				() -> validateRequired((LocalDateTime) null, "Data e hora obrigatória"));
		assertThat(erro.getMessage(), is("Data e hora obrigatória"));
	}

	@Test
	void deve_aceitar_numero_inteiro_positivo() {
		assertDoesNotThrow(() -> validateNonNegative(10, "O valor não pode ser negativo"));
	}

	@Test
	void deve_aceitar_zero_como_numero_inteiro() {
		assertDoesNotThrow(() -> validateNonNegative(0, "O valor não pode ser negativo"));
	}

	@Test
	void deve_aceitar_numero_inteiro_nulo() {
		assertDoesNotThrow(() -> validateNonNegative((Integer) null, "O valor não pode ser negativo"));
	}

	@Test
	void nao_deve_aceitar_numero_inteiro_negativo() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
				() -> validateNonNegative(-1, "O valor não pode ser negativo"));
		assertThat(erro.getMessage(), is("O valor não pode ser negativo"));
	}

	@Test
	void deve_aceitar_bigdecimal_positivo() {
		assertDoesNotThrow(() -> validateNonNegative(new BigDecimal("1500.50"), "O valor não pode ser negativo"));
	}

	@Test
	void deve_aceitar_zero_como_bigdecimal() {
		assertDoesNotThrow(() -> validateNonNegative(BigDecimal.ZERO, "O valor não pode ser negativo"));
	}

	@Test
	void deve_aceitar_bigdecimal_nulo() {
		assertDoesNotThrow(() -> validateNonNegative((BigDecimal) null, "O valor não pode ser negativo"));
	}

	@Test
	void nao_deve_aceitar_bigdecimal_negativo() {
		BigDecimal valorNegativo = new BigDecimal("-150.50");
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
				() -> validateNonNegative(valorNegativo, "O valor não pode ser negativo"));
		assertThat(erro.getMessage(), is("O valor não pode ser negativo"));
	}

	@Test
	void nao_deve_aceitar_texto_nulo_na_validacao_de_branco() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
				() -> validateNotBlank(null, "Campo obrigatório"));
		assertThat(erro.getMessage(), is("Campo obrigatório"));
	}

	@Test
	void deve_aceitar_colecao_nao_vazia() {
		assertDoesNotThrow(() -> validateNotEmpty(List.of("valor"), "Coleção obrigatória"));
	}

	@Test
	void nao_deve_aceitar_colecao_vazia() {
		List<String> valores = new ArrayList<>();
		assertThrows(IllegalArgumentException.class, () -> validateNotEmpty(valores, "Coleção obrigatória"));
	}

	@Test
	void deve_aceitar_colecao_dentro_do_limite_maximo() {
		List<String> valores = List.of("primeiro", "segundo");
		assertDoesNotThrow(() -> validateMaximum(valores, LIMITE_COLECAO_TESTE, "Limite excedido"));
	}

	@Test
	void nao_deve_aceitar_colecao_acima_do_limite_maximo() {
		List<String> valores = List.of("primeiro", "segundo", "terceiro");
		assertThrows(IllegalArgumentException.class,
				() -> validateMaximum(valores, LIMITE_COLECAO_TESTE, "Limite excedido"));
	}

	@Test
	void deve_aceitar_bigdecimal_na_validacao_positiva() {
		assertDoesNotThrow(() -> validatePositive(BigDecimal.ONE, "O valor deve ser positivo"));
	}

	@Test
	void nao_deve_aceitar_bigdecimal_igual_a_zero() {
		assertThrows(IllegalArgumentException.class,
				() -> validatePositive(BigDecimal.ZERO, "O valor deve ser positivo"));
	}

	@Test
	void nao_deve_aceitar_bigdecimal_negativo_na_validacao_positiva() {
		BigDecimal valorNegativo = BigDecimal.ONE.negate();
		assertThrows(IllegalArgumentException.class,
				() -> validatePositive(valorNegativo, "O valor deve ser positivo"));
	}

	@Test
	void deve_aceitar_bigdecimal_igual_ao_limite_maximo() {
		assertDoesNotThrow(() -> validateMaximum(LIMITE_VALOR_TESTE, LIMITE_VALOR_TESTE, "Limite excedido"));
	}

	@Test
	void nao_deve_aceitar_bigdecimal_acima_do_limite_maximo() {
		BigDecimal valorAcimaDoLimite = LIMITE_VALOR_TESTE.add(BigDecimal.ONE);
		assertThrows(IllegalArgumentException.class,
				() -> validateMaximum(valorAcimaDoLimite, LIMITE_VALOR_TESTE, "Limite excedido"));
	}

	@Test
	void deve_aceitar_data_atual() {
		assertDoesNotThrow(() -> validateToday(LocalDate.now(), "A data deve ser hoje"));
	}

	@Test
	void nao_deve_aceitar_data_anterior_a_hoje() {
		LocalDate ontem = LocalDate.now().minusDays(1);
		assertThrows(IllegalArgumentException.class, () -> validateToday(ontem, "A data deve ser hoje"));
	}
}

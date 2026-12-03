package br.com.contmatic.prova;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.concurrent.TimeUnit;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import br.com.contmatic.prova.model.Auditoria;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class RecursosJUnitTest {

	private static boolean classeIniciada;
	private static int ordemExecutada;
	private boolean testeIniciado;

	@BeforeAll
	static void iniciarClasse() {
		classeIniciada = true;
		ordemExecutada = 0;
	}

	@BeforeEach
	void iniciarTeste() {
		testeIniciado = true;
	}

	@AfterEach
	void finalizarTeste() {
		assertTrue(testeIniciado);
		testeIniciado = false;
	}

	@AfterAll
	static void finalizarClasse() {
		assertTrue(classeIniciada);
		classeIniciada = false;
	}

	@ParameterizedTest
	@Order(1)
	@Timeout(value = 5, unit = TimeUnit.SECONDS)
	@ValueSource(ints = { 1, 2, 3 })
	void deve_executar_testes_na_ordem_definida(int ordemEsperada) {
		ordemExecutada++;
		assertEquals(ordemEsperada, ordemExecutada);
		assertTrue(classeIniciada);
		assertTrue(testeIniciado);
	}

	@Test
	@Order(4)
	@Disabled("Teste desabilitado para demonstrar o requisito Ignore da prova.")
	void deve_demonstrar_teste_temporariamente_ignorado() {
		Auditoria auditoria = new Auditoria();
		auditoria.setUsuarioCriacao("Manuela");
		assertEquals("Manuela", auditoria.getUsuarioCriacao());
	}
}

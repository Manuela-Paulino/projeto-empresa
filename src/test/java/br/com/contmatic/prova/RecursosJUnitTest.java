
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

	@Test
	@Order(1)
	@Timeout(value = 5, unit = TimeUnit.SECONDS)
	void deve_executar_primeiro_teste_dentro_do_tempo_limite() {
		ordemExecutada++;
		assertEquals(1, ordemExecutada);
		assertTrue(classeIniciada);
		assertTrue(testeIniciado);
	}

	@Test
	@Order(2)
	void deve_executar_segundo_teste_na_ordem_definida() {
		ordemExecutada++;
		assertEquals(2, ordemExecutada);
		assertTrue(classeIniciada);
		assertTrue(testeIniciado);
	}

	@Test
	@Order(3)
	void deve_executar_terceiro_teste_na_ordem_definida() {
		ordemExecutada++;
		assertEquals(3, ordemExecutada);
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

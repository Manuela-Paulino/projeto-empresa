package br.com.contmatic.prova.model;

import static br.com.contmatic.prova.constantes.AuditoriaConstantes.MENSAGEM_DATA_HORA_ALTERACAO_OBRIGATORIA;
import static br.com.contmatic.prova.constantes.AuditoriaConstantes.MENSAGEM_DATA_HORA_CRIACAO_OBRIGATORIA;
import static br.com.contmatic.prova.constantes.AuditoriaConstantes.MENSAGEM_IP_ALTERACAO_OBRIGATORIO;
import static br.com.contmatic.prova.constantes.AuditoriaConstantes.MENSAGEM_IP_CRIACAO_OBRIGATORIO;
import static br.com.contmatic.prova.constantes.AuditoriaConstantes.MENSAGEM_USUARIO_ALTERACAO_OBRIGATORIO;
import static br.com.contmatic.prova.constantes.AuditoriaConstantes.MENSAGEM_USUARIO_CRIACAO_OBRIGATORIO;
import static java.time.LocalDateTime.of;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.LocalDateTime;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class AuditoriaTest {

	private Auditoria auditoria;

	@BeforeEach
	void criarAuditoria() {
		auditoria = new Auditoria();
	}

	@Test
	void deve_guardar_usuario_criacao_informado() {
		auditoria.setUsuarioCriacao("Manuela");
		assertThat(auditoria.getUsuarioCriacao(), is("Manuela"));
	}

	@Test
	void nao_deve_aceitar_usuario_criacao_nulo() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
				() -> auditoria.setUsuarioCriacao(null));
		assertEquals(MENSAGEM_USUARIO_CRIACAO_OBRIGATORIO, erro.getMessage());
	}

	@Test
	void nao_deve_aceitar_usuario_criacao_em_branco() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
				() -> auditoria.setUsuarioCriacao("  "));
		assertEquals(MENSAGEM_USUARIO_CRIACAO_OBRIGATORIO, erro.getMessage());
	}

	@Test
	void deve_guardar_ip_criacao_informado() {
		auditoria.setIpCriacao("192.168.0.1");
		assertThat(auditoria.getIpCriacao(), is("192.168.0.1"));
	}

	@Test
	void nao_deve_aceitar_ip_criacao_nulo() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
				() -> auditoria.setIpCriacao(null));
		assertEquals(MENSAGEM_IP_CRIACAO_OBRIGATORIO, erro.getMessage());
	}

	@Test
	void nao_deve_aceitar_ip_criacao_em_branco() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
				() -> auditoria.setIpCriacao("  "));
		assertEquals(MENSAGEM_IP_CRIACAO_OBRIGATORIO, erro.getMessage());
	}

	@Test
	void deve_guardar_data_hora_criacao_informada() {
		LocalDateTime dataHora = of(2026, 11, 27, 10, 30);
		auditoria.setDataHoraCriacao(dataHora);
		assertEquals(dataHora, auditoria.getDataHoraCriacao());
	}

	@Test
	void nao_deve_aceitar_data_hora_criacao_nula() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
				() -> auditoria.setDataHoraCriacao(null));
		assertEquals(MENSAGEM_DATA_HORA_CRIACAO_OBRIGATORIA, erro.getMessage());
	}

	@Test
	void deve_guardar_usuario_alteracao_informado() {
		auditoria.setUsuarioAlteracao("Carlos");
		assertThat(auditoria.getUsuarioAlteracao(), is("Carlos"));
	}

	@Test
	void nao_deve_aceitar_usuario_alteracao_nulo() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
				() -> auditoria.setUsuarioAlteracao(null));
		assertEquals(MENSAGEM_USUARIO_ALTERACAO_OBRIGATORIO, erro.getMessage());
	}

	@Test
	void nao_deve_aceitar_usuario_alteracao_em_branco() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
				() -> auditoria.setUsuarioAlteracao("  "));
		assertEquals(MENSAGEM_USUARIO_ALTERACAO_OBRIGATORIO, erro.getMessage());
	}

	@Test
	void deve_guardar_ip_alteracao_informado() {
		auditoria.setIpAlteracao("192.168.0.2");
		assertThat(auditoria.getIpAlteracao(), is("192.168.0.2"));
	}

	@Test
	void nao_deve_aceitar_ip_alteracao_nulo() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
				() -> auditoria.setIpAlteracao(null));
		assertEquals(MENSAGEM_IP_ALTERACAO_OBRIGATORIO, erro.getMessage());
	}

	@Test
	void nao_deve_aceitar_ip_alteracao_em_branco() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
				() -> auditoria.setIpAlteracao("  "));
		assertEquals(MENSAGEM_IP_ALTERACAO_OBRIGATORIO, erro.getMessage());
	}

	@Test
	void deve_guardar_data_hora_alteracao_informada() {
		LocalDateTime dataHora = of(2026, 11, 27, 11, 45);
		auditoria.setDataHoraAlteracao(dataHora);
		assertEquals(dataHora, auditoria.getDataHoraAlteracao());
	}

	@Test
	void nao_deve_aceitar_data_hora_alteracao_nula() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
				() -> auditoria.setDataHoraAlteracao(null));
		assertEquals(MENSAGEM_DATA_HORA_ALTERACAO_OBRIGATORIA, erro.getMessage());
	}

	@Test
	void deve_retornar_to_string_com_atributos_nulos() {
		assertEquals(
				"Auditoria [usuarioCriacao=null, " + "usuarioAlteracao=null, " + "ipCriacao=null, "
						+ "ipAlteracao=null, " + "dataHoraCriacao=null, " + "dataHoraAlteracao=null]",
				auditoria.toString());
	}

	@Test
	void deve_retornar_to_string_com_atributos_preenchidos() {
		LocalDateTime dataHoraCriacao = of(2026, 11, 27, 10, 30);
		LocalDateTime dataHoraAlteracao = of(2026, 11, 27, 11, 45);
		auditoria.setUsuarioCriacao("Manuela");
		auditoria.setUsuarioAlteracao("Carlos");
		auditoria.setIpCriacao("192.168.0.1");
		auditoria.setIpAlteracao("192.168.0.2");
		auditoria.setDataHoraCriacao(dataHoraCriacao);
		auditoria.setDataHoraAlteracao(dataHoraAlteracao);
		assertEquals("Auditoria [usuarioCriacao=Manuela, " + "usuarioAlteracao=Carlos, " + "ipCriacao=192.168.0.1, "
				+ "ipAlteracao=192.168.0.2, " + "dataHoraCriacao=2026-11-27T10:30, "
				+ "dataHoraAlteracao=2026-11-27T11:45]", auditoria.toString());
	}

	@Test
	void deve_considerar_igual_a_propria_auditoria() {
		assertThat(auditoria.equals(auditoria), is(true));
	}

	@Test
	void nao_deve_considerar_igual_a_objeto_nulo() {
		assertNotEquals(null, auditoria);
	}

	@Test
	void nao_deve_considerar_igual_a_objeto_de_outra_classe() {
		assertNotEquals(auditoria, new Object());
	}

	@Test
	void deve_considerar_iguais_auditorias_com_todos_os_atributos_iguais() {
		auditoria = criarAuditoriaPreenchida();
		Auditoria outraAuditoria = criarAuditoriaPreenchida();
		assertEquals(auditoria, outraAuditoria);
	}

	@Test
	void deve_considerar_iguais_auditorias_com_todos_os_atributos_nulos() {
		Auditoria outraAuditoria = new Auditoria();
		assertEquals(auditoria, outraAuditoria);
	}

	@Test
	void nao_deve_considerar_iguais_auditorias_com_usuario_criacao_diferente() {
		auditoria = criarAuditoriaPreenchida();
		Auditoria outraAuditoria = criarAuditoriaPreenchida();
		outraAuditoria.setUsuarioCriacao("Pedro");
		assertNotEquals(auditoria, outraAuditoria);
	}

	@Test
	void nao_deve_considerar_iguais_auditorias_com_usuario_alteracao_diferente() {
		auditoria = criarAuditoriaPreenchida();
		Auditoria outraAuditoria = criarAuditoriaPreenchida();
		outraAuditoria.setUsuarioAlteracao("Pedro");
		assertNotEquals(auditoria, outraAuditoria);
	}

	@Test
	void nao_deve_considerar_iguais_auditorias_com_ip_criacao_diferente() {
		auditoria = criarAuditoriaPreenchida();
		Auditoria outraAuditoria = criarAuditoriaPreenchida();
		outraAuditoria.setIpCriacao("192.168.0.3");
		assertNotEquals(auditoria, outraAuditoria);
	}

	@Test
	void nao_deve_considerar_iguais_auditorias_com_ip_alteracao_diferente() {
		auditoria = criarAuditoriaPreenchida();
		Auditoria outraAuditoria = criarAuditoriaPreenchida();
		outraAuditoria.setIpAlteracao("192.168.0.3");
		assertNotEquals(auditoria, outraAuditoria);
	}

	@Test
	void nao_deve_considerar_iguais_auditorias_com_data_hora_criacao_diferente() {
		auditoria = criarAuditoriaPreenchida();
		Auditoria outraAuditoria = criarAuditoriaPreenchida();
		outraAuditoria.setDataHoraCriacao(of(2026, 11, 27, 12, 30));
		assertNotEquals(auditoria, outraAuditoria);
	}

	@Test
	void nao_deve_considerar_iguais_auditorias_com_data_hora_alteracao_diferente() {
		auditoria = criarAuditoriaPreenchida();
		Auditoria outraAuditoria = criarAuditoriaPreenchida();
		outraAuditoria.setDataHoraAlteracao(of(2026, 11, 27, 12, 45));
		assertNotEquals(auditoria, outraAuditoria);
	}

	@Test
	void deve_gerar_mesmo_hashcode_para_auditorias_iguais() {
		auditoria = criarAuditoriaPreenchida();
		Auditoria outraAuditoria = criarAuditoriaPreenchida();
		assertEquals(auditoria.hashCode(), outraAuditoria.hashCode());
	}

	private Auditoria criarAuditoriaPreenchida() {
		Auditoria auditoriaPreenchida = new Auditoria();
		auditoriaPreenchida.setUsuarioCriacao("Manuela");
		auditoriaPreenchida.setUsuarioAlteracao("Carlos");
		auditoriaPreenchida.setIpCriacao("192.168.0.1");
		auditoriaPreenchida.setIpAlteracao("192.168.0.2");
		auditoriaPreenchida.setDataHoraCriacao(of(2026, 11, 27, 10, 30));
		auditoriaPreenchida.setDataHoraAlteracao(of(2026, 11, 27, 11, 45));
		return auditoriaPreenchida;
	}
}
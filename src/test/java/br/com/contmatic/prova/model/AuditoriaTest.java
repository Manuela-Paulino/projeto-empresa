package br.com.contmatic.prova.model;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDateTime;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import br.com.contmatic.prova.constantes.AuditoriaConstantes;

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
		assertEquals(AuditoriaConstantes.MENSAGEM_USUARIO_CRIACAO_OBRIGATORIO, erro.getMessage());
	}

	@Test
	void nao_deve_aceitar_usuario_criacao_vazio() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
				() -> auditoria.setUsuarioCriacao(""));
		assertEquals(AuditoriaConstantes.MENSAGEM_USUARIO_CRIACAO_OBRIGATORIO, erro.getMessage());
	}

	@Test
	void nao_deve_aceitar_usuario_criacao_em_branco() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
				() -> auditoria.setUsuarioCriacao("  "));
		assertEquals(AuditoriaConstantes.MENSAGEM_USUARIO_CRIACAO_OBRIGATORIO, erro.getMessage());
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
		assertEquals(AuditoriaConstantes.MENSAGEM_IP_CRIACAO_OBRIGATORIO, erro.getMessage());
	}

	@Test
	void nao_deve_aceitar_ip_criacao_vazio() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> auditoria.setIpCriacao(""));
		assertEquals(AuditoriaConstantes.MENSAGEM_IP_CRIACAO_OBRIGATORIO, erro.getMessage());
	}

	@Test
	void nao_deve_aceitar_ip_criacao_em_branco() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
				() -> auditoria.setIpCriacao("  "));
		assertEquals(AuditoriaConstantes.MENSAGEM_IP_CRIACAO_OBRIGATORIO, erro.getMessage());
	}

	@Test
	void deve_guardar_data_hora_criacao_informada() {
		LocalDateTime dataHora = LocalDateTime.of(2026, 11, 27, 10, 30);
		auditoria.setDataHoraCriacao(dataHora);
		assertEquals(dataHora, auditoria.getDataHoraCriacao());
	}

	@Test
	void nao_deve_aceitar_data_hora_criacao_nula() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
				() -> auditoria.setDataHoraCriacao(null));
		assertEquals(AuditoriaConstantes.MENSAGEM_DATA_HORA_CRIACAO_OBRIGATORIA, erro.getMessage());
	}

	@Test
	void deve_guardar_usuario_alteracao_informado() {
		auditoria.setUsuarioAlteracao("Carlos");
		assertThat(auditoria.getUsuarioAlteracao(), is("Carlos"));
	}

	@Test
	void deve_aceitar_usuario_alteracao_nulo() {
		auditoria.setUsuarioAlteracao(null);
		assertNull(auditoria.getUsuarioAlteracao());
	}

	@Test
	void deve_guardar_ip_alteracao_informado() {
		auditoria.setIpAlteracao("192.168.0.2");
		assertThat(auditoria.getIpAlteracao(), is("192.168.0.2"));
	}

	@Test
	void deve_aceitar_ip_alteracao_nulo() {
		auditoria.setIpAlteracao(null);
		assertNull(auditoria.getIpAlteracao());
	}

	@Test
	void deve_guardar_data_hora_alteracao_informada() {
		LocalDateTime dataHora = LocalDateTime.of(2026, 11, 27, 11, 45);
		auditoria.setDataHoraAlteracao(dataHora);
		assertEquals(dataHora, auditoria.getDataHoraAlteracao());
	}

	@Test
	void deve_aceitar_data_hora_alteracao_nula() {
		auditoria.setDataHoraAlteracao(null);
		assertNull(auditoria.getDataHoraAlteracao());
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
		LocalDateTime dataHoraCriacao = LocalDateTime.of(2026, 11, 27, 10, 30);
		LocalDateTime dataHoraAlteracao = LocalDateTime.of(2026, 11, 27, 11, 45);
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
		assertTrue(auditoria.equals(auditoria));
	}

	@Test
	void nao_deve_considerar_igual_a_objeto_nulo() {
		assertFalse(auditoria.equals(null));
	}

	@Test
	void nao_deve_considerar_igual_a_objeto_de_outra_classe() {
		assertFalse(auditoria.equals(new Object()));
	}

	@Test
	void deve_considerar_iguais_auditorias_com_todos_os_atributos_iguais() {
		auditoria = criarAuditoriaPreenchida();
		Auditoria outraAuditoria = criarAuditoriaPreenchida();
		assertTrue(auditoria.equals(outraAuditoria));
	}

	@Test
	void deve_considerar_iguais_auditorias_com_todos_os_atributos_nulos() {
		Auditoria outraAuditoria = new Auditoria();
		assertTrue(auditoria.equals(outraAuditoria));
	}

	@Test
	void nao_deve_considerar_iguais_auditorias_com_usuario_criacao_diferente() {
		auditoria = criarAuditoriaPreenchida();
		Auditoria outraAuditoria = criarAuditoriaPreenchida();
		outraAuditoria.setUsuarioCriacao("Pedro");
		assertFalse(auditoria.equals(outraAuditoria));
	}

	@Test
	void nao_deve_considerar_iguais_auditorias_com_usuario_alteracao_diferente() {
		auditoria = criarAuditoriaPreenchida();
		Auditoria outraAuditoria = criarAuditoriaPreenchida();
		outraAuditoria.setUsuarioAlteracao("Pedro");
		assertFalse(auditoria.equals(outraAuditoria));
	}

	@Test
	void nao_deve_considerar_iguais_auditorias_com_ip_criacao_diferente() {
		auditoria = criarAuditoriaPreenchida();
		Auditoria outraAuditoria = criarAuditoriaPreenchida();
		outraAuditoria.setIpCriacao("192.168.0.3");
		assertFalse(auditoria.equals(outraAuditoria));
	}

	@Test
	void nao_deve_considerar_iguais_auditorias_com_ip_alteracao_diferente() {
		auditoria = criarAuditoriaPreenchida();
		Auditoria outraAuditoria = criarAuditoriaPreenchida();
		outraAuditoria.setIpAlteracao("192.168.0.3");
		assertFalse(auditoria.equals(outraAuditoria));
	}

	@Test
	void nao_deve_considerar_iguais_auditorias_com_data_hora_criacao_diferente() {
		auditoria = criarAuditoriaPreenchida();
		Auditoria outraAuditoria = criarAuditoriaPreenchida();
		outraAuditoria.setDataHoraCriacao(LocalDateTime.of(2026, 11, 27, 12, 30));
		assertFalse(auditoria.equals(outraAuditoria));
	}

	@Test
	void nao_deve_considerar_iguais_auditorias_com_data_hora_alteracao_diferente() {
		auditoria = criarAuditoriaPreenchida();
		Auditoria outraAuditoria = criarAuditoriaPreenchida();
		outraAuditoria.setDataHoraAlteracao(LocalDateTime.of(2026, 11, 27, 12, 45));
		assertFalse(auditoria.equals(outraAuditoria));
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
		auditoriaPreenchida.setDataHoraCriacao(LocalDateTime.of(2026, 11, 27, 10, 30));
		auditoriaPreenchida.setDataHoraAlteracao(LocalDateTime.of(2026, 11, 27, 11, 45));
		return auditoriaPreenchida;
	}
}
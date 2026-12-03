package br.com.contmatic.prova.model;

import static br.com.contmatic.prova.constantes.AuditoriaConstantes.MENSAGEM_DATA_HORA_ALTERACAO_OBRIGATORIA;
import static br.com.contmatic.prova.constantes.AuditoriaConstantes.MENSAGEM_DATA_HORA_CRIACAO_OBRIGATORIA;
import static br.com.contmatic.prova.constantes.AuditoriaConstantes.MENSAGEM_IP_ALTERACAO_OBRIGATORIO;
import static br.com.contmatic.prova.constantes.AuditoriaConstantes.MENSAGEM_IP_CRIACAO_OBRIGATORIO;
import static br.com.contmatic.prova.constantes.AuditoriaConstantes.MENSAGEM_USUARIO_ALTERACAO_OBRIGATORIO;
import static br.com.contmatic.prova.constantes.AuditoriaConstantes.MENSAGEM_USUARIO_CRIACAO_OBRIGATORIO;
import static br.com.contmatic.prova.util.ValidacaoUtil.validateRequired;

import java.time.LocalDateTime;
import java.util.Objects;

public class Auditoria {

	private String usuarioCriacao;
	private String usuarioAlteracao;
	private String ipCriacao;
	private String ipAlteracao;
	private LocalDateTime dataHoraCriacao;
	private LocalDateTime dataHoraAlteracao;

	public String getUsuarioCriacao() {
		return usuarioCriacao;
	}

	public void setUsuarioCriacao(String usuarioCriacao) {
		validateRequired(usuarioCriacao, MENSAGEM_USUARIO_CRIACAO_OBRIGATORIO);
		this.usuarioCriacao = usuarioCriacao;
	}

	public String getUsuarioAlteracao() {
		return usuarioAlteracao;
	}

	public void setUsuarioAlteracao(String usuarioAlteracao) {
		validateRequired(usuarioAlteracao, MENSAGEM_USUARIO_ALTERACAO_OBRIGATORIO);
		this.usuarioAlteracao = usuarioAlteracao;
	}

	public String getIpCriacao() {
		return ipCriacao;
	}

	public void setIpCriacao(String ipCriacao) {
		validateRequired(ipCriacao, MENSAGEM_IP_CRIACAO_OBRIGATORIO);
		this.ipCriacao = ipCriacao;
	}

	public String getIpAlteracao() {
		return ipAlteracao;
	}

	public void setIpAlteracao(String ipAlteracao) {
		validateRequired(ipAlteracao, MENSAGEM_IP_ALTERACAO_OBRIGATORIO);
		this.ipAlteracao = ipAlteracao;
	}

	public LocalDateTime getDataHoraCriacao() {
		return dataHoraCriacao;
	}

	public void setDataHoraCriacao(LocalDateTime dataHoraCriacao) {
		validateRequired(dataHoraCriacao, MENSAGEM_DATA_HORA_CRIACAO_OBRIGATORIA);
		this.dataHoraCriacao = dataHoraCriacao;
	}

	public LocalDateTime getDataHoraAlteracao() {
		return dataHoraAlteracao;
	}

	public void setDataHoraAlteracao(LocalDateTime dataHoraAlteracao) {
		validateRequired(dataHoraAlteracao, MENSAGEM_DATA_HORA_ALTERACAO_OBRIGATORIA);
		this.dataHoraAlteracao = dataHoraAlteracao;
	}

	@Override
	public int hashCode() {
		return Objects.hash(dataHoraAlteracao, dataHoraCriacao, ipAlteracao, ipCriacao, usuarioAlteracao,
				usuarioCriacao);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (obj == null || getClass() != obj.getClass()) {
			return false;
		}
		Auditoria other = (Auditoria) obj;
		return Objects.equals(dataHoraAlteracao, other.dataHoraAlteracao)
				&& Objects.equals(dataHoraCriacao, other.dataHoraCriacao)
				&& Objects.equals(ipAlteracao, other.ipAlteracao) && Objects.equals(ipCriacao, other.ipCriacao)
				&& Objects.equals(usuarioAlteracao, other.usuarioAlteracao)
				&& Objects.equals(usuarioCriacao, other.usuarioCriacao);
	}

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("Auditoria [usuarioCriacao=");
		builder.append(usuarioCriacao);
		builder.append(", usuarioAlteracao=");
		builder.append(usuarioAlteracao);
		builder.append(", ipCriacao=");
		builder.append(ipCriacao);
		builder.append(", ipAlteracao=");
		builder.append(ipAlteracao);
		builder.append(", dataHoraCriacao=");
		builder.append(dataHoraCriacao);
		builder.append(", dataHoraAlteracao=");
		builder.append(dataHoraAlteracao);
		builder.append("]");
		return builder.toString();
	}
}

package br.com.contmatic.prova.util;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public final class ValidacaoUtil {

	private ValidacaoUtil() {
	}

	private static boolean isNotBlank(String valor) {
		return valor != null && !valor.isBlank();
	}

	public static void validateRequired(String valor, String mensagem) {
		if (!isNotBlank(valor)) {
			throw new IllegalArgumentException(mensagem);
		}
	}

	private static boolean isNonNegative(Integer valor) {
		return valor == null || valor >= 0;
	}

	public static void validateNonNegative(Integer valor, String mensagem) {
		if (!isNonNegative(valor)) {
			throw new IllegalArgumentException(mensagem);
		}
	}

	private static boolean isNonNegative(BigDecimal valor) {
		return valor == null || valor.compareTo(BigDecimal.ZERO) >= 0;
	}

	public static void validateNonNegative(BigDecimal valor, String mensagem) {
		if (!isNonNegative(valor)) {
			throw new IllegalArgumentException(mensagem);
		}
	}

	private static boolean isNotBlank(LocalDateTime valor) {
		return valor != null;
	}

	public static void validateRequired(LocalDateTime valor, String mensagem) {
		if (!isNotBlank(valor)) {
			throw new IllegalArgumentException(mensagem);
		}
	}
}
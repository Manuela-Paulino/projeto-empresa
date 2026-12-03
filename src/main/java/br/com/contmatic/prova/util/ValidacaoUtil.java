package br.com.contmatic.prova.util;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Collection;

public final class ValidacaoUtil {

	private ValidacaoUtil() {
	}

	private static boolean isNotNull(Object valor) {
		return valor != null;
	}

	public static void validateNotNull(Object valor, String mensagem) {
		if (!isNotNull(valor)) {
			throw new IllegalArgumentException(mensagem);
		}
	}

	private static boolean isBlank(String valor) {
		return valor == null || valor.isBlank();
	}

	public static void validateNotBlank(String valor, String mensagem) {
		if (isBlank(valor)) {
			throw new IllegalArgumentException(mensagem);
		}
	}

	private static boolean isEmpty(Collection<?> valor) {
		return valor != null && valor.isEmpty();
	}

	public static void validateNotEmpty(Collection<?> valor, String mensagem) {
		if (isEmpty(valor)) {
			throw new IllegalArgumentException(mensagem);
		}
	}

	private static boolean isWithinMaximum(Collection<?> valor, int limite) {
		return valor != null && valor.size() <= limite;
	}

	public static void validateMaximum(Collection<?> valor, int limite, String mensagem) {
		if (!isWithinMaximum(valor, limite)) {
			throw new IllegalArgumentException(mensagem);
		}
	}

	public static void validateRequired(String valor, String mensagem) {
		validateNotNull(valor, mensagem);
		validateNotBlank(valor, mensagem);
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

	private static boolean isPositive(BigDecimal valor) {
		return valor != null && valor.compareTo(BigDecimal.ZERO) > 0;
	}

	public static void validatePositive(BigDecimal valor, String mensagem) {
		if (!isPositive(valor)) {
			throw new IllegalArgumentException(mensagem);
		}
	}

	private static boolean isWithinMaximum(BigDecimal valor, BigDecimal limite) {
		return valor != null && valor.compareTo(limite) <= 0;
	}

	public static void validateMaximum(BigDecimal valor, BigDecimal limite, String mensagem) {
		if (!isWithinMaximum(valor, limite)) {
			throw new IllegalArgumentException(mensagem);
		}
	}

	public static void validateRequired(LocalDateTime valor, String mensagem) {
		validateNotNull(valor, mensagem);
	}

	private static boolean isToday(LocalDate valor) {
		return LocalDate.now(ZoneId.systemDefault()).equals(valor);
	}

	public static void validateToday(LocalDate valor, String mensagem) {
		if (!isToday(valor)) {
			throw new IllegalArgumentException(mensagem);
		}
	}
}
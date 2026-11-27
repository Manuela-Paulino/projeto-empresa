package br.com.contmatic.prova.util;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public final class ValidacaoUtil {

	private ValidacaoUtil() {

	}

	private static boolean estaPreenchido(String valor) {
		return valor != null && !valor.isBlank();
	}

	public static void validarObrigatorio(String valor, String mensagem) {
		if (!estaPreenchido(valor)) {
			throw new IllegalArgumentException(mensagem); // lança uma exceção, indica que o argumento recebido é
															// inválido e informa o motivo
		}
	}

	private static boolean ehNaoNegativo(Integer valor) { // Integer permite representar uma informação não preenchida
		return valor == null || valor >= 0;
	}

	public static void validarNaoNegativo(Integer valor, String mensagem) { // Integer permite representar uma
																			// informação não preenchida
		if (!ehNaoNegativo(valor)) {
			throw new IllegalArgumentException(mensagem);
		}
	}

	private static boolean ehNaoNegativo(BigDecimal valor) {
		return valor == null || valor.compareTo(BigDecimal.ZERO) >= 0; // compareTo compara o valor de um BigDecimal com
																		// outro
	}

	public static void validarNaoNegativo(BigDecimal valor, String mensagem) { // sobrecarga de métodos
																				// (validarNaoNegativo())
		if (!ehNaoNegativo(valor)) {
			throw new IllegalArgumentException(mensagem);
		}
	}

	private static boolean estaPreenchido(LocalDateTime valor) {
		return valor != null;
	}

	public static void validarObrigatorio(LocalDateTime valor, String mensagem) {
		if (!estaPreenchido(valor)) {
			throw new IllegalArgumentException(mensagem);
		}
	}
}
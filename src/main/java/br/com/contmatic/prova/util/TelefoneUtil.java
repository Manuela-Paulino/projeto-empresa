package br.com.contmatic.prova.util;

import br.com.contmatic.prova.constantes.TelefoneConstantes;

public final class TelefoneUtil {

	private TelefoneUtil() {
	}

	public static void validarDdd(String ddd) {
		if (!ehDddValido(ddd)) {
			throw new IllegalArgumentException(TelefoneConstantes.MENSAGEM_DDD_INVALIDO);
		}
	}

	private static boolean ehDddValido(String ddd) {
		return ddd != null && ddd.matches(TelefoneConstantes.PADRAO_DDD);
	}

	public static void validarNumero(String numero) {
		if (!ehNumeroValido(numero)) {
			throw new IllegalArgumentException(TelefoneConstantes.MENSAGEM_NUMERO_INVALIDO);
		}
	}

	private static boolean ehNumeroValido(String numero) {
		return numero != null && (numero.matches(TelefoneConstantes.PADRAO_TELEFONE_FIXO)
				|| numero.matches(TelefoneConstantes.PADRAO_TELEFONE_MOVEL));
	}

}
package br.com.contmatic.prova.util;

import static br.com.contmatic.prova.constantes.TelefoneConstantes.MENSAGEM_DDD_INVALIDO;
import static br.com.contmatic.prova.constantes.TelefoneConstantes.MENSAGEM_NUMERO_INVALIDO;
import static br.com.contmatic.prova.constantes.TelefoneConstantes.PADRAO_DDD;
import static br.com.contmatic.prova.constantes.TelefoneConstantes.PADRAO_TELEFONE_FIXO;
import static br.com.contmatic.prova.constantes.TelefoneConstantes.PADRAO_TELEFONE_MOVEL;

public final class TelefoneUtil {

	private TelefoneUtil() {
	}

	public static void validateAreaCode(String ddd) {
		if (!isValidAreaCode(ddd)) {
			throw new IllegalArgumentException(MENSAGEM_DDD_INVALIDO);
		}
	}

	private static boolean isValidAreaCode(String ddd) {
		return ddd != null && ddd.matches(PADRAO_DDD);
	}

	public static void validatePhoneNumber(String numero) {
		if (!isValidPhoneNumber(numero)) {
			throw new IllegalArgumentException(MENSAGEM_NUMERO_INVALIDO);
		}
	}

	private static boolean isValidPhoneNumber(String numero) {
		return numero != null && (numero.matches(PADRAO_TELEFONE_FIXO) || numero.matches(PADRAO_TELEFONE_MOVEL));
	}

}
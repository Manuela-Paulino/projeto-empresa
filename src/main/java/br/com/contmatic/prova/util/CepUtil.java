package br.com.contmatic.prova.util;

import static br.com.contmatic.prova.constantes.EnderecoConstantes.MENSAGEM_CEP_INVALIDO;
import static br.com.contmatic.prova.constantes.EnderecoConstantes.PADRAO_CEP;

public final class CepUtil {

	private CepUtil() {
	}

	public static void validateZipCode(String cep) {
		if (!isValidZipCode(cep)) {
			throw new IllegalArgumentException(MENSAGEM_CEP_INVALIDO);
		}
	}

	private static boolean isValidZipCode(String cep) {
		return cep != null && cep.matches(PADRAO_CEP);
	}
}

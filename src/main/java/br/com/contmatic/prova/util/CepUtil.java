package br.com.contmatic.prova.util;

import br.com.contmatic.prova.constantes.EnderecoConstantes;

public final class CepUtil {

	private CepUtil() {
	}

	public static void validateZipCode(String cep) {
		if (!isValidZipCode(cep)) {
			throw new IllegalArgumentException(EnderecoConstantes.MENSAGEM_CEP_INVALIDO);
		}
	}

	private static boolean isValidZipCode(String cep) {
		return cep != null && cep.matches(EnderecoConstantes.PADRAO_CEP);
	}
}

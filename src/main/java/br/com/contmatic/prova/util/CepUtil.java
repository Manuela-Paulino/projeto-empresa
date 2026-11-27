package br.com.contmatic.prova.util;

import br.com.contmatic.prova.constantes.EnderecoConstantes;

public final class CepUtil {

	private CepUtil() {
	}

	public static void validarCep(String cep) {
		if (!ehCepValido(cep)) {
			throw new IllegalArgumentException(EnderecoConstantes.MENSAGEM_CEP_INVALIDO);
		}
	}

	private static boolean ehCepValido(String cep) {
		return cep != null && cep.matches(EnderecoConstantes.PADRAO_CEP);
	}
}

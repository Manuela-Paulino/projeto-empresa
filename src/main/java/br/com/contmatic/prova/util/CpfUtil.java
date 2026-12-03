package br.com.contmatic.prova.util;

import static java.lang.Character.getNumericValue;

import java.util.List;

public final class CpfUtil {

	private static final String MENSAGEM_CPF_INVALIDO = "O CPF informado é inválido";

	private static final int TAMANHO_BASE_CPF = 9;

	private static final int QUANTIDADE_DV_CPF = 2;

	private static final int TAMANHO_CPF_SEM_FORMATACAO = TAMANHO_BASE_CPF + QUANTIDADE_DV_CPF;

	private static final int POSICAO_PRIMEIRO_DV_CPF = TAMANHO_BASE_CPF;

	private static final int POSICAO_SEGUNDO_DV_CPF = TAMANHO_CPF_SEM_FORMATACAO - 1;

	private static final int DIGITOS_POR_GRUPO_CPF = 3;

	private static final String PADRAO_GRUPO_CPF = "[0-9]{";

	private static final String PADRAO_CPF = PADRAO_GRUPO_CPF + TAMANHO_CPF_SEM_FORMATACAO + "}";

	private static final String SEPARADOR_PONTO_CPF = ".";

	private static final String SEPARADOR_HIFEN_CPF = "-";

	private static final String PADRAO_CPF_FORMATADO = PADRAO_GRUPO_CPF + DIGITOS_POR_GRUPO_CPF + "}" + "\\"
			+ SEPARADOR_PONTO_CPF + PADRAO_GRUPO_CPF + DIGITOS_POR_GRUPO_CPF + "}" + "\\" + SEPARADOR_PONTO_CPF
			+ PADRAO_GRUPO_CPF + DIGITOS_POR_GRUPO_CPF + "}" + SEPARADOR_HIFEN_CPF + PADRAO_GRUPO_CPF
			+ QUANTIDADE_DV_CPF + "}";

	private static final List<Integer> PESOS_PRIMEIRO_DV = List.of(10, 9, 8, 7, 6, 5, 4, 3, 2);

	private static final List<Integer> PESOS_SEGUNDO_DV = List.of(11, 10, 9, 8, 7, 6, 5, 4, 3, 2);

	private static final int POSICAO_PRIMEIRO_CARACTERE = 0;

	private static final int POSICAO_SEGUNDO_CARACTERE = POSICAO_PRIMEIRO_CARACTERE + 1;

	private static final int VALOR_INICIAL_SOMA = 0;

	private static final int DIGITO_VERIFICADOR_ZERO = 0;

	private static final int DIVISOR_CALCULO_DV = 11;

	private static final int LIMITE_RESTO_DV = 2;

	private static final String STRING_VAZIA = "";

	private CpfUtil() {
	}

	public static void validateCpf(String cpf) {
		if (!isValidCpf(cpf)) {
			throw new IllegalArgumentException(MENSAGEM_CPF_INVALIDO);
		}
	}

	private static boolean isValidCpf(String cpf) {
		if (cpf == null || cpf.isBlank()) {
			return false;
		}
		String cpfNormalizado = cpf.trim();
		if (!hasValidFormat(cpfNormalizado)) {
			return false;
		}
		String cpfSemFormatacao = removeFormatting(cpfNormalizado);
		return !areAllCharactersEqual(cpfSemFormatacao) && areCheckDigitsValid(cpfSemFormatacao);
	}

	private static boolean hasValidFormat(String cpf) {
		return cpf.matches(PADRAO_CPF) || cpf.matches(PADRAO_CPF_FORMATADO);
	}

	private static String removeFormatting(String cpf) {
		return cpf.replace(SEPARADOR_PONTO_CPF, STRING_VAZIA).replace(SEPARADOR_HIFEN_CPF, STRING_VAZIA);
	}

	private static boolean areAllCharactersEqual(String cpf) {
		char primeiroCaractere = cpf.charAt(POSICAO_PRIMEIRO_CARACTERE);
		for (int indice = POSICAO_SEGUNDO_CARACTERE; indice < cpf.length(); indice++) {
			if (cpf.charAt(indice) != primeiroCaractere) {
				return false;
			}
		}
		return true;
	}

	private static boolean areCheckDigitsValid(String cpf) {
		String base = cpf.substring(POSICAO_PRIMEIRO_CARACTERE, TAMANHO_BASE_CPF);
		int primeiroDigitoCalculado = calculateCheckDigit(base, PESOS_PRIMEIRO_DV);
		int primeiroDigitoInformado = getNumericValue(cpf.charAt(POSICAO_PRIMEIRO_DV_CPF));
		if (primeiroDigitoCalculado != primeiroDigitoInformado) {
			return false;
		}
		String baseComPrimeiroDigito = cpf.substring(POSICAO_PRIMEIRO_CARACTERE, POSICAO_SEGUNDO_DV_CPF);
		int segundoDigitoCalculado = calculateCheckDigit(baseComPrimeiroDigito, PESOS_SEGUNDO_DV);
		int segundoDigitoInformado = getNumericValue(cpf.charAt(POSICAO_SEGUNDO_DV_CPF));
		return segundoDigitoCalculado == segundoDigitoInformado;
	}

	private static int calculateCheckDigit(String base, List<Integer> pesos) {
		int soma = VALOR_INICIAL_SOMA;
		for (int indice = POSICAO_PRIMEIRO_CARACTERE; indice < pesos.size(); indice++) {
			int valorCaractere = getNumericValue(base.charAt(indice));
			soma += valorCaractere * pesos.get(indice);
		}
		int resto = soma % DIVISOR_CALCULO_DV;
		return resto < LIMITE_RESTO_DV ? DIGITO_VERIFICADOR_ZERO : DIVISOR_CALCULO_DV - resto;
	}
}
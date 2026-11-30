package br.com.contmatic.prova.util;

import java.util.List;

import br.com.contmatic.prova.constantes.CpfConstantes;

public final class CpfUtil {

	private CpfUtil() {
	}

	public static void validateCpf(String cpf) {
		if (!isValidCpf(cpf)) {
			throw new IllegalArgumentException(CpfConstantes.MENSAGEM_CPF_INVALIDO);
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
		return cpf.matches(CpfConstantes.PADRAO_CPF) || cpf.matches(CpfConstantes.PADRAO_CPF_FORMATADO);
	}

	private static String removeFormatting(String cpf) {
		return cpf.replace(CpfConstantes.SEPARADOR_PONTO_CPF, "").replace(CpfConstantes.SEPARADOR_HIFEN_CPF, "");
	}

	private static boolean areAllCharactersEqual(String cpf) {
		char primeiroCaractere = cpf.charAt(CpfConstantes.POSICAO_PRIMEIRO_CARACTERE);
		for (int indice = CpfConstantes.POSICAO_SEGUNDO_CARACTERE; indice < cpf.length(); indice++) {
			if (cpf.charAt(indice) != primeiroCaractere) {
				return false;
			}
		}
		return true;
	}

	private static boolean areCheckDigitsValid(String cpf) {
		String base = cpf.substring(CpfConstantes.POSICAO_PRIMEIRO_CARACTERE, CpfConstantes.TAMANHO_BASE_CPF);
		int primeiroDigitoCalculado = calculateCheckDigit(base, CpfConstantes.PESOS_PRIMEIRO_DV);
		int primeiroDigitoInformado = Character.getNumericValue(cpf.charAt(CpfConstantes.POSICAO_PRIMEIRO_DV_CPF));
		if (primeiroDigitoCalculado != primeiroDigitoInformado) {
			return false;
		}
		String baseComPrimeiroDigito = cpf.substring(CpfConstantes.POSICAO_PRIMEIRO_CARACTERE,
				CpfConstantes.POSICAO_SEGUNDO_DV_CPF);
		int segundoDigitoCalculado = calculateCheckDigit(baseComPrimeiroDigito, CpfConstantes.PESOS_SEGUNDO_DV);
		int segundoDigitoInformado = Character.getNumericValue(cpf.charAt(CpfConstantes.POSICAO_SEGUNDO_DV_CPF));
		return segundoDigitoCalculado == segundoDigitoInformado;
	}

	private static int calculateCheckDigit(String base, List<Integer> pesos) {
		int soma = CpfConstantes.VALOR_INICIAL_SOMA;
		for (int indice = CpfConstantes.POSICAO_PRIMEIRO_CARACTERE; indice < pesos.size(); indice++) {
			int valorCaractere = Character.getNumericValue(base.charAt(indice));
			soma += valorCaractere * pesos.get(indice);
		}
		int resto = soma % CpfConstantes.DIVISOR_CALCULO_DV;
		return resto < CpfConstantes.LIMITE_RESTO_DV ? CpfConstantes.DIGITO_VERIFICADOR_ZERO
				: CpfConstantes.DIVISOR_CALCULO_DV - resto;
	}
}
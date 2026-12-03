package br.com.contmatic.prova.util;

import static br.com.contmatic.prova.constantes.EmpresaConstantes.CARACTERE_ZERO;
import static br.com.contmatic.prova.constantes.EmpresaConstantes.DIGITO_VERIFICADOR_ZERO;
import static br.com.contmatic.prova.constantes.EmpresaConstantes.DIVISOR_CALCULO_DV;
import static br.com.contmatic.prova.constantes.EmpresaConstantes.LIMITE_RESTO_DV;
import static br.com.contmatic.prova.constantes.EmpresaConstantes.MENSAGEM_CNPJ_INVALIDO;
import static br.com.contmatic.prova.constantes.EmpresaConstantes.PADRAO_CNPJ;
import static br.com.contmatic.prova.constantes.EmpresaConstantes.PADRAO_CNPJ_FORMATADO;
import static br.com.contmatic.prova.constantes.EmpresaConstantes.PESOS_PRIMEIRO_DV;
import static br.com.contmatic.prova.constantes.EmpresaConstantes.PESOS_SEGUNDO_DV;
import static br.com.contmatic.prova.constantes.EmpresaConstantes.POSICAO_PRIMEIRO_CARACTERE;
import static br.com.contmatic.prova.constantes.EmpresaConstantes.POSICAO_PRIMEIRO_DV_CNPJ;
import static br.com.contmatic.prova.constantes.EmpresaConstantes.POSICAO_SEGUNDO_CARACTERE;
import static br.com.contmatic.prova.constantes.EmpresaConstantes.POSICAO_SEGUNDO_DV_CNPJ;
import static br.com.contmatic.prova.constantes.EmpresaConstantes.SEPARADOR_BARRA_CNPJ;
import static br.com.contmatic.prova.constantes.EmpresaConstantes.SEPARADOR_HIFEN_CNPJ;
import static br.com.contmatic.prova.constantes.EmpresaConstantes.SEPARADOR_PONTO_CNPJ;
import static br.com.contmatic.prova.constantes.EmpresaConstantes.TAMANHO_BASE_CNPJ;
import static br.com.contmatic.prova.constantes.EmpresaConstantes.VALOR_INICIAL_CALCULO_DIGITO;

import java.util.List;
import java.util.Locale;

public final class CnpjUtil {

	private static final String STRING_VAZIA = "";

	private CnpjUtil() {
	}

	public static void validateCnpj(String cnpj) {
		if (!isValidCnpj(cnpj)) {
			throw new IllegalArgumentException(MENSAGEM_CNPJ_INVALIDO);
		}
	}

	private static boolean isValidCnpj(String cnpj) {
		if (cnpj == null || cnpj.isBlank()) {
			return false;
		}
		String cnpjNormalizado = cnpj.trim().toUpperCase(Locale.ROOT);
		if (!hasValidFormat(cnpjNormalizado)) {
			return false;
		}
		String cnpjLimpo = removeFormatting(cnpjNormalizado);
		return !areAllCharactersEqual(cnpjLimpo) && areCheckDigitsValid(cnpjLimpo);
	}

	public static String normalizeCnpj(String cnpj) {
		return removeFormatting(cnpj.trim().toUpperCase(Locale.ROOT));
	}

	private static boolean hasValidFormat(String cnpj) {
		return cnpj.matches(PADRAO_CNPJ) || cnpj.matches(PADRAO_CNPJ_FORMATADO);
	}

	private static String removeFormatting(String cnpj) {
		return cnpj.replace(SEPARADOR_PONTO_CNPJ, STRING_VAZIA).replace(SEPARADOR_BARRA_CNPJ, STRING_VAZIA)
				.replace(SEPARADOR_HIFEN_CNPJ, STRING_VAZIA);
	}

	private static boolean areAllCharactersEqual(String cnpj) {
		char primeiro = cnpj.charAt(POSICAO_PRIMEIRO_CARACTERE);
		for (int indice = POSICAO_SEGUNDO_CARACTERE; indice < cnpj.length(); indice++) {
			if (cnpj.charAt(indice) != primeiro) {
				return false;
			}
		}
		return true;
	}

	private static boolean areCheckDigitsValid(String cnpj) {
		String base = cnpj.substring(POSICAO_PRIMEIRO_CARACTERE, TAMANHO_BASE_CNPJ);
		int primeiroDigito = calculateCheckDigit(base, PESOS_PRIMEIRO_DV);
		String baseComPrimeiroDigito = new StringBuilder(base).append(primeiroDigito).toString();
		int segundoDigito = calculateCheckDigit(baseComPrimeiroDigito, PESOS_SEGUNDO_DV);
		int primeiroInformado = cnpj.charAt(POSICAO_PRIMEIRO_DV_CNPJ) - CARACTERE_ZERO;
		int segundoInformado = cnpj.charAt(POSICAO_SEGUNDO_DV_CNPJ) - CARACTERE_ZERO;
		return primeiroDigito == primeiroInformado && segundoDigito == segundoInformado;
	}

	private static int calculateCheckDigit(String base, List<Integer> pesos) {
		int soma = VALOR_INICIAL_CALCULO_DIGITO;
		for (int indice = POSICAO_PRIMEIRO_CARACTERE; indice < base.length(); indice++) {
			int valorCaractere = base.charAt(indice) - CARACTERE_ZERO;
			soma += valorCaractere * pesos.get(indice);
		}
		int resto = soma % DIVISOR_CALCULO_DV;
		return resto < LIMITE_RESTO_DV ? DIGITO_VERIFICADOR_ZERO : DIVISOR_CALCULO_DV - resto;
	}
}

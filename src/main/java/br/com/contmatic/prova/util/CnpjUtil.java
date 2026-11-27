package br.com.contmatic.prova.util;

import java.util.List;
import java.util.Locale;

import br.com.contmatic.prova.constantes.EmpresaConstantes;

public final class CnpjUtil {

	private CnpjUtil() { // construtor vazio pra impedir criação de objetos desta classe
	}

	public static void validarCnpj(String cnpj) {
		if (!ehCnpjValido(cnpj)) {
			throw new IllegalArgumentException(EmpresaConstantes.MENSAGEM_CNPJ_INVALIDO);
		}
	}

	private static boolean ehCnpjValido(String cnpj) {
		if (cnpj == null || cnpj.isBlank()) {
			return false;
		}
		String cnpjNormalizado = cnpj.trim().toUpperCase(Locale.ROOT); //// cnpj com letras maiúsculas
		if (!possuiFormatoValido(cnpjNormalizado)) {
			return false;
		}
		String cnpjLimpo = removerFormatacao(cnpjNormalizado);
		return !todosCaracteresIguais(cnpjLimpo) && digitosVerificadoresValidos(cnpjLimpo);
	}

	public static String normalizarCnpj(String cnpj) {
		return removerFormatacao(cnpj.trim().toUpperCase(Locale.ROOT));
	}

	private static boolean possuiFormatoValido(String cnpj) {
		return cnpj.matches(EmpresaConstantes.PADRAO_CNPJ) || cnpj.matches(EmpresaConstantes.PADRAO_CNPJ_FORMATADO);
	}

	private static String removerFormatacao(String cnpj) {
		return cnpj.replace(EmpresaConstantes.SEPARADOR_PONTO_CNPJ, "")
				.replace(EmpresaConstantes.SEPARADOR_BARRA_CNPJ, "")
				.replace(EmpresaConstantes.SEPARADOR_HIFEN_CNPJ, "");
	}

	private static boolean todosCaracteresIguais(String cnpj) {
		char primeiro = cnpj.charAt(EmpresaConstantes.POSICAO_PRIMEIRO_CARACTERE); // char representa um único
		for (int indice = EmpresaConstantes.POSICAO_SEGUNDO_CARACTERE; indice < cnpj.length(); indice++) {
			if (cnpj.charAt(indice) != primeiro) {
				return false;
			}
		} // caractere; charAt(0) obtém o primeiro caractere do texto
		return true;
	}

	private static boolean digitosVerificadoresValidos(String cnpj) {
		String base = cnpj.substring(EmpresaConstantes.POSICAO_PRIMEIRO_CARACTERE, EmpresaConstantes.TAMANHO_BASE_CNPJ);
		int primeiroDigito = calcularDigitoVerificador(base, EmpresaConstantes.PESOS_PRIMEIRO_DV);
		String baseComPrimeiroDigito = new StringBuilder(base).append(primeiroDigito).toString();
		int segundoDigito = calcularDigitoVerificador(baseComPrimeiroDigito, EmpresaConstantes.PESOS_SEGUNDO_DV);
		int primeiroInformado = cnpj.charAt(EmpresaConstantes.POSICAO_PRIMEIRO_DV_CNPJ)
				- EmpresaConstantes.CARACTERE_ZERO;
		int segundoInformado = cnpj.charAt(EmpresaConstantes.POSICAO_SEGUNDO_DV_CNPJ)
				- EmpresaConstantes.CARACTERE_ZERO;
		return primeiroDigito == primeiroInformado && segundoDigito == segundoInformado;
	}

	private static int calcularDigitoVerificador(String base, List<Integer> pesos) {
		int soma = EmpresaConstantes.VALOR_INICIAL_CALCULO_DIGITO;
		for (int indice = EmpresaConstantes.POSICAO_PRIMEIRO_CARACTERE; indice < base.length(); indice++) {
			int valorCaractere = base.charAt(indice) - EmpresaConstantes.CARACTERE_ZERO; // tirar duvida do 0 caractere
																							// zero = '0'
			soma += valorCaractere * pesos.get(indice);
		}
		int resto = soma % EmpresaConstantes.DIVISOR_CALCULO_DV;
		return resto < EmpresaConstantes.LIMITE_RESTO_DV ? EmpresaConstantes.DIGITO_VERIFICADOR_ZERO
				: EmpresaConstantes.DIVISOR_CALCULO_DV - resto; // ? : operador ternário, maneira resumida de escrever
																// if/else ex: if(resto<2){return 0;} // else{return
																// 11-resto;}
	}
}

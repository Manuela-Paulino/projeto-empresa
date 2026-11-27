package br.com.contmatic.prova.constantes;

import java.util.List;

public final class CpfConstantes {

	private CpfConstantes() {
	}

	public static final String MENSAGEM_CPF_OBRIGATORIO = "O campo 'CPF' é de preenchimento obrigatório";

	public static final String MENSAGEM_CPF_INVALIDO = "O CPF informado é inválido";

	public static final int TAMANHO_BASE_CPF = 9;

	public static final int QUANTIDADE_DV_CPF = 2;

	public static final int TAMANHO_CPF_SEM_FORMATACAO = TAMANHO_BASE_CPF + QUANTIDADE_DV_CPF;

	public static final int POSICAO_PRIMEIRO_DV_CPF = TAMANHO_BASE_CPF;

	public static final int POSICAO_SEGUNDO_DV_CPF = TAMANHO_CPF_SEM_FORMATACAO - 1;

	public static final int DIGITOS_POR_GRUPO_CPF = 3;

	public static final String PADRAO_CPF = "[0-9]{" + TAMANHO_CPF_SEM_FORMATACAO + "}";

	public static final String SEPARADOR_PONTO_CPF = ".";

	public static final String SEPARADOR_HIFEN_CPF = "-";

	public static final String PADRAO_CPF_FORMATADO = "[0-9]{" + DIGITOS_POR_GRUPO_CPF + "}" + "\\"
			+ SEPARADOR_PONTO_CPF + "[0-9]{" + DIGITOS_POR_GRUPO_CPF + "}" + "\\" + SEPARADOR_PONTO_CPF + "[0-9]{"
			+ DIGITOS_POR_GRUPO_CPF + "}" + SEPARADOR_HIFEN_CPF + "[0-9]{" + QUANTIDADE_DV_CPF + "}";

	public static final List<Integer> PESOS_PRIMEIRO_DV = List.of(10, 9, 8, 7, 6, 5, 4, 3, 2);

	public static final List<Integer> PESOS_SEGUNDO_DV = List.of(11, 10, 9, 8, 7, 6, 5, 4, 3, 2);

	public static final int POSICAO_PRIMEIRO_CARACTERE = 0;

	public static final int POSICAO_SEGUNDO_CARACTERE = POSICAO_PRIMEIRO_CARACTERE + 1;

	public static final int VALOR_INICIAL_SOMA = 0;

	public static final int DIGITO_VERIFICADOR_ZERO = 0;

	public static final int DIVISOR_CALCULO_DV = 11;

	public static final int LIMITE_RESTO_DV = 2;
}
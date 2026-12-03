package br.com.contmatic.prova.constantes;

import java.math.BigDecimal;
import java.util.List;

public final class EmpresaConstantes {

	private EmpresaConstantes() {
	}

	public static final String MENSAGEM_RAZAO_SOCIAL_OBRIGATORIA = "O campo 'Razão social' é de preenchimento obrigatório";

	public static final String MENSAGEM_CNPJ_OBRIGATORIO = "O campo 'CNPJ' é de preenchimento obrigatório";

	public static final String MENSAGEM_CNPJ_INVALIDO = "O CNPJ informado é inválido";

	public static final int TAMANHO_BASE_CNPJ = 12;

	public static final int QUANTIDADE_DV_CNPJ = 2;

	public static final int TAMANHO_CNPJ_SEM_FORMATACAO = TAMANHO_BASE_CNPJ + QUANTIDADE_DV_CNPJ;

	public static final String PADRAO_GRUPO_CNPJ = "[A-Z0-9]{";

	public static final String PADRAO_CNPJ = PADRAO_GRUPO_CNPJ + TAMANHO_BASE_CNPJ + "}[0-9]{" + QUANTIDADE_DV_CNPJ
			+ "}";

	public static final int TAMANHO_PRIMEIRO_GRUPO_CNPJ = 2;

	public static final int TAMANHO_SEGUNDO_GRUPO_CNPJ = 3;

	public static final int TAMANHO_TERCEIRO_GRUPO_CNPJ = 3;

	public static final int TAMANHO_QUARTO_GRUPO_CNPJ = 4;

	public static final String SEPARADOR_PONTO_CNPJ = ".";

	public static final String SEPARADOR_BARRA_CNPJ = "/";

	public static final String SEPARADOR_HIFEN_CNPJ = "-";

	public static final String PADRAO_CNPJ_FORMATADO = PADRAO_GRUPO_CNPJ + TAMANHO_PRIMEIRO_GRUPO_CNPJ + "}" + "\\"
			+ SEPARADOR_PONTO_CNPJ + PADRAO_GRUPO_CNPJ + TAMANHO_SEGUNDO_GRUPO_CNPJ + "}" + "\\" + SEPARADOR_PONTO_CNPJ
			+ PADRAO_GRUPO_CNPJ + TAMANHO_TERCEIRO_GRUPO_CNPJ + "}" + SEPARADOR_BARRA_CNPJ + PADRAO_GRUPO_CNPJ
			+ TAMANHO_QUARTO_GRUPO_CNPJ + "}" + SEPARADOR_HIFEN_CNPJ + "[0-9]{" + QUANTIDADE_DV_CNPJ + "}";

	public static final int POSICAO_PRIMEIRO_DV_CNPJ = TAMANHO_BASE_CNPJ;

	public static final int POSICAO_SEGUNDO_DV_CNPJ = TAMANHO_CNPJ_SEM_FORMATACAO - 1;

	public static final List<Integer> PESOS_PRIMEIRO_DV = List.of(5, 4, 3, 2, 9, 8, 7, 6, 5, 4, 3, 2);

	public static final List<Integer> PESOS_SEGUNDO_DV = List.of(6, 5, 4, 3, 2, 9, 8, 7, 6, 5, 4, 3, 2);

	public static final int DIGITO_VERIFICADOR_ZERO = 0;

	public static final int VALOR_INICIAL_CALCULO_DIGITO = 0;

	public static final int POSICAO_PRIMEIRO_CARACTERE = 0;

	public static final int POSICAO_SEGUNDO_CARACTERE = 1;

	public static final int DIVISOR_CALCULO_DV = 11;

	public static final int LIMITE_RESTO_DV = 2;

	public static final char CARACTERE_ZERO = '0';

	public static final String MENSAGEM_QUANTIDADE_FUNCIONARIOS_OBRIGATORIA = "O campo 'Quantidade de funcionários' é de preenchimento obrigatório";

	public static final String MENSAGEM_QUANTIDADE_FUNCIONARIOS_NEGATIVA = "A quantidade de funcionários não pode ser negativa";

	public static final String MENSAGEM_CAPITAL_SOCIAL_OBRIGATORIO = "O campo 'Capital social' é de preenchimento obrigatório";

	public static final String MENSAGEM_CAPITAL_SOCIAL_NAO_POSITIVO = "O capital social deve ser maior que zero";

	public static final String MENSAGEM_CAPITAL_SOCIAL_LIMITE_EXCEDIDO = "O capital social não pode ultrapassar o limite permitido";

	public static final BigDecimal LIMITE_CAPITAL_SOCIAL = new BigDecimal("999999999.99");

	public static final String MENSAGEM_DATA_ABERTURA_OBRIGATORIA = "O campo 'Data de abertura' é de preenchimento obrigatório";

	public static final String MENSAGEM_DATA_ABERTURA_DEVE_SER_HOJE = "A data de abertura deve ser a data atual";

	public static final String MENSAGEM_ATIVA_OBRIGATORIA = "O campo 'Situação da empresa' é de preenchimento obrigatório";

	public static final int LIMITE_MAXIMO_ENDERECOS = 20;

	public static final int LIMITE_MAXIMO_TELEFONES = 10;

	public static final String MENSAGEM_ENDERECOS_OBRIGATORIOS = "A lista de endereços é obrigatória";

	public static final String MENSAGEM_ENDERECOS_VAZIOS = "A lista de endereços não pode estar vazia";

	public static final String MENSAGEM_ENDERECOS_LIMITE_EXCEDIDO = "A lista de endereços não pode ultrapassar 20 elementos";

	public static final String MENSAGEM_TELEFONES_OBRIGATORIOS = "A lista de telefones é obrigatória";

	public static final String MENSAGEM_TELEFONES_VAZIOS = "A lista de telefones não pode estar vazia";

	public static final String MENSAGEM_TELEFONES_LIMITE_EXCEDIDO = "A lista de telefones não pode ultrapassar 10 elementos";
}

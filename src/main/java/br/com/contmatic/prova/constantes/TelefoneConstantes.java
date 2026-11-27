package br.com.contmatic.prova.constantes;

public final class TelefoneConstantes {

	private TelefoneConstantes() {
	}

	public static final String MENSAGEM_DDD_OBRIGATORIO = "O campo 'DDD' é de preenchimento obrigatório";

	public static final String MENSAGEM_DDD_INVALIDO = "O DDD informado é inválido";

	public static final String MENSAGEM_NUMERO_OBRIGATORIO = "O campo 'Número de telefone' é de preenchimento obrigatório";

	public static final String MENSAGEM_NUMERO_INVALIDO = "O número de telefone informado é inválido";

	public static final int QUANTIDADE_DIGITOS_DDD = 2;

	public static final int QUANTIDADE_DIGITOS_FIXO_ANTES_HIFEN = 4;

	public static final int QUANTIDADE_DIGITOS_FIXO_DEPOIS_HIFEN = 4;

	public static final int QUANTIDADE_DIGITOS_MOVEL_ANTES_HIFEN = 5;

	public static final int QUANTIDADE_DIGITOS_MOVEL_DEPOIS_HIFEN = 4;

	public static final String PADRAO_DDD = "[1-9]{" + QUANTIDADE_DIGITOS_DDD + "}";

	public static final String PADRAO_TELEFONE_FIXO = "[2-6][0-9]{" + (QUANTIDADE_DIGITOS_FIXO_ANTES_HIFEN - 1)
			+ "}-?[0-9]{" + QUANTIDADE_DIGITOS_FIXO_DEPOIS_HIFEN + "}";

	public static final String PADRAO_TELEFONE_MOVEL = "[7-9][0-9]{" + (QUANTIDADE_DIGITOS_MOVEL_ANTES_HIFEN - 1)
			+ "}-?[0-9]{" + QUANTIDADE_DIGITOS_MOVEL_DEPOIS_HIFEN + "}";
}

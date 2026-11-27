package br.com.contmatic.prova.constantes;

public final class EnderecoConstantes {

	private EnderecoConstantes() { // private impede a criação de objetos dessa classe
	}

	public static final String MENSAGEM_CIDADE_OBRIGATORIA = "O campo 'Cidade' é de preenchimento obrigatório";

	public static final String MENSAGEM_CEP_OBRIGATORIO = "O campo 'CEP' é de preenchimento obrigatório";

	public static final String MENSAGEM_CEP_INVALIDO = "O CEP deve conter 8 números, com ou sem hífen";

	public static final int QUANTIDADE_DIGITOS_CEP_ANTES_HIFEN = 5;

	public static final int QUANTIDADE_DIGITOS_CEP_DEPOIS_HIFEN = 3;

	public static final String PADRAO_CEP = "[0-9]{" + QUANTIDADE_DIGITOS_CEP_ANTES_HIFEN + "}-?[0-9]{"
			+ QUANTIDADE_DIGITOS_CEP_DEPOIS_HIFEN + "}";                              // -? permite um hífen opcional

	public static final String MENSAGEM_LOGRADOURO_OBRIGATORIO = "O campo 'Logradouro' é de preenchimento obrigatório";

	public static final String MENSAGEM_NUMERO_OBRIGATORIO = "O campo 'Número' é de preenchimento obrigatório";

	public static final String MENSAGEM_BAIRRO_OBRIGATORIO = "O campo 'Bairro' é de preenchimento obrigatório";

	public static final String MENSAGEM_ESTADO_OBRIGATORIO = "O campo 'Estado' é de preenchimento obrigatório";
}

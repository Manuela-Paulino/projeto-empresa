package br.com.contmatic.prova.util;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import br.com.contmatic.prova.constantes.EmpresaConstantes;

public class CnpjUtilTest {

	@Test
	void nao_deve_aceitar_cnpj_nulo() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> CnpjUtil.validateCnpj(null));
		assertEquals(EmpresaConstantes.MENSAGEM_CNPJ_INVALIDO, erro.getMessage());
	}

	@Test
	void nao_deve_aceitar_cnpj_vazio() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> CnpjUtil.validateCnpj(""));
		assertEquals(EmpresaConstantes.MENSAGEM_CNPJ_INVALIDO, erro.getMessage());
	}

	@Test
	void nao_deve_aceitar_cnpj_em_branco() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> CnpjUtil.validateCnpj("  "));
		assertEquals(EmpresaConstantes.MENSAGEM_CNPJ_INVALIDO, erro.getMessage());
	}

	@Test
	void deve_aceitar_cnpj_numerico_valido() {
		assertDoesNotThrow(() -> CnpjUtil.validateCnpj("11.222.333/0001-81"));
	}

	@Test
	void deve_aceitar_cnpj_alfanumerico_valido() {
		assertDoesNotThrow(() -> CnpjUtil.validateCnpj("12.ABC.345/01DE-35"));
	}

	@Test
	void deve_aceitar_cnpj_alfanumerico_em_minusculas() {
		assertDoesNotThrow(() -> CnpjUtil.validateCnpj("12.abc.345/01de-35"));
	}

	@Test
	void nao_deve_aceitar_cnpj_numerico_com_digito_verificador_incorreto() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
				() -> CnpjUtil.validateCnpj("11.222.333/0001-82"));
		assertEquals(EmpresaConstantes.MENSAGEM_CNPJ_INVALIDO, erro.getMessage());
	}

	@Test
	void nao_deve_aceitar_cnpj_alfanumerico_com_digito_verificador_incorreto() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
				() -> CnpjUtil.validateCnpj("12.ABC.345/01DE-36"));
		assertEquals(EmpresaConstantes.MENSAGEM_CNPJ_INVALIDO, erro.getMessage());
	}

	@Test
	void nao_deve_aceitar_cnpj_com_todos_os_digitos_iguais() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
				() -> CnpjUtil.validateCnpj("11.111.111/1111-11"));
		assertEquals(EmpresaConstantes.MENSAGEM_CNPJ_INVALIDO, erro.getMessage());
	}

	@Test
	void deve_aceitar_cnpj_numerico_sem_formatacao() {
		assertDoesNotThrow(() -> CnpjUtil.validateCnpj("11222333000181"));
	}

	@Test
	void deve_aceitar_cnpj_alfanumerico_sem_formatacao() {
		assertDoesNotThrow(() -> CnpjUtil.validateCnpj("12ABC34501DE35"));
	}

	@Test
	void nao_deve_aceitar_cnpj_com_formato_incorreto() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
				() -> CnpjUtil.validateCnpj("12.ABC.345-01DE-35"));
		assertEquals(EmpresaConstantes.MENSAGEM_CNPJ_INVALIDO, erro.getMessage());
	}

	@Test
	void deve_normalizar_cnpj_alfanumerico() {
		String resultado = CnpjUtil.normalizeCnpj("12.abc.345/01de-35");
		assertEquals("12ABC34501DE35", resultado);
	}

	@Test
	void nao_deve_aceitar_cnpj_com_primeiro_digito_verificador_incorreto() {
		IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
				() -> CnpjUtil.validateCnpj("11.222.333/0001-91"));
		assertEquals(EmpresaConstantes.MENSAGEM_CNPJ_INVALIDO, erro.getMessage());
	}

	@Test
	void deve_aceitar_cnpj_com_primeiro_digito_verificador_zero() {
		assertDoesNotThrow(() -> CnpjUtil.validateCnpj("86.000.470/3154-06"));
	}

	@Test
	void deve_aceitar_cnpj_com_espacos_externos() {
		assertDoesNotThrow(() -> CnpjUtil.validateCnpj(" 12.ABC.345/01DE-35 "));
	}
}

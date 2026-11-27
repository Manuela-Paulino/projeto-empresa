package br.com.contmatic.prova.util;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import br.com.contmatic.prova.constantes.CpfConstantes;

public class CpfUtilTest {

	@Test
	void deve_aceitar_cpf_formatado() {
		assertDoesNotThrow(() -> 
				CpfUtil.validarCpf("511.572.358-16"));
	}
	
	@Test
	void deve_aceitar_cpf_sem_formatacao() {
		assertDoesNotThrow(() ->
				CpfUtil.validarCpf("51157235816"));
	}
	
	@Test
    void deve_aceitar_cpf_com_primeiro_digito_verificador_zero() {
        assertDoesNotThrow(() ->
                CpfUtil.validarCpf("869.526.632-07"));
    }

    @Test
    void deve_aceitar_cpf_com_segundo_digito_verificador_zero() {
        assertDoesNotThrow(() ->
                CpfUtil.validarCpf("094.124.212-90"));
    }

    @Test
    void deve_aceitar_cpf_com_espacos_externos() {
        assertDoesNotThrow(() ->
                CpfUtil.validarCpf(" 529.982.247-25 "));
    }

    @Test
    void nao_deve_aceitar_cpf_nulo() {
        IllegalArgumentException erro = assertThrows(
                IllegalArgumentException.class,
                () -> CpfUtil.validarCpf(null));
        assertEquals(CpfConstantes.MENSAGEM_CPF_INVALIDO, erro.getMessage());
    }
    
    @Test
    void nao_deve_aceitar_cpf_vazio() {
        IllegalArgumentException erro = assertThrows(
                IllegalArgumentException.class,
                () -> CpfUtil.validarCpf(""));
        assertEquals(CpfConstantes.MENSAGEM_CPF_INVALIDO, erro.getMessage());
    }

    @Test
    void nao_deve_aceitar_cpf_em_branco() {
        IllegalArgumentException erro = assertThrows(
                IllegalArgumentException.class,
                () -> CpfUtil.validarCpf("   "));
        assertEquals(CpfConstantes.MENSAGEM_CPF_INVALIDO, erro.getMessage());
    }

    @Test
    void nao_deve_aceitar_cpf_com_quantidade_incorreta_de_digitos() {
        IllegalArgumentException erro = assertThrows(
                IllegalArgumentException.class,
                () -> CpfUtil.validarCpf("5299822472"));
        assertEquals(CpfConstantes.MENSAGEM_CPF_INVALIDO, erro.getMessage());
    }

    @Test
    void nao_deve_aceitar_cpf_com_letras() {
        IllegalArgumentException erro = assertThrows(
                IllegalArgumentException.class,
                () -> CpfUtil.validarCpf("529.98A.247-25"));
        assertEquals(CpfConstantes.MENSAGEM_CPF_INVALIDO, erro.getMessage());
    }
    
    @Test
    void nao_deve_aceitar_cpf_com_separadores_em_posicoes_incorretas() {
        IllegalArgumentException erro = assertThrows(
                IllegalArgumentException.class,
                () -> CpfUtil.validarCpf("529-982.247.25"));
        assertEquals(CpfConstantes.MENSAGEM_CPF_INVALIDO, erro.getMessage());
    }

    @Test
    void nao_deve_aceitar_cpf_com_primeiro_digito_verificador_incorreto() {
        IllegalArgumentException erro = assertThrows(
                IllegalArgumentException.class,
                () -> CpfUtil.validarCpf("529.982.247-35"));
        assertEquals(CpfConstantes.MENSAGEM_CPF_INVALIDO, erro.getMessage());
    }

    @Test
    void nao_deve_aceitar_cpf_com_segundo_digito_verificador_incorreto() {
        IllegalArgumentException erro = assertThrows(
                IllegalArgumentException.class,
                () -> CpfUtil.validarCpf("529.982.247-26"));
        assertEquals(CpfConstantes.MENSAGEM_CPF_INVALIDO, erro.getMessage());
    }
    
    @Test
    void nao_deve_aceitar_cpf_com_todos_os_digitos_iguais() {
        IllegalArgumentException erro = assertThrows(
                IllegalArgumentException.class,
                () -> CpfUtil.validarCpf("111.111.111-11"));
        assertEquals(CpfConstantes.MENSAGEM_CPF_INVALIDO, erro.getMessage());
    }
}

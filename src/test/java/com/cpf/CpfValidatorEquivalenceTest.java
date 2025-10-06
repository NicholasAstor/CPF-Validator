package com.cpf;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Testes baseados em Particionamento de Equivalência.
 * 
 * Técnica: Divide o domínio de entrada em classes de equivalência onde
 * todos os elementos de uma classe devem ser tratados da mesma forma.
 * 
 * Classes identificadas:
 * - CE1: CPFs válidos (formato correto, dígitos verificadores corretos)
 * - CE2: CPFs com formatação válida (pontos e traço)
 * - CE3: CPFs inválidos - sequências repetidas
 * - CE4: CPFs inválidos - dígitos verificadores incorretos
 * - CE5: CPFs inválidos - tamanho incorreto
 * - CE6: CPFs inválidos - caracteres não numéricos
 * - CE7: CPFs nulos ou vazios
 */
@DisplayName("Testes de Particionamento de Equivalência - CPF Validator")
public class CpfValidatorEquivalenceTest {
    
    private CpfValidator validator;
    
    @BeforeEach
    void setUp() {
        validator = new CpfValidator();
    }
    
    @ParameterizedTest
    @ValueSource(strings = {
        "52998224725",  
        "11144477735",  
        "34608514300",  
    })
    @DisplayName("CE1: CPFs válidos sem formatação devem retornar true")
    void testCpfsValidosSemFormatacao(String cpf) {
        assertTrue(validator.isValid(cpf), 
            "CPF válido '" + cpf + "' deveria retornar true");
    }
    
    @ParameterizedTest
    @ValueSource(strings = {
        "529.982.247-25", 
        "111.444.777-35", 
        "346.085.143-00",  
    })
    @DisplayName("CE2: CPFs válidos com formatação devem retornar true")
    void testCpfsValidosComFormatacao(String cpf) {
        assertTrue(validator.isValid(cpf), 
            "CPF formatado válido '" + cpf + "' deveria retornar true");
    }
    
    @ParameterizedTest
    @ValueSource(strings = {
        "00000000000",
        "11111111111",
        "22222222222",
        "33333333333",
        "44444444444",
        "55555555555",
        "66666666666",
        "77777777777",
        "88888888888",
        "99999999999"
    })
    @DisplayName("CE3: CPFs com todos dígitos iguais devem retornar false")
    void testCpfsSequenciaRepetida(String cpf) {
        assertFalse(validator.isValid(cpf), 
            "CPF com sequência repetida '" + cpf + "' deveria retornar false");
    }
    
    @ParameterizedTest
    @ValueSource(strings = {
        "52998224726",
        "52998224735",
        "52998224715",
        "11144477736",
        "34608514301" 
    })
    @DisplayName("CE4: CPFs com dígitos verificadores incorretos devem retornar false")
    void testCpfsDigitosVerificadoresIncorretos(String cpf) {
        assertFalse(validator.isValid(cpf), 
            "CPF com dígitos verificadores incorretos '" + cpf + "' deveria retornar false");
    }
    
    @ParameterizedTest
    @ValueSource(strings = {
        "123",          
        "12345",        
        "1234567890",   
        "123456789012", 
        "12345678901234"
    })
    @DisplayName("CE5: CPFs com tamanho incorreto devem retornar false")
    void testCpfsTamanhoIncorreto(String cpf) {
        assertFalse(validator.isValid(cpf), 
            "CPF com tamanho incorreto '" + cpf + "' deveria retornar false");
    }
    
    @ParameterizedTest
    @ValueSource(strings = {
        "529982247a5",   
        "529.982.247-2a",   
        "abc.def.ghi-jk",
    })
    @DisplayName("CE6: CPFs com caracteres não numéricos (exceto . e -) devem retornar false")
    void testCpfsCaracteresNaoNumericos(String cpf) {
        assertFalse(validator.isValid(cpf), 
            "CPF com caracteres inválidos '" + cpf + "' deveria retornar false");
    }
    
    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {
        "   ",
        "\t",
        "\n"
    })
    @DisplayName("CE7: CPFs nulos, vazios ou apenas espaços devem retornar false")
    void testCpfsNulosOuVazios(String cpf) {
        assertFalse(validator.isValid(cpf), 
            "CPF nulo/vazio/espaços deveria retornar false");
    }
    
    @Test
    @DisplayName("Método formata() deve retornar CPF no padrão XXX.XXX.XXX-XX")
    void testFormatacaoCpf() {
        String cpfSemFormatacao = "52998224725";
        String cpfFormatado = validator.formata(cpfSemFormatacao);
        
        assertEquals("529.982.247-25", cpfFormatado, 
            "CPF deveria ser formatado corretamente");
    }
    
    @Test
    @DisplayName("Método formata() deve retornar null para CPF inválido")
    void testFormatacaoCpfInvalido() {
        String cpfInvalido = "123";
        String resultado = validator.formata(cpfInvalido);
        
        assertNull(resultado, 
            "Formatação de CPF inválido deveria retornar null");
    }
    
    @Test
    @DisplayName("Método removeFormatacao() deve remover pontos e traços")
    void testRemocaoFormatacao() {
        String cpfFormatado = "529.982.247-25";
        String cpfLimpo = validator.removeFormatacao(cpfFormatado);
        
        assertEquals("52998224725", cpfLimpo, 
            "Formatação deveria ser removida corretamente");
    }
}
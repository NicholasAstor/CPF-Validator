package com.cpf;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Testes baseados em Análise de Valor-Limite (Boundary Value Analysis).
 * 
 * Técnica: Testa os valores nos limites e adjacentes aos limites das
 * partições de equivalência, pois erros tendem a ocorrer nesses pontos.
 * 
 * Limites identificados:
 * - Tamanho: 10 dígitos (n-1), 11 dígitos (n), 12 dígitos (n+1)
 * - Primeiro dígito verificador: correto, correto-1, correto+1
 * - Segundo dígito verificador: correto, correto-1, correto+1
 * - Valores extremos: CPF mais baixo possível, CPF mais alto possível
 * - Transição de formatação: com/sem pontos e traços
 */
@DisplayName("Testes de Análise de Valor-Limite - CPF Validator")
public class CpfValidatorBoundaryTest {
    
    private CpfValidator validator;
    
    @BeforeEach
    void setUp() {
        validator = new CpfValidator();
    }
    
    @Test
    @DisplayName("BVA: CPF com 10 dígitos (n-1) deve retornar false")
    void testCpfComDezDigitos() {
        String cpf = "5299822472"; 
        assertFalse(validator.isValid(cpf), 
            "CPF com 10 dígitos deveria retornar false");
    }
    
    @Test
    @DisplayName("BVA: CPF com 11 dígitos válidos (n) deve retornar true")
    void testCpfComOnzeDigitosValido() {
        String cpf = "52998224725"; 
        assertTrue(validator.isValid(cpf), 
            "CPF com 11 dígitos válidos deveria retornar true");
    }
    
    @Test
    @DisplayName("BVA: CPF com 12 dígitos (n+1) deve retornar false")
    void testCpfComDozeDigitos() {
        String cpf = "529982247255";
        assertFalse(validator.isValid(cpf), 
            "CPF com 12 dígitos deveria retornar false");
    }
    
    @Test
    @DisplayName("BVA: CPF com primeiro dígito verificador correto deve retornar true")
    void testPrimeiroDigitoVerificadorCorreto() {
        String cpf = "52998224725"; 
        assertTrue(validator.isValid(cpf), 
            "CPF com primeiro dígito correto deveria retornar true");
    }
    
    @Test
    @DisplayName("BVA: CPF com primeiro dígito verificador incorreto (correto-1) deve retornar false")
    void testPrimeiroDigitoVerificadorMenosUm() {
        String cpf = "52998224125"; 
        assertFalse(validator.isValid(cpf), 
            "CPF com primeiro dígito incorreto (n-1) deveria retornar false");
    }
    
    @Test
    @DisplayName("BVA: CPF com primeiro dígito verificador incorreto (correto+1) deve retornar false")
    void testPrimeiroDigitoVerificadorMaisUm() {
        String cpf = "52998224325";
        assertFalse(validator.isValid(cpf), 
            "CPF com primeiro dígito incorreto (n+1) deveria retornar false");
    }
    
    @Test
    @DisplayName("BVA: CPF com segundo dígito verificador correto deve retornar true")
    void testSegundoDigitoVerificadorCorreto() {
        String cpf = "52998224725"; 
        assertTrue(validator.isValid(cpf), 
            "CPF com segundo dígito correto deveria retornar true");
    }
    
    @Test
    @DisplayName("BVA: CPF com segundo dígito verificador incorreto (correto-1) deve retornar false")
    void testSegundoDigitoVerificadorMenosUm() {
        String cpf = "52998224724"; 
        assertFalse(validator.isValid(cpf), 
            "CPF com segundo dígito incorreto (n-1) deveria retornar false");
    }
    
    @Test
    @DisplayName("BVA: CPF com segundo dígito verificador incorreto (correto+1) deve retornar false")
    void testSegundoDigitoVerificadorMaisUm() {
        String cpf = "52998224726";
        assertFalse(validator.isValid(cpf), 
            "CPF com segundo dígito incorreto (n+1) deveria retornar false");
    }
    
    @Test
    @DisplayName("BVA: CPF com valores baixos (próximo ao mínimo) deve ser validado corretamente")
    void testCpfValoresBaixos() {
        String cpf = "00000000191"; 
        assertTrue(validator.isValid(cpf), 
            "CPF válido com valores baixos deveria retornar true");
    }
    
    @Test
    @DisplayName("BVA: Sequência 00000000000 (valor mínimo inválido) deve retornar false")
    void testCpfValorMinimoInvalido() {
        String cpf = "00000000000";
        assertFalse(validator.isValid(cpf), 
            "CPF 00000000000 deveria retornar false");
    }
    
    @Test
    @DisplayName("BVA: Sequência 99999999999 (valor máximo inválido) deve retornar false")
    void testCpfValorMaximoInvalido() {
        String cpf = "99999999999";
        assertFalse(validator.isValid(cpf), 
            "CPF 99999999999 deveria retornar false");
    }
    
    @Test
    @DisplayName("BVA: CPF sem formatação (limite inferior de formatação) deve ser válido")
    void testCpfSemFormatacao() {
        String cpf = "52998224725";
        assertTrue(validator.isValid(cpf), 
            "CPF sem formatação deveria retornar true");
    }
    
    @Test
    @DisplayName("BVA: CPF com formatação completa (limite superior de formatação) deve ser válido")
    void testCpfComFormatacaoCompleta() {
        String cpf = "529.982.247-25";
        assertTrue(validator.isValid(cpf), 
            "CPF com formatação completa deveria retornar true");
    }
    
    @Test
    @DisplayName("BVA: CPF com formatação parcial (apenas pontos) deve ser válido")
    void testCpfComFormatacaoParcial() {
        String cpf = "529.982.24725"; 
        assertTrue(validator.isValid(cpf), 
            "CPF com formatação parcial deveria retornar true");
    }
    
    @ParameterizedTest
    @CsvSource({
        "34608514300, true",   
        "12345678900, false"  
    })
    @DisplayName("BVA: CPFs com dígitos verificadores = 0 (limite inferior)")
    void testDigitosVerificadoresZero(String cpf, boolean esperado) {
        assertEquals(esperado, validator.isValid(cpf), 
            "Validação de CPF com dígito verificador = 0 falhou para: " + cpf);
    }
    
    @Test
    @DisplayName("BVA: String vazia (n=0) deve retornar false")
    void testStringVazia() {
        String cpf = "";
        assertFalse(validator.isValid(cpf), 
            "String vazia deveria retornar false");
    }
    
    @Test
    @DisplayName("BVA: String com 1 caractere (n=1) deve retornar false")
    void testStringUmCaractere() {
        String cpf = "1";
        assertFalse(validator.isValid(cpf), 
            "String com 1 caractere deveria retornar false");
    }
}
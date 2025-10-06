package com.cpf;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Testes baseados em Tabela de Decisão (Decision Table Testing).
 * 
 * Técnica: Mapeia todas as combinações de condições de entrada e suas
 * respectivas ações/resultados esperados em formato de tabela.
 * 
 * Condições avaliadas:
 * C1: Tamanho = 11 dígitos (após remover formatação)?
 * C2: Contém apenas dígitos (0-9)?
 * C3: NÃO é sequência repetida (111...111)?
 * C4: Primeiro dígito verificador correto?
 * C5: Segundo dígito verificador correto?
 * 
 * Resultado:
 * R: CPF é válido?
 * 
 * Tabela de Decisão:
 * ┌────┬────┬────┬────┬────┬────┬────┬────┬────┬────┬────┬────┐
 * │ T# │ T1 │ T2 │ T3 │ T4 │ T5 │ T6 │ T7 │ T8 │ T9 │T10 │T11 │
 * ├────┼────┼────┼────┼────┼────┼────┼────┼────┼────┼────┼────┤
 * │ C1 │ S  │ S  │ S  │ S  │ S  │ N  │ S  │ N  │ N  │ S  │ S  │
 * │ C2 │ S  │ S  │ S  │ S  │ N  │ S  │ S  │ N  │ S  │ S  │ S  │
 * │ C3 │ S  │ S  │ N  │ S  │ S  │ S  │ S  │ S  │ S  │ S  │ S  │
 * │ C4 │ S  │ N  │ S  │ S  │ S  │ S  │ S  │ S  │ S  │ N  │ S  │
 * │ C5 │ S  │ S  │ S  │ N  │ S  │ S  │ S  │ S  │ S  │ S  │ N  │
 * ├────┼────┼────┼────┼────┼────┼────┼────┼────┼────┼────┼────┤
 * │ R  │ V  │ F  │ F  │ F  │ F  │ F  │ V* │ F  │ F  │ F  │ F  │
 * └────┴────┴────┴────┴────┴────┴────┴────┴────┴────┴────┴────┘
 * 
 * V = Válido, F = Falso
 * *T7: CPF formatado (529.982.247-25) - formatação é removida antes da validação
 */
@DisplayName("Testes de Tabela de Decisão - CPF Validator")
public class CpfValidatorDecisionTableTest {
    
    private CpfValidator validator;
    
    @BeforeEach
    void setUp() {
        validator = new CpfValidator();
    }
    
    @ParameterizedTest(name = "[T{index}] CPF={0} → Esperado={7}")
    @CsvSource({
        "52998224725, true, true, true, true, true, VÁLIDO, T1-Todas_Condições_Verdadeiras",
        
        "52998224125, true, true, true, false, true, INVÁLIDO, T2-Primeiro_Dígito_Incorreto",
        
        "11111111111, true, true, false, true, true, INVÁLIDO, T3-Sequência_Repetida",
        
        "52998224726, true, true, true, true, false, INVÁLIDO, T4-Segundo_Dígito_Incorreto",
        
        "529982247a5, true, false, true, true, true, INVÁLIDO, T5-Caracteres_Não_Numéricos",
        
        "123456789, false, true, true, true, true, INVÁLIDO, T6-Tamanho_Incorreto_9_dígitos",
        
        "529.982.247-25, true, true, true, true, true, VÁLIDO, T7-CPF_Formatado_Válido",
        
        "12a45, false, false, true, true, true, INVÁLIDO, T8-Tamanho_E_Caracteres_Inválidos",
        
        "123456789012, false, true, true, true, true, INVÁLIDO, T9-Tamanho_12_Dígitos",
        
        "52998224999, true, true, true, false, false, INVÁLIDO, T10-Ambos_Dígitos_Incorretos",
        
        "11144477736, true, true, true, true, false, INVÁLIDO, T11-Apenas_Segundo_Dígito_Incorreto"
    })
    @DisplayName("DT: Tabela de Decisão Completa")
    void testTabelaDecisaoCompleta(
        String cpf,
        boolean c1TamanhoOnze,
        boolean c2ApenasDigitos,
        boolean c3NaoRepetido,
        boolean c4PrimeiroDigitoCorreto,
        boolean c5SegundoDigitoCorreto,
        String resultadoEsperado,
        String descricaoCaso
    ) {
        boolean esperado = resultadoEsperado.equals("VÁLIDO");
        boolean resultado = validator.isValid(cpf);
        
        assertEquals(esperado, resultado, 
            String.format(
                "Falha no caso: %s\n" +
                "CPF: %s\n" +
                "Condições: C1=%s, C2=%s, C3=%s, C4=%s, C5=%s\n" +
                "Esperado: %s, Obtido: %s",
                descricaoCaso, cpf,
                c1TamanhoOnze, c2ApenasDigitos, c3NaoRepetido,
                c4PrimeiroDigitoCorreto, c5SegundoDigitoCorreto,
                resultadoEsperado, resultado ? "VÁLIDO" : "INVÁLIDO"
            )
        );
    }
    
    @ParameterizedTest
    @CsvSource({
        "abc, false, false, false, false, false",  
        "'', false, false, false, false, false",    
        "00000000000, true, true, false, false, false" 
    })
    @DisplayName("DT: Casos com múltiplas condições falsas")
    void testMultiplasCondicoesFalsas(String cpf, boolean c1, boolean c2, boolean c3, boolean c4, boolean c5) {
        assertFalse(validator.isValid(cpf), 
            String.format("CPF '%s' com múltiplas condições falsas deveria ser inválido", cpf));
    }
    
    @ParameterizedTest
    @CsvSource({
        "34608514300", 
        "11144477735",  
        "50051438070"    
    })
    @DisplayName("DT: Casos válidos com todas condições verdadeiras")
    void testCasosValidosTodasCondicoesVerdadeiras(String cpf) {
        assertTrue(validator.isValid(cpf), 
            String.format("CPF '%s' com todas condições verdadeiras deveria ser válido", cpf));
    }
    
    @ParameterizedTest
    @CsvSource({
        "111.444.777-35, true",  
        "346.085.143-00, true",  
        "111.444.777-36, false",   
        "529-982-247-25, true"     
    })
    @DisplayName("DT: Casos com formatação variada")
    void testCasosComFormatacaoVariada(String cpf, boolean esperado) {
        assertEquals(esperado, validator.isValid(cpf), 
            String.format("Validação de CPF formatado '%s' falhou", cpf));
    }
    
    @ParameterizedTest
    @CsvSource({
        "00000000000, false", 
        "22222222222, false", 
        "55555555555, false",  
        "88888888888, false", 
        "99999999999, false"   
    })
    @DisplayName("DT: Condição C3 - Sequências repetidas sempre inválidas")
    void testCondicaoC3SequenciasRepetidas(String cpf, boolean esperado) {
        assertEquals(esperado, validator.isValid(cpf), 
            String.format("Sequência repetida '%s' deveria ser inválida", cpf));
    }
    
    @ParameterizedTest
    @CsvSource({
        "529982247,   false", 
        "5299822472,  false",  
        "52998224725, true",   
        "529982247255, false"  
    })
    @DisplayName("DT: Condição C1 - Tamanho deve ser exatamente 11")
    void testCondicaoC1Tamanho(String cpf, boolean esperado) {
        assertEquals(esperado, validator.isValid(cpf), 
            String.format("Validação de tamanho falhou para CPF '%s'", cpf));
    }
}
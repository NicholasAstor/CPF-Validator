# Documentação de Casos de Teste - Validador de CPF

## Sistema sob Teste (SUT)

**Nome:** CpfValidator  
**Linguagem:** Java 21  
**Framework de Testes:** JUnit 5  
**Descrição:** Sistema para validação de números de CPF (Cadastro de Pessoas Físicas) brasileiro.

---

## Técnicas de Teste Aplicadas

Este projeto implementa três técnicas de teste de caixa-preta:

1. **Particionamento de Equivalência**
2. **Análise de Valor-Limite (Boundary Value Analysis)**
3. **Tabela de Decisão (Decision Table Testing)**

---

## Particionamento de Equivalência

### Objetivo

Dividir o domínio de entrada em classes onde todos os elementos devem ser tratados de forma similar pelo sistema.

### Classes de Equivalência Identificadas

| ID  | Classe                           | Descrição                                          | Válida?     |
| --- | -------------------------------- | -------------------------------------------------- | ----------- |
| CE1 | CPFs válidos sem formatação      | 11 dígitos numéricos com verificadores corretos    | ✅ Válida   |
| CE2 | CPFs válidos com formatação      | Formato XXX.XXX.XXX-XX com verificadores corretos  | ✅ Válida   |
| CE3 | Sequências repetidas             | Todos os 11 dígitos iguais (000...000 a 999...999) | ❌ Inválida |
| CE4 | Dígitos verificadores incorretos | 11 dígitos mas verificadores errados               | ❌ Inválida |
| CE5 | Tamanho incorreto                | Menos ou mais de 11 dígitos                        | ❌ Inválida |
| CE6 | Caracteres não numéricos         | Contém letras ou símbolos (exceto . e -)           | ❌ Inválida |
| CE7 | Nulos ou vazios                  | null, "", espaços em branco                        | ❌ Inválida |

### Casos de Teste - Particionamento de Equivalência

#### TC-PE-001: CPFs Válidos Sem Formatação (CE1)

- **Entrada:** `"52998224725"`, `"11144477735"`, `"34608514300"`
- **Resultado Esperado:** `true`
- **Rastreabilidade:** CE1 → testCpfsValidosSemFormatacao()
- **Status:** ✅ Passou

#### TC-PE-002: CPFs Válidos Com Formatação (CE2)

- **Entrada:** `"529.982.247-25"`, `"111.444.777-35"`, `"346.085.143-00"`
- **Resultado Esperado:** `true`
- **Rastreabilidade:** CE2 → testCpfsValidosComFormatacao()
- **Status:** ✅ Passou

#### TC-PE-003: Sequências Repetidas (CE3)

- **Entrada:** `"00000000000"`, `"11111111111"`, `"22222222222"`, ..., `"99999999999"`
- **Resultado Esperado:** `false`
- **Rastreabilidade:** CE3 → testCpfsSequenciaRepetida()
- **Status:** ✅ Passou

#### TC-PE-004: Dígitos Verificadores Incorretos (CE4)

- **Entrada:** `"52998224726"`, `"52998224735"`, `"11144477736"`
- **Resultado Esperado:** `false`
- **Rastreabilidade:** CE4 → testCpfsDigitosVerificadoresIncorretos()
- **Status:** ✅ Passou

#### TC-PE-005: Tamanho Incorreto (CE5)

- **Entrada:** `"123"`, `"1234567890"`, `"123456789012"`
- **Resultado Esperado:** `false`
- **Rastreabilidade:** CE5 → testCpfsTamanhoIncorreto()
- **Status:** ✅ Passou

#### TC-PE-006: Caracteres Não Numéricos (CE6)

- **Entrada:** `"529982247a5"`, `"abc.def.ghi-jk"`
- **Resultado Esperado:** `false`
- **Rastreabilidade:** CE6 → testCpfsCaracteresNaoNumericos()
- **Status:** ✅ Passou

#### TC-PE-007: Nulos ou Vazios (CE7)

- **Entrada:** `null`, `""`, `"   "`, `"\t"`
- **Resultado Esperado:** `false`
- **Rastreabilidade:** CE7 → testCpfsNulosOuVazios()
- **Status:** ✅ Passou

---

## 2️⃣ Análise de Valor-Limite (BVA)

### Objetivo

Testar valores nos limites e adjacentes aos limites das partições, pois erros tendem a ocorrer nesses pontos críticos.

### Limites Identificados

| Limite                          | Valores Testados                   |
| ------------------------------- | ---------------------------------- |
| **Tamanho**                     | 10 (n-1), 11 (n), 12 (n+1) dígitos |
| **Primeiro dígito verificador** | correto, correto-1, correto+1      |
| **Segundo dígito verificador**  | correto, correto-1, correto+1      |
| **Valores extremos**            | CPFs com dígitos 0 e 9             |
| **Formatação**                  | sem formatação, parcial, completa  |

### Casos de Teste - Análise de Valor-Limite

#### TC-BVA-001: Limite de Tamanho (n-1)

- **Entrada:** `"5299822472"` (10 dígitos)
- **Resultado Esperado:** `false`
- **Rastreabilidade:** Limite tamanho → testCpfComDezDigitos()
- **Status:** ✅ Passou

#### TC-BVA-002: Limite de Tamanho (n)

- **Entrada:** `"52998224725"` (11 dígitos)
- **Resultado Esperado:** `true`
- **Rastreabilidade:** Limite tamanho → testCpfComOnzeDigitosValido()
- **Status:** ✅ Passou

#### TC-BVA-003: Limite de Tamanho (n+1)

- **Entrada:** `"529982247255"` (12 dígitos)
- **Resultado Esperado:** `false`
- **Rastreabilidade:** Limite tamanho → testCpfComDozeDigitos()
- **Status:** ✅ Passou

#### TC-BVA-004: Primeiro Dígito Verificador (correto)

- **Entrada:** `"52998224725"` (primeiro dígito = 2, correto)
- **Resultado Esperado:** `true`
- **Rastreabilidade:** Limite dígito 1 → testPrimeiroDigitoVerificadorCorreto()
- **Status:** ✅ Passou

#### TC-BVA-005: Primeiro Dígito Verificador (correto-1)

- **Entrada:** `"52998224125"` (primeiro dígito = 1, deveria ser 2)
- **Resultado Esperado:** `false`
- **Rastreabilidade:** Limite dígito 1 → testPrimeiroDigitoVerificadorMenosUm()
- **Status:** ✅ Passou

#### TC-BVA-006: Primeiro Dígito Verificador (correto+1)

- **Entrada:** `"52998224325"` (primeiro dígito = 3, deveria ser 2)
- **Resultado Esperado:** `false`
- **Rastreabilidade:** Limite dígito 1 → testPrimeiroDigitoVerificadorMaisUm()
- **Status:** ✅ Passou

#### TC-BVA-007: Segundo Dígito Verificador (correto)

- **Entrada:** `"52998224725"` (segundo dígito = 5, correto)
- **Resultado Esperado:** `true`
- **Rastreabilidade:** Limite dígito 2 → testSegundoDigitoVerificadorCorreto()
- **Status:** ✅ Passou

#### TC-BVA-008: Segundo Dígito Verificador (correto-1)

- **Entrada:** `"52998224724"` (segundo dígito = 4, deveria ser 5)
- **Resultado Esperado:** `false`
- **Rastreabilidade:** Limite dígito 2 → testSegundoDigitoVerificadorMenosUm()
- **Status:** ✅ Passou

#### TC-BVA-009: Segundo Dígito Verificador (correto+1)

- **Entrada:** `"52998224726"` (segundo dígito = 6, deveria ser 5)
- **Resultado Esperado:** `false`
- **Rastreabilidade:** Limite dígito 2 → testSegundoDigitoVerificadorMaisUm()
- **Status:** ✅ Passou

#### TC-BVA-010: Valor Extremo - Dígitos Baixos

- **Entrada:** `"00000000191"` (CPF válido com valores baixos)
- **Resultado Esperado:** `true`
- **Rastreabilidade:** Valores extremos → testCpfValoresBaixos()
- **Status:** ✅ Passou

#### TC-BVA-011: Valor Extremo - Todos Zeros

- **Entrada:** `"00000000000"` (sequência mínima)
- **Resultado Esperado:** `false`
- **Rastreabilidade:** Valores extremos → testCpfValorMinimoInvalido()
- **Status:** ✅ Passou

#### TC-BVA-012: Valor Extremo - Todos Noves

- **Entrada:** `"99999999999"` (sequência máxima)
- **Resultado Esperado:** `false`
- **Rastreabilidade:** Valores extremos → testCpfValorMaximoInvalido()
- **Status:** ✅ Passou

#### TC-BVA-013: Formatação - Sem Formatação

- **Entrada:** `"52998224725"`
- **Resultado Esperado:** `true`
- **Rastreabilidade:** Limites formatação → testCpfSemFormatacao()
- **Status:** ✅ Passou

#### TC-BVA-014: Formatação - Completa

- **Entrada:** `"529.982.247-25"`
- **Resultado Esperado:** `true`
- **Rastreabilidade:** Limites formatação → testCpfComFormatacaoCompleta()
- **Status:** ✅ Passou

#### TC-BVA-015: Formatação - Parcial

- **Entrada:** `"529.982.24725"` (sem traço)
- **Resultado Esperado:** `true`
- **Rastreabilidade:** Limites formatação → testCpfComFormatacaoParcial()
- **Status:** ✅ Passou

---

## 3️⃣ Tabela de Decisão

### Objetivo

Mapear todas as combinações relevantes de condições de entrada e seus respectivos resultados esperados.

### Condições Avaliadas

| ID  | Condição        | Descrição                                              |
| --- | --------------- | ------------------------------------------------------ |
| C1  | Tamanho = 11?   | CPF tem exatamente 11 dígitos após remover formatação? |
| C2  | Apenas dígitos? | CPF contém apenas números (0-9)?                       |
| C3  | Não repetido?   | CPF NÃO é sequência repetida (111...111)?              |
| C4  | Dígito 1 OK?    | Primeiro dígito verificador está correto?              |
| C5  | Dígito 2 OK?    | Segundo dígito verificador está correto?               |

### Tabela de Decisão Completa

| Teste | C1  | C2  | C3  | C4  | C5  | Resultado  | Descrição                       |
| ----- | --- | --- | --- | --- | --- | ---------- | ------------------------------- |
| T1    | ✅  | ✅  | ✅  | ✅  | ✅  | **VÁLIDO** | Todas condições verdadeiras     |
| T2    | ✅  | ✅  | ✅  | ❌  | ✅  | INVÁLIDO   | Primeiro dígito incorreto       |
| T3    | ✅  | ✅  | ❌  | ✅  | ✅  | INVÁLIDO   | Sequência repetida              |
| T4    | ✅  | ✅  | ✅  | ✅  | ❌  | INVÁLIDO   | Segundo dígito incorreto        |
| T5    | ✅  | ❌  | ✅  | ✅  | ✅  | INVÁLIDO   | Caracteres não numéricos        |
| T6    | ❌  | ✅  | ✅  | ✅  | ✅  | INVÁLIDO   | Tamanho incorreto               |
| T7    | ✅  | ✅  | ✅  | ✅  | ✅  | **VÁLIDO** | CPF formatado válido            |
| T8    | ❌  | ❌  | ✅  | ✅  | ✅  | INVÁLIDO   | Tamanho E caracteres inválidos  |
| T9    | ❌  | ✅  | ✅  | ✅  | ✅  | INVÁLIDO   | 12 dígitos                      |
| T10   | ✅  | ✅  | ✅  | ❌  | ❌  | INVÁLIDO   | Ambos dígitos incorretos        |
| T11   | ✅  | ✅  | ✅  | ✅  | ❌  | INVÁLIDO   | Apenas segundo dígito incorreto |

### Casos de Teste - Tabela de Decisão

#### TC-DT-001: T1 - Todas Condições Verdadeiras

- **Entrada:** `"52998224725"`
- **Condições:** C1=✅, C2=✅, C3=✅, C4=✅, C5=✅
- **Resultado Esperado:** `VÁLIDO`
- **Rastreabilidade:** T1 → testTabelaDecisaoCompleta()
- **Status:** ✅ Passou

#### TC-DT-002: T2 - Primeiro Dígito Incorreto

- **Entrada:** `"52998224125"`
- **Condições:** C1=✅, C2=✅, C3=✅, C4=❌, C5=✅
- **Resultado Esperado:** `INVÁLIDO`
- **Rastreabilidade:** T2 → testTabelaDecisaoCompleta()
- **Status:** ✅ Passou

#### TC-DT-003: T3 - Sequência Repetida

- **Entrada:** `"11111111111"`
- **Condições:** C1=✅, C2=✅, C3=❌, C4=✅, C5=✅
- **Resultado Esperado:** `INVÁLIDO`
- **Rastreabilidade:** T3 → testTabelaDecisaoCompleta()
- **Status:** ✅ Passou

#### TC-DT-004: T4 - Segundo Dígito Incorreto

- **Entrada:** `"52998224726"`
- **Condições:** C1=✅, C2=✅, C3=✅, C4=✅, C5=❌
- **Resultado Esperado:** `INVÁLIDO`
- **Rastreabilidade:** T4 → testTabelaDecisaoCompleta()
- **Status:** ✅ Passou

#### TC-DT-005: T5 - Caracteres Não Numéricos

- **Entrada:** `"529982247a5"`
- **Condições:** C1=✅, C2=❌, C3=✅, C4=✅, C5=✅
- **Resultado Esperado:** `INVÁLIDO`
- **Rastreabilidade:** T5 → testTabelaDecisaoCompleta()
- **Status:** ✅ Passou

#### TC-DT-006: T6 - Tamanho Incorreto

- **Entrada:** `"123456789"` (9 dígitos)
- **Condições:** C1=❌, C2=✅, C3=✅, C4=✅, C5=✅
- **Resultado Esperado:** `INVÁLIDO`
- **Rastreabilidade:** T6 → testTabelaDecisaoCompleta()
- **Status:** ✅ Passou

#### TC-DT-007: T7 - CPF Formatado Válido

- **Entrada:** `"529.982.247-25"`
- **Condições:** C1=✅, C2=✅, C3=✅, C4=✅, C5=✅
- **Resultado Esperado:** `VÁLIDO`
- **Rastreabilidade:** T7 → testTabelaDecisaoCompleta()
- **Status:** ✅ Passou

#### TC-DT-008: T8 - Tamanho E Caracteres Inválidos

- **Entrada:** `"12a45"`
- **Condições:** C1=❌, C2=❌, C3=✅, C4=✅, C5=✅
- **Resultado Esperado:** `INVÁLIDO`
- **Rastreabilidade:** T8 → testTabelaDecisaoCompleta()
- **Status:** ✅ Passou

#### TC-DT-009: T9 - 12 Dígitos

- **Entrada:** `"123456789012"`
- **Condições:** C1=❌, C2=✅, C3=✅, C4=✅, C5=✅
- **Resultado Esperado:** `INVÁLIDO`
- **Rastreabilidade:** T9 → testTabelaDecisaoCompleta()
- **Status:** ✅ Passou

#### TC-DT-010: T10 - Ambos Dígitos Incorretos

- **Entrada:** `"52998224999"`
- **Condições:** C1=✅, C2=✅, C3=✅, C4=❌, C5=❌
- **Resultado Esperado:** `INVÁLIDO`
- **Rastreabilidade:** T10 → testTabelaDecisaoCompleta()
- **Status:** ✅ Passou

#### TC-DT-011: T11 - Apenas Segundo Dígito Incorreto

- **Entrada:** `"11144477736"`
- **Condições:** C1=✅, C2=✅, C3=✅, C4=✅, C5=❌
- **Resultado Esperado:** `INVÁLIDO`
- **Rastreabilidade:** T11 → testTabelaDecisaoCompleta()
- **Status:** ✅ Passou

---

## Como Executar os Testes

### Pré-requisitos

- Java 11 ou superior
- Maven 3.6+

### Comandos

```bash
# Executar todos os testes
mvn test

# Executar apenas uma classe de teste
mvn test -Dtest=CpfValidatorEquivalenceTest

# Executar com relatório de cobertura
mvn clean test jacoco:report

# Ver relatório (abrir em navegador)
open target/site/jacoco/index.html
```

---

## Observações

1. **CPFs Válidos Usados:** Todos os CPFs válidos usados nos testes foram gerados seguindo o algoritmo oficial de validação.
2. **Formatação:** O validador aceita CPFs com ou sem formatação (pontos e traços).
3. **Sequências Conhecidas:** CPFs com todos os dígitos iguais (000.000.000-00 a 999.999.999-99) são sempre inválidos, mesmo que os dígitos verificadores estivessem "corretos" matematicamente.
4. **Null Safety:** O validador trata adequadamente entradas nulas e vazias.

---

## Referências

- Algoritmo de validação de CPF: Receita Federal do Brasil
- JUnit 5 User Guide: https://junit.org/junit5/docs/current/user-guide/
- Myers, G. J., Sandler, C., & Badgett, T. (2011). _The Art of Software Testing_. John Wiley & Sons.

---

**Última atualização:** 2025-09-30  
**Equipe:** [Nicholas Ástor Barbosa Navarro]  
**Disciplina:** Verificação e Validação - PUCRS

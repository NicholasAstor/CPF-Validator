# Validador de CPF - Projeto de Verificação e Validação

[![Java](https://img.shields.io/badge/Java-21.0.6+-orange.svg)](https://www.oracle.com/java/)
[![JUnit](https://img.shields.io/badge/JUnit-5.10.0-green.svg)](https://junit.org/junit5/)
[![Maven](https://img.shields.io/badge/Maven-3.6+-blue.svg)](https://maven.apache.org/)

Projeto desenvolvido para a disciplina de **Verificação e Validação**.

## Índice

- [Sobre o Projeto](#sobre-o-projeto)
- [Técnicas de Teste](#técnicas-de-teste)
- [Estrutura do Projeto](#estrutura-do-projeto)
- [Como Executar](#como-executar)
- [Casos de Teste](#casos-de-teste)
- [Cobertura de Código](#cobertura-de-código)
- [Equipe](#equipe)

## Sobre o Projeto

O **Validador de CPF** é um sistema simples que verifica a validade de números de CPF brasileiros seguindo o algoritmo oficial da Receita Federal. O projeto foi desenvolvido como um kata para demonstrar a aplicação prática de três técnicas fundamentais de teste de software.

### Funcionalidades

- Validação de CPF com ou sem formatação
- Remoção automática de caracteres de formatação (pontos e traços)
- Detecção de sequências repetidas conhecidas (111.111.111-11, etc.)
- Validação dos dígitos verificadores
- Formatação de CPF no padrão XXX.XXX.XXX-XX

## Técnicas de Teste

Este projeto implementa três técnicas de teste de caixa-preta:

### 1. Particionamento de Equivalência

Divide o domínio de entrada em classes onde todos os elementos devem ser tratados de forma similar.

**Classes identificadas:**

- CPFs válidos (com e sem formatação)
- Sequências repetidas
- Dígitos verificadores incorretos
- Tamanho incorreto
- Caracteres não numéricos
- Valores nulos ou vazios

### 2. Análise de Valor-Limite (BVA)

Testa valores nos limites e adjacentes aos limites das partições.

**Limites testados:**

- Tamanho: 10, 11, 12 dígitos
- Dígitos verificadores: correto, correto±1
- Valores extremos: CPFs com dígitos 0 e 9
- Transições de formatação

### 3. Tabela de Decisão

Mapeia combinações de condições e seus resultados esperados.

**Condições avaliadas:**

- C1: Tamanho = 11 dígitos?
- C2: Apenas números?
- C3: Não é sequência repetida?
- C4: Primeiro dígito verificador correto?
- C5: Segundo dígito verificador correto?

## Estrutura do Projeto

```
cpf-validator/
├── pom.xml                          # Configuração Maven
├── README.md                        # Este arquivo
├── tests.md                         # Documentação detalhada dos casos de teste
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/
│   │           └── seugrupo/
│   │               └── CpfValidator.java
│   └── test/
│       └── java/
│           └── com/
│               └── seugrupo/
│                   ├── CpfValidatorEquivalenceTest.java
│                   ├── CpfValidatorBoundaryTest.java
│                   └── CpfValidatorDecisionTableTest.java
└── target/                          # Gerado após build
    ├── classes/                     # Classes compiladas
    ├── test-classes/                # Testes compilados
    └── site/
        └── jacoco/
            └── index.html           # Relatório de cobertura
```

## Como Executar

### Pré-requisitos

- **Java JDK 21+** ([Download](https://www.oracle.com/java/technologies/downloads/))
- **Maven 3.6+** ([Download](https://maven.apache.org/download.cgi))
- **Git** ([Download](https://git-scm.com/))

### Clone o Repositório

```bash
git clone https://github.com/NicholasAstor/CPF-Validator.git
cd cpf-validator
```

### Compilar o Projeto

```bash
mvn clean compile
```

### Executar Todos os Testes

```bash
mvn test
```

**Saída esperada:**

```
[INFO] Tests run: 40+, Failures: 0, Errors: 0, Skipped: 0
[INFO] BUILD SUCCESS
```

### Executar Testes Específicos

```bash
# Apenas Particionamento de Equivalência
mvn test -Dtest=CpfValidatorEquivalenceTest

# Apenas Análise de Valor-Limite
mvn test -Dtest=CpfValidatorBoundaryTest

# Apenas Tabela de Decisão
mvn test -Dtest=CpfValidatorDecisionTableTest
```

### Gerar Relatório de Cobertura

```bash
mvn clean test jacoco:report
```

O relatório HTML será gerado em:

```
target/site/jacoco/index.html
```

Abra no navegador:

```bash
# Linux/Mac
open target/site/jacoco/index.html

# Windows
start target/site/jacoco/index.html
```

Imagem do relatório:

![Imagem relatório Jacoco](assets/images/image.png)

### Gerar JAR Executável

```bash
mvn clean package
```

O JAR será criado em:

```
target/cpf-validator-1.0.0.jar
```

## Casos de Teste

O projeto implementa **40+ casos de teste** distribuídos em 3 classes:

### Resumo por Técnica

| Técnica                             | Classe de Teste                 | Casos | Descrição                               |
| ----------------------------------- | ------------------------------- | ----- | --------------------------------------- |
| **Particionamento de Equivalência** | `CpfValidatorEquivalenceTest`   | 15+   | Divide entradas em classes equivalentes |
| **Análise de Valor-Limite**         | `CpfValidatorBoundaryTest`      | 15+   | Testa valores nos limites das partições |
| **Tabela de Decisão**               | `CpfValidatorDecisionTableTest` | 11+   | Mapeia combinações de condições         |

## Cobertura de Código

### Visualização da Cobertura

Após executar `mvn test jacoco:report`, você verá:

```
target/site/jacoco/index.html
├── Resumo geral do projeto
├── Cobertura por pacote
├── Cobertura por classe
└── Linhas cobertas/não cobertas (código-fonte colorido)
```

## Exemplos de Uso

### Uso Básico do Validador

```java
import com.cpf.CpfValidator;

public class Main {
    public static void main(String[] args) {
        CpfValidator validator = new CpfValidator();

        // Validar CPF sem formatação
        boolean valido1 = validator.isValid("52998224725");
        System.out.println(valido1); // true

        // Validar CPF com formatação
        boolean valido2 = validator.isValid("529.982.247-25");
        System.out.println(valido2); // true

        // CPF inválido
        boolean valido3 = validator.isValid("11111111111");
        System.out.println(valido3); // false

        // Formatar CPF
        String formatado = validator.formata("52998224725");
        System.out.println(formatado); // 529.982.247-25
    }
}
```

### Exemplos de Testes

```java
@Test
@DisplayName("CPF válido deve retornar true")
void testCpfValido() {
    CpfValidator validator = new CpfValidator();
    assertTrue(validator.isValid("52998224725"));
}

@ParameterizedTest
@ValueSource(strings = {"00000000000", "11111111111", "99999999999"})
@DisplayName("Sequências repetidas devem retornar false")
void testSequenciasRepetidas(String cpf) {
    CpfValidator validator = new CpfValidator();
    assertFalse(validator.isValid(cpf));
}
```

### Entregáveis

1. **Repositório GitHub** - Código completo com testes
2. **Documentação** ([tests.md](tests.md)) - Casos de teste rastreáveis

## Referências Técnicas

### Algoritmo de Validação de CPF

O validador implementa o algoritmo oficial da Receita Federal:

1. Remove formatação (pontos e traços)
2. Verifica se tem 11 dígitos
3. Rejeita sequências repetidas (000.000.000-00 a 999.999.999-99)
4. Calcula e valida o primeiro dígito verificador
5. Calcula e valida o segundo dígito verificador

**Cálculo dos Dígitos Verificadores:**

```
Primeiro dígito:
- Multiplica os 9 primeiros dígitos por 10, 9, 8, ..., 2
- Soma os resultados
- Resto da divisão por 11
- Se resto < 2, dígito = 0, senão dígito = 11 - resto

Segundo dígito:
- Multiplica os 10 primeiros dígitos por 11, 10, 9, ..., 2
- Soma os resultados
- Resto da divisão por 11
- Se resto < 2, dígito = 0, senão dígito = 11 - resto
```

### Literatura Recomendada

1. **Myers, G. J., Sandler, C., & Badgett, T.** (2011). _The Art of Software Testing_. John Wiley & Sons.
2. **Jorgensen, P. C.** (2013). _Software Testing: A Craftsman's Approach_. CRC Press.
3. **Copeland, L.** (2004). _A Practitioner's Guide to Software Test Design_. Artech House.
4. **Mosley, D. J., & Posey, B. A.** (2002). _Just Enough Software Test Automation_. Prentice Hall.

### Frameworks e Ferramentas

- **[JUnit 5](https://junit.org/junit5/)** - Framework de testes
- **[JaCoCo](https://www.jacoco.org/)** - Cobertura de código
- **[Maven](https://maven.apache.org/)** - Build e gerenciamento de dependências

## Equipe

- **[Nicholas Ástor Barbosa Navarro]** - 23102603 - nicholas.barbosa@edu.pucrs.br

## Links Úteis

- **Repositório GitHub**: [https://github.com/NicholasAstor/CPF-Validator.git](https://github.com/NicholasAstor/CPF-Validator.git)
- **Documentação JUnit 5**: [https://junit.org/junit5/docs/current/user-guide/](https://junit.org/junit5/docs/current/user-guide/)
- **JaCoCo Maven Plugin**: [https://www.jacoco.org/jacoco/trunk/doc/maven.html](https://www.jacoco.org/jacoco/trunk/doc/maven.html)
- **Receita Federeal**: [https://www.receita.fazenda.gov.br/](https://www.receita.fazenda.gov.br/)

---

_Última atualização: Outubro 2025_

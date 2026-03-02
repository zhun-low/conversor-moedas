# Conversor de Moedas - Java 17

Projeto desenvolvido como desafio de curso para criar um conversor de moedas usando a API ExchangeRate-API.

## ETAPA 1: Estrutura do Projeto + Consumo da API ✅

### O que foi implementado:

- ✅ Estrutura organizada em classes separadas
- ✅ Consumo da API ExchangeRate-API usando HttpClient (java.net.http)
- ✅ Retorno da resposta como String (JSON bruto)
- ✅ Tratamento de erros HTTP (verificação do status code 200)
- ✅ Código comentado e organizado

---

## ETAPA 2: Análise do JSON + Filtro de Moedas com Gson ✅

### O que foi implementado:

- ✅ Integração da biblioteca Gson 2.10.1
- ✅ Parsing do JSON usando JsonParser e JsonObject
- ✅ Extração dos campos: base_code, target_code, conversion_rate
- ✅ Classe modelo ExchangeResponse
- ✅ Filtro de moedas específicas (ARS, BOB, BRL, CLP, COP, USD)
- ✅ Validação de moedas antes da requisição
- ✅ Tratamento de erros de JSON (campos ausentes, valores nulos)
- ✅ Métodos que retornam taxa de conversão (double)

### Classes Adicionadas:

**ExchangeResponse.java**
- Modelo que representa a resposta da API
- Encapsula: result, baseCode, targetCode, conversionRate, timeLastUpdate
- Método isSuccessful() para validar status
- toString() formatado para debug

**ExchangeJsonParser.java**
- Responsável pelo parsing do JSON usando Gson
- Método parse() retorna ExchangeResponse completo
- Método extractConversionRate() retorna apenas a taxa
- Validação segura de campos (existência e nulidade)
- Métodos privados extractString() e extractDouble()

**CurrencyFilter.java**
- Define moedas permitidas: ARS, BOB, BRL, CLP, COP, USD
- Método isAllowed() verifica se uma moeda é válida
- Método validate() valida par de moedas
- Método getAllowedCurrenciesString() lista moedas aceitas

---

## ETAPA 3: Conversão Final + Menu Interativo + Integração ✅

### O que foi implementado:

- ✅ Menu interativo via console com Scanner
- ✅ Loop de repetição até o usuário escolher sair
- ✅ 6 opções fixas de conversão:
  1. USD → BRL (Dólar para Real)
  2. BRL → USD (Real para Dólar)
  3. ARS → USD (Peso Argentino para Dólar)
  4. USD → COP (Dólar para Peso Colombiano)
  5. CLP → BRL (Peso Chileno para Real)
  6. BOB → USD (Boliviano para Dólar)
  7. Sair
- ✅ Solicitação de valor a converter
- ✅ Cálculo de conversão (valor × taxa)
- ✅ Formatação de resultado com 2 casas decimais
- ✅ Tratamento completo de exceções
- ✅ Validação de entradas (números negativos, opções inválidas)
- ✅ Mensagens claras e formatadas
- ✅ Código modular e organizado

### Classes Adicionadas:

**MenuInterativo.java**
- Gerencia o menu e interação com usuário
- Exibe menu formatado com opções
- Lê opções e valores do usuário
- Coordena o fluxo de conversão
- Trata erros de entrada
- Loop principal até sair

**CurrencyConverter.java**
- Realiza cálculo de conversão
- Valida valores (não negativos)
- Formata valores monetários (2 casas decimais)
- Cria mensagens formatadas de resultado
- Métodos utilitários estáticos

**Melhorias em Main.java**
- Suporta modo interativo (padrão)
- Suporta modo de testes (--test)
- Testes incluem conversão com valor
- Mantém compatibilidade com ETAPA 2

---

## 📊 Resumo Completo do Projeto

### Todas as Etapas Implementadas:

✅ **ETAPA 1**: Estrutura + Consumo da API  
✅ **ETAPA 2**: Parsing JSON + Filtro de Moedas  
✅ **ETAPA 3**: Menu Interativo + Conversão Final  

### Total de Classes: 7

1. **Main.java** - Ponto de entrada (interativo ou testes)
2. **MenuInterativo.java** - Menu e interação com usuário
3. **CurrencyService.java** - Comunicação HTTP com API
4. **CurrencyConverter.java** - Cálculos e formatação
5. **ExchangeResponse.java** - Modelo de dados
6. **ExchangeJsonParser.java** - Parsing JSON
7. **CurrencyFilter.java** - Validação de moedas

---

### Melhorias em CurrencyService.java**
- Novo método getConversionRate() retorna double
- Novo método getExchangeInfo() retorna ExchangeResponse
- Integração com CurrencyFilter e ExchangeJsonParser


### Arquitetura:

```
src/
├── Main.java                  # Classe principal - modo interativo ou testes
├── MenuInterativo.java        # Menu e interação com usuário
├── CurrencyService.java       # Serviço de comunicação com a API
├── CurrencyConverter.java     # Cálculos e formatação de conversão
├── ExchangeResponse.java      # Modelo de dados da resposta
├── ExchangeJsonParser.java    # Parser JSON usando Gson
└── CurrencyFilter.java        # Filtro e validação de moedas

lib/
└── gson-2.10.1.jar           # Biblioteca Gson
```

### Responsabilidades das Classes:

**Main.java**
- Ponto de entrada da aplicação
- Realiza testes das funcionalidades implementadas
- Demonstra uso do parsing JSON e validação de moedas
- Trata exceções

**CurrencyService.java**
- Encapsula toda a lógica de comunicação com a API
- Constrói a URL completa da requisição
- Cria e configura o HttpClient
- Envia requisições HTTP GET
- Valida o status code da resposta
- Integra com CurrencyFilter e ExchangeJsonParser
- Oferece métodos que retornam String, double ou ExchangeResponse

**ExchangeResponse.java**
- Classe modelo (POJO) que representa a resposta da API
- Encapsula os dados: result, baseCode, targetCode, conversionRate, timeLastUpdate
- Fornece getters para acesso aos dados
- Método isSuccessful() para validar o status da resposta

**ExchangeJsonParser.java**
- Responsável pelo parsing do JSON usando Gson
- Converte String JSON em objetos Java
- Valida existência e nulidade de campos
- Extrai campos de forma segura (evita NullPointerException)
- Oferece métodos para parsing completo ou extração específica

**CurrencyFilter.java**
- Define as moedas permitidas pelo sistema
- Valida se uma moeda está na lista aceita
- Lança exceções descritivas para moedas inválidas
- Fornece lista de moedas aceitas para exibição

### API Utilizada:

**Base URL:** `https://v6.exchangerate-api.com/v6/af8fb6766f2b0e234f32abaf/pair/`

**Exemplo de requisição:** `https://v6.exchangerate-api.com/v6/af8fb6766f2b0e234f32abaf/pair/USD/BRL`

**Resposta (exemplo):**
```json
{
  "result": "success",
  "documentation": "https://www.exchangerate-api.com/docs",
  "terms_of_use": "https://www.exchangerate-api.com/terms",
  "time_last_update_unix": 1770768001,
  "time_last_update_utc": "Wed, 11 Feb 2026 00:00:01 +0000",
  "time_next_update_unix": 1770854401,
  "time_next_update_utc": "Thu, 12 Feb 2026 00:00:01 +0000",
  "base_code": "USD",
  "target_code": "BRL",
  "conversion_rate": 5.1987
}
```

### Como executar:

1. **Compilar:**
   ```bash
   cd src
   javac -cp .:../lib/gson-2.10.1.jar *.java
   ```
   Ou use o script:
   ```bash
   ./compile.fish
   ```

2. **Executar (Modo Interativo - Menu):**
   ```bash
   cd src
   java -cp .:../lib/gson-2.10.1.jar Main
   ```
   Ou use o script:
   ```bash
   ./run.fish
   ```

3. **Executar (Modo de Testes):**
   ```bash
   cd src
   java -cp .:../lib/gson-2.10.1.jar Main --test
   ```

**Nota:** A biblioteca Gson já está incluída no diretório `lib/`.

### Requisitos:

- Java 17 ou superior
- Conexão com a internet
- Biblioteca Gson 2.10.1 (incluída em `lib/gson-2.10.1.jar`)

### Status do Projeto:

- [x] Parsing do JSON (usando biblioteca Gson ou Jackson)
- [x] Filtro de moedas específicas
- [x] Menu interativo para o usuário
- [x] Lógica de conversão de moedas
- [x] Suporte a múltiplos pares de moedas (6 opções)
- [x] Formatação de valores monetários
- [x] Tratamento completo de erros
- [x] Validação de entradas do usuário

### 🎉 Projeto Completo e Funcional!

O conversor de moedas está totalmente implementado com todas as funcionalidades solicitadas no desafio.



# conversor-moedas-aluraONE
# conversor-moedas-aluraONE

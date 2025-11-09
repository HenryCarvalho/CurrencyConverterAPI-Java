# 🪙 Conversor de Moedas (Java)

![Status do Projeto](https://img.shields.io/badge/status-concluído-brightgreen)

## 📝 Descrição

Este é um projeto de um **Conversor de Moedas** interativo, executado via console. A aplicação foi desenvolvida em Java 17 como um desafio prático para solidificar conceitos de Programação Orientada a Objetos, consumo de APIs e manipulação de dados JSON.

O programa se conecta à **ExchangeRate-API** para buscar as cotações mais recentes em tempo real (tendo o Dólar Americano - USD como base) e, em seguida, apresenta um menu que permite ao usuário realizar conversões entre diversas moedas.

## ✨ Funcionalidades

-   [x] **Menu Interativo:** Interface de usuário via console para fácil utilização.
-   [x] **Cotações em Tempo Real:** Consumo da [ExchangeRate-API](https://www.exchangerate-api.com/) para garantir valores de conversão atualizados.
-   [x] **Múltiplas Moedas:** Oferece 6 opções de conversão pré-definidas:
    1.  Dólar (USD) ➡️ Peso Argentino (ARS)
    2.  Peso Argentino (ARS) ➡️ Dólar (USD)
    3.  Dólar (USD) ➡️ Real Brasileiro (BRL)
    4.  Real Brasileiro (BRL) ➡️ Dólar (USD)
    5.  Dólar (USD) ➡️ Peso Colombiano (COP)
    6.  Peso Colombiano (COP) ➡️ Dólar (USD)
-   [x] **Parsing de JSON:** Utilização da biblioteca **GSON** para desserializar a resposta da API de forma eficiente.
-   [x] **Código Estruturado:** O projeto segue princípios de separação de responsabilidades (services, models, utils).

## 🛠️ Tecnologias Utilizadas

* **Java 17:** Versão do Java utilizada para o desenvolvimento.
* **Java HttpClient:** Biblioteca nativa do Java (desde o 11) para realizar as requisições HTTP.
* **GSON (Google):** Biblioteca para converter objetos Java para JSON e vice-versa.
* **ExchangeRate-API:** API gratuita para obtenção das cotações de câmbio.

## 🚀 Como Executar

Para rodar este projeto localmente, siga os passos abaixo:

1.  **Clone o repositório:**
    ```bash
    git clone https://github.com/HenryCarvalho/CurrencyConverterAPI-Java.git
    ```

2.  **Obtenha sua Chave de API:**
    * É necessário ter uma chave de acesso (API Key) da ExchangeRate-API.
    * Crie uma conta gratuita no site [ExchangeRate-API](https://www.exchangerate-api.com/) para obter sua chave.

3.  **Configure a API Key:**
    * Abra o arquivo `src/main/Main.java`.
    * Localize a linha:
        ```java
        String apiKey = "SUA_CHAVE_API_VEM_AQUI";
        ```
    * Substitua `"SUA_CHAVE_API_VEM_AQUI"` pela sua chave de API pessoal.

4.  **Compile e Execute:**
    * Se você estiver usando uma IDE (como IntelliJ ou Eclipse), apenas importe o projeto (se for Maven/Gradle) e execute a classe `main.Main.java`.
    * Se estiver compilando manualmente (e tiver o GSON .jar no classpath), você pode usar:
        ```bash
        # (Exemplo de compilação manual, ajuste o classpath para incluir o GSON)
        javac -cp ".:/caminho/para/gson.jar" src/main/Main.java src/service/CurrencyService.java ...
        java -cp ".:/caminho/para/gson.jar" main.Main
        ```

## 📋 Exemplo de Uso

Ao iniciar a aplicação, o programa buscará as cotações e exibirá o menu principal:
Buscando cotações de moedas... Cotações carregadas com sucesso!

*************************************************

              Seja bem-vindo(a).
       CONVERSOR DE MOEDAS - CurrencyApp       

*************************************************

1) Dólar (USD) --> Peso argentino (ARS)
2) Peso argentino (ARS) --> Dólar (USD)
3) Dólar (USD) --> Real brasileiro (BRL)
4) Real brasileiro (BRL) --> Dólar (USD)
5) Dólar (USD) --> Peso colombiano (COP)
6) Peso colombiano (COP) --> Dólar (USD)
7) Sair

**Escolha uma opção válida:**

*************************************************

Ao escolher uma opção e inserir o valor, o resultado é exibido:

Escolha uma opção válida: 3 

Digite o valor que deseja converter: 150

=== Resultado === Valor 150.00 [USD] equivale a 817.50 [BRL]

## 📁 Estrutura do Projeto

O código-fonte está organizado da seguinte maneira, visando a separação de responsabilidades:

src/

├── main/

│   └── Main.java              - Ponto de entrada da aplicação e interface do console.

├── model/

│   └── ExchangeRate.java      - Record (DTO) para mapear a resposta JSON da API.

├── service/

│   └── CurrencyService.java   - Contém a lógica de negócio, chamada HTTP e cálculo da conversão.

└── util/

└── JsonParser.java        - Classe utilitária responsável por usar o GSON para desserializar o JSON.

## 👨‍💻 Autor

Desenvolvido por **Henrique Carvalho**.

[Henrique Carvalho](https://github.com/HenryCarvalho)

---
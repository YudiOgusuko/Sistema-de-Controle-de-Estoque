# 📦 Sistema de Controle de Estoque

![Java](https://img.shields.io/badge/Java-17+-orange?style=flat-square&logo=java)
![Status](https://img.shields.io/badge/Status-Concluído-green?style=flat-square)
![Gson](https://img.shields.io/badge/Gson-2.10.1-blue?style=flat-square)

Sistema de controle de estoque desenvolvido em Java puro, com persistência de dados em JSON. Permite cadastrar produtos, registrar entradas e saídas de mercadoria, acompanhar o histórico de movimentações e gerar relatórios sobre o estado atual do estoque.

---

## 🎯 Objetivo

Aprofundar a aplicação prática dos fundamentos de Java através de um sistema com regras de negócio mais elaboradas — como validação de saldo em estoque, histórico de eventos e relatórios agregados — consolidando conceitos de orientação a objetos, Streams, Optional, Enums, tratamento de exceções e manipulação de arquivos em um projeto com estrutura próxima ao que é utilizado no mercado.

---

## ✨ Funcionalidades

### 📋 Gestão de Produtos
- Cadastro de produtos com código único, nome, categoria, preço unitário, quantidade em estoque e estoque mínimo
- Busca por código (exato), por nome (busca parcial) ou por categoria
- Listagem completa do acervo de produtos
- Alerta automático de produtos com estoque abaixo do mínimo configurado

### 🔄 Movimentações de Estoque
- Registro de **entradas** com atualização automática da quantidade em estoque
- Registro de **saídas** com validação de saldo disponível — o sistema impede saídas maiores que o estoque atual
- Validação de quantidade: nenhuma movimentação com valor zero ou negativo é aceita
- Registro de motivo para cada movimentação (compra, venda, devolução, perda, etc.)
- Data e hora registradas automaticamente em cada movimentação

### 📊 Relatórios
- Histórico completo de movimentações de um produto específico
- Valor total do estoque em reais (preço × quantidade de cada produto, somados)
- Produtos mais movimentados — ordenados pelo número de registros de entrada e saída

### 💾 Persistência
- Todos os dados são salvos automaticamente em arquivos `.json`
- Os dados são carregados ao iniciar o sistema, sem perda entre sessões

---

## 🏗️ Arquitetura do Projeto

```
src/
└── estoque/
    ├── dados/                  # Arquivos JSON com os dados persistidos
    │   ├── produtos.json
    │   └── movimentacoes.json
    │
    ├── enums/                  # Enumerações do domínio
    │   └── TipoMovimentacao.java   # ENTRADA | SAIDA
    │
    ├── exception/              # Exceções personalizadas do sistema
    │   ├── EstoqueInsuficienteException.java
    │   ├── ProdutoJaCadastradoException.java
    │   ├── ProdutoNaoEncontradoException.java
    │   └── QuantidadeInvalidaException.java
    │
    ├── model/                  # Entidades do sistema
    │   ├── Produto.java
    │   └── Movimentacao.java
    │
    ├── repository/             # Acesso e persistência dos dados
    │   ├── ProdutoRepository.java
    │   └── MovimentacaoRepository.java
    │
    ├── service/                # Regras de negócio
    │   ├── ProdutoService.java
    │   └── MovimentacaoService.java
    │
    ├── util/                   # Utilitários de suporte
    │   ├── GsonUtil.java           # Configuração do Gson com suporte a LocalDateTime
    │   └── ArquivoJson.java        # Leitura e escrita genérica de arquivos JSON
    │
    └── Main.java               # Ponto de entrada — menu interativo do sistema
```

---

## 🛠️ Tecnologias e Conceitos Utilizados

- **Java 17+**
- **Orientação a Objetos** — encapsulamento, separação de responsabilidades entre model, repository e service
- **Streams API e Lambdas** — filtragem, ordenação, agrupamento e agregação de dados
- **Optional** — tratamento seguro de buscas que podem não retornar resultado
- **Enums** — controle de tipos válidos de movimentação (`ENTRADA` / `SAIDA`)
- **Tratamento de Exceções** — exceções personalizadas por situação de negócio, incluindo validação de saldo
- **Gson** — serialização e desserialização de objetos Java para JSON
- **Java Time API** — `LocalDateTime` para registro preciso de data e hora das movimentações
- **Generics** — utilitários de leitura e escrita JSON reutilizáveis para qualquer tipo de entidade

---

## 🚀 Como Executar

**Pré-requisitos:** Java 17+ instalado e Gson no classpath do projeto.

```bash
# Clone o repositório
git clone https://github.com/seu-usuario/Sistema_de_Controle_de_Estoque.git

# Abra no IntelliJ IDEA e execute a classe Main.java
```

> Os arquivos JSON são criados automaticamente na pasta `dados/` na primeira execução.

---

## 📌 Sobre o Projeto

Segundo projeto de portfólio desenvolvido de forma independente durante o primeiro semestre de graduação. Construído após o [Sistema de Gestão de Biblioteca](https://github.com/seu-usuario/Sistema_de_Gestao_de_Biblioteca), com foco em aprofundar regras de negócio mais elaboradas — como controle de saldo, histórico de eventos e relatórios agregados — antes de avançar para banco de dados relacional e Spring Boot.

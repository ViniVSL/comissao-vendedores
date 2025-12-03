# 💰 Calculadora de Comissão de Vendas

Este projeto em Java/Maven tem como objetivo calcular a comissão total devida a cada vendedor com base em um conjunto de dados de vendas no formato JSON, aplicando regras de comissionamento escalonadas.

## ⚙️ Regras de Comissionamento

O cálculo da comissão para cada venda segue as seguintes regras de negócio:

| Valor da Venda | Taxa de Comissão |
| :--- | :--- |
| **Abaixo de R$ 100,00** | 0% (Não gera comissão) |
| **Entre R$ 100,00 e R$ 499,99** | 1% |
| **A partir de R$ 500,00** | 5% |

---

## 🛠️ Tecnologias Utilizadas

O projeto foi desenvolvido em Java e utiliza o Maven como ferramenta de gerenciamento de dependências e construção.

* **Linguagem:** Java (JDK 17+)
* **Gerenciador de Dependências:** Apache Maven
* **Dependências:**
    * `org.json`: Utilizada para fazer o parse (leitura) dos dados de vendas no formato JSON.

## 🚀 Como Executar o Projeto

Para rodar este projeto, você precisa ter o **JDK 17+** e o **Maven** instalados.

---

## 🤝 Contribuição
Sinta-se à vontade para sugerir melhorias, como mover o JSON para um arquivo externo ou implementar testes unitários.

---

## Autor: Vinícius Santana Lima / https://github.com/ViniVSL / www.linkedin.com/in/vinivsl-dev

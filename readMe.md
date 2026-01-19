# Java Pig Latin Translator

Este projeto implementa um tradutor no estilo **Pig Latin**, desenvolvido em **Java 21**, como exercício de lógica, manipulação de strings e testes automatizados.

O objetivo foi resolver um desafio técnico comum em processos seletivos, aplicando boas práticas de código limpo, clareza de regras e validação por testes.

---

## 🧠 Regras de Tradução

A tradução segue as seguintes regras:

1. Caso a entrada seja vazia ou nula, nenhuma tradução é realizada.
2. A pontuação original da palavra é preservada.
3. Letras maiúsculas são mantidas após a tradução.
4. A letra **`y` é considerada vogal**.
5. Se a palavra **não contiver consoantes**, a tradução adiciona `yay` ao final.
6. Caso contrário, as consoantes iniciais são movidas para o final da palavra, seguidas de `ay`.

### Exemplos

| Entrada | Saída |
|------|------|
| `stop` | `topsay` |
| `food` | `oodfay` |
| `apple` | `appleyay` |
| `Stop!` | `Topsay!` |

---

## 🛠 Tecnologias Utilizadas

- Java 21
- Maven
- JUnit 5

---

## 🧪 Testes

O projeto possui testes unitários cobrindo:
- Palavras vazias
- Palavras com apenas vogais
- Preservação de capitalização
- Preservação de pontuação
- Regras especiais do Pig Latin

## Aprendizados

- Melhoria de pensamento lógico baseado em regras de negócio do problema/sistema.
- Melhor dominio do StringBuilder e manipulação de strings.
- Aprendizado em Testes em Java com JUnit, garantindo integridade do sistemas e ganho de tempo em relação a testes manuais.
- Melhoria em lógica de programação com Java.
- Como transformar um feedback negativo em oportunidade de aprendizado e evolução técnica.

## Screenshots
![img.png](img.png)
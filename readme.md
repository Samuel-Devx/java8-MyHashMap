# CustomHashMap

Implementação de uma estrutura de dados baseada no funcionamento de um HashMap, desenvolvida em Java 8, utilizando conceitos de hashing, generics e listas encadeadas.

O objetivo do projeto é compreender na prática como uma estrutura de chave e valor funciona internamente, implementando suas principais operações sem utilizar a implementação pronta `java.util.HashMap`.

## Objetivos

- Compreender o funcionamento de tabelas hash.
- Trabalhar com os métodos `hashCode()` e `equals()`.
- Implementar tratamento de colisões.
- Aplicar listas encadeadas.
- Utilizar Generics para permitir diferentes tipos de chaves e valores.
- Desenvolver testes unitários para validar o comportamento da estrutura.

## Funcionalidades

| Método | Descrição |
|---|---|
| `put(K key, V value)` | Insere uma associação ou atualiza um valor existente. |
| `get(K key)` | Recupera o valor associado a uma chave. |
| `remove(K key)` | Remove uma associação existente. |
| `size()` | Retorna a quantidade de associações armazenadas. |
| `isEmpty()` | Verifica se a estrutura está vazia. |

## Estrutura e funcionamento

A implementação utiliza um array de buckets, inicialmente com capacidade para 12 posições.

Cada posição pode armazenar o início de uma lista encadeada de nós (`Node`), permitindo tratar colisões quando diferentes chaves são direcionadas ao mesmo índice.

O índice é calculado utilizando:

```java
Math.floorMod(key.hashCode(), buckets.length);
```

O uso de `Math.floorMod()` permite obter um índice válido mesmo quando o resultado de `hashCode()` é negativo.

### Tratamento de colisões

O projeto utiliza o método de encadeamento separado (*Separate Chaining*).

Quando duas ou mais chaves são direcionadas ao mesmo bucket, os elementos são armazenados em uma lista encadeada.

A comparação entre chaves utiliza `equals()`, enquanto `hashCode()` participa do cálculo do índice.

## Tecnologias utilizadas

- Java 8
- Maven
- JUnit 5

## Testes

O projeto utiliza JUnit 5 para validar as operações implementadas.

Os cenários de teste incluem:

- Inserção e recuperação de elementos.
- Atualização de valores.
- Busca por chaves inexistentes.
- Tratamento de colisões.
- Remoção de elementos.
- Integridade da lista encadeada após remoções.
- Controle da quantidade de elementos.
- Verificação de estrutura vazia.

Para executar os testes:

```bash
mvn clean test
```

## Estrutura do projeto

```text
custom-hashmap/
├── src/
│   ├── main/
│   │   └── java/
│   │       └── br/
│   │           └── samukadev/
│   │               └── customhashmap/
│   │                   ├── MyHashMap.java
│   │                   └── Node.java
│   └── test/
│       └── java/
│           └── br/
│               └── samukadev/
│                   └── customhashmap/
│                       └── MyHashMapTest.java
├── pom.xml
└── README.md
```

## Limitações atuais

Esta versão possui capacidade inicial fixa de 12 buckets e ainda não implementa redimensionamento automático (*resize*).

O tratamento de chaves nulas também não está implementado.

## Próximas melhorias

- Implementar redimensionamento automático da tabela.
- Aplicar fator de carga (*load factor*).
- Melhorar o tratamento de entradas nulas.
- Ampliar a cobertura dos testes unitários.

## Autor

Samuel Duarte

Projeto desenvolvido com foco em aprendizado de estruturas de dados, orientação a objetos e implementação de coleções em Java.

# Projeto Exemplo - Padrão Command

## Sobre

Este projeto demonstra a implementação do padrão de projeto Command utilizando Java.

O cenário utilizado foi um controle remoto que consegue executar comandos em uma televisão.

---

## Conceitos do padrão Command

O padrão Command encapsula uma ação dentro de um objeto.

Isso permite:

- Desacoplamento entre quem executa e quem recebe a ação;
- Facilidade para adicionar novos comandos;
- Possibilidade de implementar fila, histórico, undo/redo e automações.

---

## Estrutura do projeto

- `Command` → Interface base dos comandos;
- `Concrete Commands` → Implementações dos comandos;
- `Receiver` → Classe que realmente executa as ações;
- `Invoker` → Responsável por disparar os comandos;
- `Client` → Configura tudo.

---

## Exemplo de saída
```text
Televisão ligada.
Volume aumentado para: 11
Televisão desligada.
```
---

## Como executar

### Compilar

```bash
mvn clean install
# Lab 1 POO — Logística e Roteamento

Sistema legado de gerenciamento de frota, cargas e roteamento de entregas.

## Como compilar e executar

```bash
cd src
javac *.java
java Main
```

## Estrutura

| Classe | Responsabilidade declarada |
|--------|---------------------------|
| `SistemaLogistica` | Gerenciador central de logística |
| `Caminhao` | Dados e estado de um caminhão |
| `Carga` | Dados e estado de uma carga |
| `Entrega` | Dados de uma entrega registrada |
| `Main` | Ponto de entrada e demonstração |

## Problemas conhecidos a investigar

O sistema apresenta comportamentos inconsistentes que devem ser identificados e corrigidos pela equipe.

Analise o código com atenção antes de propor qualquer refatoração.

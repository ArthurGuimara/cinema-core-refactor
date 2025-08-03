# Refatoração para Reuso – Núcleo de Negócio (Cinema)

## Objetivo
Separar a **regra de negócio** do projeto desktop (Swing), aplicando **SOLID**, para reaproveitar no projeto web.

## Estrutura
- `domain/` – entidades do domínio: `Filme`, `Analise` (SRP).
- `repository/` – **interfaces** de persistência: `FilmeRepository`, `AnaliseRepository` (DIP).
- `repository/inmem/` – implementações **em memória** para teste.
- `validation/` – validadores: `FilmeValidator`, `AnaliseValidator` (SRP/OCP).
- `service/` – orquestração das regras: `FilmeService`, `AnaliseService` (SRP).
- `App.java` – testes rápidos no `main()`.

## Princípios SOLID aplicados
- **SRP (Responsabilidade Única):** cada classe com uma função clara (domínio, validação, repositório, serviço).
- **DIP (Inversão de Dependência):** serviços dependem de **interfaces** de repositório, facilitando trocar in-memory por JDBC/MySQL.
- **OCP (Aberto/Fechado):** validadores podem ser estendidos sem alterar os serviços.
- *(Opcional)* **ISP/LSP:** interfaces coesas por agregado; implementações respeitam contratos.

## Refatorações
- Extração da lógica de negócio para `service/` e `validation/` (evita *God Class* e *Feature Envy*).
- Introdução do padrão **Repository** para isolar persistência.
- Entidades do domínio sem dependências de UI (Swing/Web).

## Evidências
- Executar `App.main()` deve imprimir:
  - `Filmes cadastrados: 1`
  - `Análises do filme: 1`

## Próximos passos (projeto web)
- Criar camada web que consome **estas** classes (sem duplicar regra).
- Implementar repositórios MySQL/H2 implementando as interfaces existentes.

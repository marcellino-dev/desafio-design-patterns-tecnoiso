# Desafio Final - Design Patterns em Java

Projeto desenvolvido para o Desafio de Projeto do Bootcamp Santander + DIO,
inspirado no contexto real da empresa que trabalho atualmente Tecnoiso, empresa de calibração industrial.

## Padrões aplicados

- **Singleton**: `CatalogoEquipamentos` — garante uma única fonte de preços
  de equipamentos (manômetros, paquímetros, torquímetros).
- **Strategy**: `TipoCalibracao` — permite alternar entre calibração RBC
  (acreditada) e calibração interna sem alterar o restante do código.
- **Facade**: `OrcamentoFacade` — simplifica a geração de orçamento,
  escondendo a complexidade de buscar preço + aplicar estratégia.

## Tecnologias

- Java (puro, sem frameworks)
- IntelliJ IDEA
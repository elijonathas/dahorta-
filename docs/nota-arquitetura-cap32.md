# Nota de Arquitetura — DaHorta: Comanda Digital (Cap. 32)

## Contexto e Estilo Adotado
O backend do **DaHorta** é implantado como uma aplicação única (**monólito**), organizada internamente por responsabilidade técnica (**camadas**: apresentação, aplicação, domínio e infraestrutura) com evolução para **monólito modular** e **arquitetura hexagonal (portas e adaptadores)**.

## Atributos de Qualidade Priorizados
- **Manutenibilidade e testabilidade:** regras de negócio concentradas no domínio e isoladas de detalhes de transporte ou banco de dados.
- **Flexibilidade / intercambialidade (RNF-06):** portas de domínio (como repositórios e catálogos) permitem alternar implementações (memória, JDBC/MySQL, mock ou Firebase) sem alterar regras de negócio.
- **Responsividade (RNF-01):** fluxo de acompanhamento de pedidos pensado para feedback ágil aos papéis da operação.

## Decisões e Diretrizes
1. **Regra de dependência:** camadas externas e adaptadores apontam para o domínio/núcleo, nunca o inverso.
2. **Simplicidade pragmática:** iniciar como monólito estruturado e extrair módulos/serviços apenas quando houver dor real de escala ou equipe (evitando complexidade distribuída prematura).

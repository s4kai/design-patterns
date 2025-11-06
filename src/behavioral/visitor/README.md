# Visitor (Visitante)

## Descrição do Padrão
O Visitor permite definir novas operações sem alterar as classes dos elementos sobre os quais opera. Separa algoritmos da estrutura de objetos sobre a qual operam.

## Implementação na Pasta
Esta implementação demonstra processamento de diferentes tipos de documentos:

- **DocumentVisitor**: Interface que define operações para cada tipo de documento
- **CompressionVisitor, SecurityScanVisitor**: Visitantes concretos com operações específicas
- **Document**: Interface base para elementos que podem ser visitados
- **PDFDocument, WordDocument, ExcelDocument**: Elementos concretos que aceitam visitantes

### Fluxo de Execução
1. Cliente cria visitante específico (ex: CompressionVisitor)
2. Para cada documento, chama document.accept(visitor)
3. Documento chama o método específico do visitante (ex: visitor.visitPDF(this))
4. Visitante executa operação específica para aquele tipo de documento
5. Processo se repete para todos os documentos

## Relações com Outros Padrões

### Complementares
- **[Composite](../../structural/composite/)**: Visitor frequentemente usado para percorrer estruturas Composite
- **[Iterator](../iterator/)**: Para percorrer coleções de elementos visitáveis
- **[Command](../command/)**: Visitor pode usar Command para encapsular operações
- **[Strategy](../strategy/)**: Visitor pode usar Strategy para diferentes algoritmos

### Alternativos
- **[Strategy](../strategy/)**: Visitor adiciona operações vs. Strategy troca algoritmos
- **[Command](../command/)**: Visitor opera em estruturas vs. Command encapsula ações

## Prós e Contras

### Prós ✅
- **Extensibilidade**: Fácil adicionar novas operações sem modificar elementos
- **Separação de responsabilidades**: Operações ficam separadas da estrutura
- **Operações relacionadas**: Agrupa operações relacionadas em uma classe
- **Acesso a estado**: Visitante pode acumular estado durante traversal
- **Double dispatch**: Permite polimorfismo baseado em dois tipos

### Contras ❌
- **Dificuldade para novos elementos**: Adicionar novo tipo requer modificar todos os visitantes
- **Quebra de encapsulamento**: Elementos podem precisar expor estado interno
- **Complexidade**: Pode ser excessivo para hierarquias simples
- **Dependências circulares**: Visitante e elementos se conhecem mutuamente
- **Acoplamento**: Visitante fica acoplado à hierarquia de elementos

## Quando Usar
- Quando você precisa executar operações em objetos de uma hierarquia complexa
- Para adicionar operações sem modificar classes existentes
- Quando operações não são relacionadas à responsabilidade principal dos elementos
- Para implementar operações que atravessam estruturas de objetos
- Quando você tem hierarquia estável mas operações que mudam frequentemente
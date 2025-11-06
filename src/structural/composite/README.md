# Composite (Composto)

## Descrição do Padrão
O Composite permite compor objetos em estruturas de árvore para representar hierarquias parte-todo. Permite que clientes tratem objetos individuais e composições de objetos uniformemente.

## Implementação na Pasta
Esta implementação demonstra estrutura organizacional de empresa:

- **Employee**: Interface comum (Component) para funcionários individuais e equipes
- **Developer**: Folha (Leaf) que representa funcionário individual
- **Team**: Composto (Composite) que pode conter funcionários e outras equipes
- **Main**: Demonstra criação de hierarquia organizacional complexa

### Fluxo de Execução
1. Desenvolvedores individuais implementam interface Employee
2. Teams também implementam Employee e podem conter outros Employee
3. Cliente trata desenvolvedores e equipes uniformemente
4. Operações (showDetails, getSalary) são propagadas pela hierarquia
5. Teams agregam resultados de seus membros (soma salários, lista detalhes)

## Relações com Outros Padrões

### Complementares
- **[Iterator](../../behavioral/iterator/)**: Para percorrer estruturas Composite
- **[Visitor](../../behavioral/visitor/)**: Para executar operações em estruturas Composite
- **[Command](../../behavioral/command/)**: Comandos podem ser organizados em estrutura Composite
- **[Decorator](../decorator/)**: Ambos usam composição recursiva

### Alternativos
- **[Decorator](../decorator/)**: Composite agrega filhos vs. Decorator adiciona responsabilidades
- **[Chain of Responsibility](../../behavioral/chains/)**: Composite tem estrutura fixa vs. Chain é linear

## Prós e Contras

### Prós ✅
- **Uniformidade**: Trata objetos simples e complexos uniformemente
- **Flexibilidade**: Fácil adicionar novos tipos de componentes
- **Hierarquias complexas**: Suporta estruturas arbitrariamente complexas
- **Simplicidade do cliente**: Cliente não precisa distinguir tipos
- **Recursão natural**: Operações se propagam naturalmente pela árvore

### Contras ❌
- **Generalização excessiva**: Interface pode ficar muito genérica
- **Restrições de tipo**: Difícil restringir tipos de filhos
- **Complexidade**: Pode ser excessivo para hierarquias simples
- **Performance**: Navegação em árvores grandes pode ser custosa

## Quando Usar
- Para representar hierarquias parte-todo de objetos
- Quando você quer que clientes ignorem diferença entre objetos simples e compostos
- Para estruturas de árvore onde folhas e nós têm interface similar
- Quando estrutura pode ter profundidade arbitrária
- Para implementar sistemas de arquivos, interfaces gráficas, ou organizações
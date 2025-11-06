# State (Estado)

## Descrição do Padrão
O State permite que um objeto altere seu comportamento quando seu estado interno muda. O objeto parecerá ter mudado de classe, encapsulando comportamentos específicos de cada estado.

## Implementação na Pasta
Esta implementação demonstra um sistema de pedidos de delivery com diferentes estados:

- **OrderState**: Interface que define comportamentos para cada estado
- **PendingState, PreparingState, DeliveredState, CancelledState**: Estados concretos
- **Order**: Contexto que mantém referência ao estado atual
- **Main**: Demonstra transições entre estados

### Fluxo de Execução
1. Order inicia no estado PendingState
2. Cada chamada de processNext() ou cancel() delega para o estado atual
3. Estado atual decide se pode fazer a transição e para qual próximo estado
4. Order atualiza sua referência para o novo estado
5. Comportamento muda automaticamente conforme o estado

## Relações com Outros Padrões

### Complementares
- **[Strategy](../strategy/)**: State muda comportamento baseado no estado vs. algoritmo escolhido
- **[Command](../command/)**: Estados podem usar Command para executar ações
- **[Singleton](../../creational/singleton/)**: Estados podem ser implementados como Singleton
- **[Observer](../observer/)**: Para notificar mudanças de estado

### Alternativos
- **[Strategy](../strategy/)**: State tem transições automáticas vs. Strategy é escolha manual
- **[Chain of Responsibility](../chains/)**: State tem estado específico vs. cadeia de handlers

## Prós e Contras

### Prós ✅
- **Organização**: Comportamentos específicos ficam organizados por estado
- **Manutenibilidade**: Fácil adicionar novos estados e transições
- **Eliminação de condicionais**: Remove if/else complexos baseados em estado
- **Single Responsibility**: Cada estado tem responsabilidade específica
- **Transições explícitas**: Transições ficam claras e controladas

### Contras ❌
- **Complexidade**: Pode ser excessivo para máquinas de estado simples
- **Número de classes**: Cria muitas classes para cada estado
- **Overhead**: Indireção pode impactar performance
- **Compartilhamento**: Difícil compartilhar código entre estados

## Quando Usar
- Quando objeto tem comportamentos diferentes baseados no estado
- Para eliminar condicionais complexas baseadas em estado
- Quando estados têm transições bem definidas
- Para implementar máquinas de estado finitas
- Quando comportamento muda frequentemente baseado no estado interno
# Decorator (Decorador)

## Descrição do Padrão
O Decorator permite adicionar novos comportamentos a objetos dinamicamente, colocando-os dentro de wrappers especiais. Fornece alternativa flexível à herança para estender funcionalidade.

## Implementação na Pasta
Esta implementação demonstra sistema de notificações com múltiplos canais:

- **Notification**: Interface base para notificações
- **EmailNotification**: Implementação concreta básica (componente base)
- **NotificationDecorator**: Decorator abstrato que implementa interface
- **SMSDecorator, SlackDecorator**: Decorators concretos que adicionam funcionalidades

### Fluxo de Execução
1. Notificação básica é criada (EmailNotification)
2. Decorators são aplicados em camadas (SMS, Slack)
3. Cada decorator adiciona sua funcionalidade e chama o próximo
4. Resultado final combina todas as funcionalidades
5. Cliente pode compor diferentes combinações dinamicamente

## Relações com Outros Padrões

### Complementares
- **[Composite](../composite/)**: Decorator pode decorar objetos Composite
- **[Strategy](../../behavioral/strategy/)**: Decorator adiciona comportamento vs. Strategy troca algoritmo
- **[Chain of Responsibility](../../behavioral/chains/)**: Ambos podem formar cadeias de processamento
- **[Adapter](../adapter/)**: Decorator mantém interface vs. Adapter muda interface

### Alternativos
- **Inheritance**: Decorator usa composição vs. herança estática
- **[Strategy](../../behavioral/strategy/)**: Decorator empilha comportamentos vs. Strategy escolhe um
- **[Composite](../composite/)**: Decorator adiciona responsabilidades vs. Composite agrega filhos

## Prós e Contras

### Prós ✅
- **Flexibilidade**: Adiciona comportamentos dinamicamente
- **Composição**: Pode combinar múltiplos decorators
- **Single Responsibility**: Cada decorator tem uma responsabilidade
- **Open/Closed**: Extensível sem modificar código existente
- **Runtime**: Comportamentos podem ser adicionados/removidos em runtime

### Contras ❌
- **Complexidade**: Muitos decorators podem tornar código complexo
- **Debugging**: Difícil debuggar através de múltiplas camadas
- **Performance**: Overhead de múltiplas chamadas
- **Ordem**: Ordem dos decorators pode afetar resultado
- **Identidade**: Objeto decorado perde identidade original

## Quando Usar
- Para adicionar responsabilidades a objetos dinamicamente
- Quando herança é impraticável (muitas combinações possíveis)
- Para estender funcionalidade sem modificar código existente
- Quando você quer compor comportamentos de forma flexível
- Para implementar funcionalidades opcionais que podem ser combinadas
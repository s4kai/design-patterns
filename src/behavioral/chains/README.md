# Chain of Responsibility (Cadeia de Responsabilidade)

## Descrição do Padrão
O Chain of Responsibility permite passar solicitações ao longo de uma cadeia de handlers. Cada handler decide se processa a solicitação ou a passa para o próximo handler na cadeia.

## Implementação na Pasta
Esta implementação demonstra um sistema de descontos em um e-commerce:

- **DiscountHandler**: Classe abstrata base que define a estrutura da cadeia
- **VipDiscount**: Aplica 20% de desconto para clientes VIP
- **QuantityDiscount**: Aplica 10% de desconto para compras acima de 10 itens
- **SeasonalDiscount**: Aplica 5% de desconto sazonal
- **ShoppingCart**: Configura e executa a cadeia de descontos

### Fluxo de Execução
1. Cada handler verifica se pode processar a solicitação
2. Se pode, aplica o desconto e passa para o próximo
3. Se não pode, apenas passa para o próximo handler
4. O processo continua até o final da cadeia

## Relações com Outros Padrões

### Complementares
- **[Command](../command/)**: Pode usar Chain of Responsibility para determinar qual comando executar
- **[Composite](../../structural/composite/)**: Handlers podem formar estruturas hierárquicas
- **[Decorator](../../structural/decorator/)**: Ambos permitem adicionar comportamentos dinamicamente

### Alternativos
- **[Strategy](../strategy/)**: Escolhe um algoritmo específico vs. cadeia de processamento
- **[State](../state/)**: Muda comportamento baseado no estado vs. cadeia de handlers

## Prós e Contras

### Prós ✅
- **Baixo acoplamento**: Remetente não precisa conhecer o receptor específico
- **Flexibilidade**: Fácil adicionar/remover handlers da cadeia
- **Responsabilidade única**: Cada handler tem uma responsabilidade específica
- **Ordem dinâmica**: Pode reorganizar a cadeia em tempo de execução

### Contras ❌
- **Performance**: Pode ser lenta se a cadeia for muito longa
- **Debugging**: Difícil rastrear qual handler processou a solicitação
- **Garantia de processamento**: Não garante que a solicitação será processada
- **Complexidade**: Pode tornar o código mais complexo para casos simples

## Quando Usar
- Quando múltiplos objetos podem tratar uma solicitação
- Quando você quer desacoplar remetentes de receptores
- Quando o conjunto de handlers pode mudar dinamicamente
- Para implementar sistemas de validação ou filtros em cascata
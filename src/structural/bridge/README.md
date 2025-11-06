# Bridge (Ponte)

## Descrição do Padrão
O Bridge separa uma abstração de sua implementação, permitindo que ambas variem independentemente. Divide uma classe grande ou conjunto de classes relacionadas em duas hierarquias separadas.

## Implementação na Pasta
Esta implementação demonstra sistema de pagamentos com diferentes métodos e provedores:

- **Payment**: Abstração que define interface para pagamentos
- **CreditCardPayment, PIXPayment, BoletoPayment**: Abstrações refinadas (tipos de pagamento)
- **PaymentProvider**: Interface da implementação (provedores)
- **PagSeguroProvider, MercadoPagoProvider**: Implementações concretas dos provedores

### Fluxo de Execução
1. Cliente cria pagamento escolhendo tipo (CreditCard, PIX, Boleto) e provedor (PagSeguro, MercadoPago)
2. Abstração (Payment) delega operações para implementação (PaymentProvider)
3. Cada tipo de pagamento tem lógica específica mas usa o mesmo provedor
4. Provedores podem ser trocados sem afetar tipos de pagamento
5. Novas combinações podem ser criadas facilmente

## Relações com Outros Padrões

### Complementares
- **[Abstract Factory](../../creational/abstractFactory/)**: Pode criar famílias de abstrações e implementações
- **[Adapter](../adapter/)**: Bridge é planejado desde início vs. Adapter resolve incompatibilidade
- **[Strategy](../../behavioral/strategy/)**: Bridge separa implementação vs. Strategy encapsula algoritmos
- **[State](../../behavioral/state/)**: Implementação pode usar State para gerenciar estados

### Alternativos
- **[Adapter](../adapter/)**: Bridge é design proativo vs. Adapter é solução reativa
- **[Strategy](../../behavioral/strategy/)**: Bridge foca em estrutura vs. Strategy em comportamento
- **[Template Method](../../behavioral/template/)**: Bridge usa composição vs. Template usa herança

## Prós e Contras

### Prós ✅
- **Desacoplamento**: Abstração e implementação podem variar independentemente
- **Extensibilidade**: Fácil adicionar novas abstrações ou implementações
- **Flexibilidade**: Implementação pode ser trocada em runtime
- **Single Responsibility**: Separa responsabilidades de alto e baixo nível
- **Open/Closed**: Extensível sem modificar código existente

### Contras ❌
- **Complexidade**: Adiciona complexidade para casos simples
- **Indireção**: Camada extra pode impactar performance
- **Overhead**: Mais classes para gerenciar
- **Curva de aprendizado**: Pode ser difícil entender inicialmente

## Quando Usar
- Quando você quer evitar ligação permanente entre abstração e implementação
- Para compartilhar implementação entre múltiplos objetos
- Quando mudanças na implementação não devem afetar clientes
- Para estender hierarquias em duas dimensões independentes
- Quando você quer trocar implementação em tempo de execução
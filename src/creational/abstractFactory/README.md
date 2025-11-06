# Abstract Factory (Fábrica Abstrata)

## Descrição do Padrão
O Abstract Factory fornece uma interface para criar famílias de objetos relacionados ou dependentes sem especificar suas classes concretas. Permite que o sistema seja independente de como seus produtos são criados.

## Implementação na Pasta
Esta implementação demonstra um sistema de gateways de pagamento:

- **PaymentGatewayFactory**: Interface abstrata que define criação de processadores
- **PayPalGatewayFactory, StripeGatewayFactory**: Fábricas concretas para cada provedor
- **PaymentProcessor, RefundProcessor**: Interfaces dos produtos
- **PayPalPaymentProcessor, StripePaymentProcessor**: Implementações específicas
- **Ecommerce**: Cliente que usa a fábrica sem conhecer implementações específicas

### Fluxo de Execução
1. Cliente escolhe uma fábrica concreta (PayPal ou Stripe)
2. Ecommerce recebe a fábrica e usa seus métodos de criação
3. Fábrica retorna produtos compatíveis entre si
4. Cliente usa os produtos através de suas interfaces

## Relações com Outros Padrões

### Complementares
- **[Factory Method](../factory/)**: Abstract Factory usa Factory Methods para criar produtos
- **[Singleton](../singleton/)**: Fábricas frequentemente implementadas como Singleton
- **[Prototype](../prototype/)**: Pode usar Prototype para criar produtos
- **[Builder](../builder/)**: Pode usar Builder para construir produtos complexos

### Alternativos
- **[Factory Method](../factory/)**: Abstract Factory cria famílias vs. Factory Method cria um produto
- **[Builder](../builder/)**: Abstract Factory cria produtos relacionados vs. Builder constrói um produto complexo

## Prós e Contras

### Prós ✅
- **Consistência**: Garante que produtos de uma família sejam compatíveis
- **Isolamento**: Isola classes concretas do cliente
- **Flexibilidade**: Fácil trocar famílias inteiras de produtos
- **Single Responsibility**: Cada fábrica tem responsabilidade específica
- **Open/Closed**: Fácil adicionar novas famílias sem modificar código existente

### Contras ❌
- **Complexidade**: Adiciona muitas interfaces e classes
- **Rigidez**: Difícil adicionar novos produtos à família existente
- **Overhead**: Pode ser excessivo para casos simples
- **Acoplamento**: Cliente fica acoplado à interface da fábrica

## Quando Usar
- Quando sistema deve ser independente de como produtos são criados
- Para garantir que produtos de uma família sejam usados juntos
- Quando você quer fornecer biblioteca de produtos revelando apenas interfaces
- Para suportar múltiplas famílias de produtos
- Quando configuração de produtos pode mudar dinamicamente
# Observer (Observador)

## Descrição do Padrão
O Observer define uma dependência um-para-muitos entre objetos, de modo que quando um objeto muda de estado, todos os seus dependentes são notificados e atualizados automaticamente.

## Implementação na Pasta
Esta implementação demonstra um sistema de delivery com notificações:

- **Observer**: Interface que define o método update() para receber notificações
- **Subject**: Interface que define métodos para gerenciar observadores
- **DeliveryOrder**: Subject concreto que notifica mudanças de status
- **Customer, Restaurant, DeliveryDriver**: Observadores concretos que reagem às mudanças

### Fluxo de Execução
1. Observadores se registram no subject (DeliveryOrder)
2. Quando o status do pedido muda, DeliveryOrder notifica todos os observadores
3. Cada observador recebe a notificação e reage conforme sua lógica específica
4. Sistema mantém todos os interessados sincronizados automaticamente

## Relações com Outros Padrões

### Complementares
- **[Mediator](../mediator/)**: Observer é distribuído vs. Mediator centralizado
- **[Command](../command/)**: Observer pode disparar comandos quando notificado
- **[Singleton](../../creational/singleton/)**: Subject frequentemente implementado como Singleton
- **Model-View-Controller (MVC)**: Observer é fundamental no MVC

### Alternativos
- **[Mediator](../mediator/)**: Comunicação centralizada vs. notificação distribuída
- **[Chain of Responsibility](../chains/)**: Observer notifica todos vs. Chain processa um

## Prós e Contras

### Prós ✅
- **Baixo acoplamento**: Subject e observers são fracamente acoplados
- **Comunicação dinâmica**: Observers podem ser adicionados/removidos em runtime
- **Broadcast**: Um evento pode notificar múltiplos interessados
- **Open/Closed Principle**: Fácil adicionar novos observers sem modificar subject
- **Responsividade**: Sistema reage automaticamente a mudanças

### Contras ❌
- **Performance**: Muitos observers podem impactar performance
- **Vazamentos de memória**: Observers não removidos podem causar vazamentos
- **Ordem de notificação**: Não há garantia da ordem das notificações
- **Debugging**: Difícil rastrear cadeia de notificações
- **Notificações desnecessárias**: Observers podem receber notificações irrelevantes

## Quando Usar
- Quando mudança em um objeto requer atualizar vários outros objetos
- Para implementar sistemas de eventos ou notificações
- Quando você quer baixo acoplamento entre objetos interdependentes
- Para implementar padrão Model-View em interfaces gráficas
- Quando o número de objetos dependentes é desconhecido ou varia
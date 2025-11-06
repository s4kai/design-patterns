# Facade (Fachada)

## Descrição do Padrão
O Facade fornece uma interface simplificada para um subsistema complexo. Define uma interface de nível mais alto que torna o subsistema mais fácil de usar.

## Implementação na Pasta
Esta implementação demonstra processamento de pagamentos com múltiplos serviços:

- **ProcessadorPagamento**: Facade que simplifica processo de pagamento
- **ValidadorCartao**: Subsistema para validação de cartões
- **ServicoAntiFraude**: Subsistema para detecção de fraudes
- **GatewayPagamento**: Subsistema para processamento de pagamentos
- **NotificacaoEmail**: Subsistema para envio de notificações

### Fluxo de Execução
1. Cliente chama método simples processarCompra() no facade
2. Facade coordena chamadas para múltiplos subsistemas na ordem correta
3. Validação → Anti-fraude → Processamento → Notificação
4. Se qualquer etapa falha, processo é interrompido
5. Cliente recebe resultado final sem conhecer complexidade interna

## Relações com Outros Padrões

### Complementares
- **[Abstract Factory](../../creational/abstractFactory/)**: Facade pode usar factories para criar objetos de subsistema
- **[Mediator](../../behavioral/mediator/)**: Facade simplifica interface vs. Mediator coordena comunicação
- **[Singleton](../../creational/singleton/)**: Facade frequentemente implementado como Singleton
- **[Adapter](../adapter/)**: Facade pode usar Adapter para integrar subsistemas

### Alternativos
- **[Mediator](../../behavioral/mediator/)**: Facade é unidirecional vs. Mediator é bidirecional
- **[Adapter](../adapter/)**: Facade simplifica vs. Adapter adapta interface
- **[Proxy](../proxy/)**: Facade simplifica acesso vs. Proxy controla acesso

## Prós e Contras

### Prós ✅
- **Simplicidade**: Interface simples para subsistema complexo
- **Desacoplamento**: Isola clientes da complexidade do subsistema
- **Flexibilidade**: Mudanças no subsistema não afetam clientes
- **Facilidade de uso**: Reduz curva de aprendizado
- **Centralização**: Lógica de coordenação fica em um lugar

### Contras ❌
- **God Object**: Facade pode se tornar muito complexo
- **Limitação**: Pode não expor toda funcionalidade do subsistema
- **Acoplamento**: Facade fica acoplado a todos os subsistemas
- **Ponto único de falha**: Se facade falha, acesso ao subsistema é perdido

## Quando Usar
- Para fornecer interface simples para subsistema complexo
- Quando você quer desacoplar clientes de subsistemas
- Para definir ponto de entrada para cada nível de subsistema
- Quando subsistema é muito complexo ou difícil de entender
- Para reduzir dependências entre clientes e classes de implementação
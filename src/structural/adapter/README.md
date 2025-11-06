# Adapter (Adaptador)

## Descrição do Padrão
O Adapter permite que interfaces incompatíveis trabalhem juntas. Atua como um wrapper que converte a interface de uma classe em outra interface esperada pelos clientes.

## Implementação na Pasta
Esta implementação demonstra um sistema de notificações que integra serviço externo:

- **Notificator**: Interface comum para todos os tipos de notificação
- **NotificatorEmail, NotificatorSMS**: Implementações nativas da interface
- **WhatsAppService**: Serviço externo com interface incompatível
- **WhatsAppAdapter**: Adaptador que converte WhatsAppService para interface Notificator

### Fluxo de Execução
1. Cliente usa interface Notificator uniformemente
2. Para serviços nativos, chamada é direta
3. Para WhatsApp, adapter recebe chamada via interface Notificator
4. Adapter converte parâmetros e chama método específico do WhatsAppService
5. Cliente não precisa conhecer diferenças de implementação

## Relações com Outros Padrões

### Complementares
- **[Bridge](../bridge/)**: Adapter conecta interfaces incompatíveis vs. Bridge separa abstração de implementação
- **[Decorator](../decorator/)**: Adapter muda interface vs. Decorator adiciona funcionalidade
- **[Facade](../facade/)**: Adapter adapta uma interface vs. Facade simplifica múltiplas interfaces
- **[Proxy](../proxy/)**: Ambos podem atuar como intermediários

### Alternativos
- **[Bridge](../bridge/)**: Adapter é usado após design vs. Bridge é planejado desde início
- **Wrapper**: Adapter é um tipo específico de wrapper

## Prós e Contras

### Prós ✅
- **Reutilização**: Permite usar código existente sem modificação
- **Separação de responsabilidades**: Lógica de conversão fica isolada
- **Flexibilidade**: Fácil integrar bibliotecas de terceiros
- **Single Responsibility**: Adapter tem apenas responsabilidade de adaptação
- **Open/Closed**: Adiciona funcionalidade sem modificar código existente

### Contras ❌
- **Complexidade**: Adiciona camada extra de indireção
- **Performance**: Overhead de conversão entre interfaces
- **Manutenção**: Mudanças na interface original afetam adapter
- **Debugging**: Mais difícil rastrear problemas através do adapter

## Quando Usar
- Para integrar bibliotecas de terceiros com interfaces incompatíveis
- Quando você quer usar classe existente mas sua interface não é compatível
- Para fazer classes com interfaces incompatíveis trabalharem juntas
- Para criar camada de compatibilidade entre versões diferentes
- Quando refatoração da classe original não é possível ou desejável
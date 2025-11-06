# Proxy (Procurador)

## Descrição do Padrão
O Proxy fornece um substituto ou placeholder para outro objeto para controlar o acesso a ele. Permite executar algo antes ou depois da solicitação chegar ao objeto original.

## Implementação na Pasta
Esta implementação demonstra cache de documentos com proxy:

- **DocumentoService**: Interface comum para serviço real e proxy
- **DocumentoServiceImpl**: Implementação real que simula download custoso
- **DocumentoProxy**: Proxy que adiciona funcionalidade de cache
- **Main**: Demonstra como proxy intercepta e otimiza chamadas

### Fluxo de Execução
1. Cliente chama método através do proxy
2. Proxy verifica se resultado está em cache
3. Se está em cache, retorna imediatamente
4. Se não está, delega para objeto real
5. Proxy armazena resultado no cache para futuras chamadas
6. Cliente recebe resultado sem saber se veio do cache ou objeto real

## Relações com Outros Padrões

### Complementares
- **[Decorator](../decorator/)**: Proxy controla acesso vs. Decorator adiciona funcionalidade
- **[Adapter](../adapter/)**: Proxy mantém interface vs. Adapter muda interface
- **[Facade](../facade/)**: Proxy para um objeto vs. Facade para subsistema
- **[Singleton](../../creational/singleton/)**: Proxy pode implementar lazy loading de Singleton

### Alternativos
- **[Decorator](../decorator/)**: Proxy foca em controle vs. Decorator em funcionalidade
- **[Adapter](../adapter/)**: Proxy mesma interface vs. Adapter interfaces diferentes

## Tipos de Proxy
- **Virtual Proxy**: Lazy loading de objetos custosos
- **Protection Proxy**: Controle de acesso baseado em permissões
- **Remote Proxy**: Representa objeto em espaço de endereço diferente
- **Cache Proxy**: Armazena resultados para otimizar performance

## Prós e Contras

### Prós ✅
- **Controle de acesso**: Controla quando e como objeto é acessado
- **Lazy loading**: Adia criação de objetos custosos
- **Cache**: Pode implementar cache transparente
- **Logging**: Pode registrar chamadas para auditoria
- **Transparência**: Cliente não precisa saber que está usando proxy

### Contras ❌
- **Complexidade**: Adiciona camada extra de indireção
- **Performance**: Pode introduzir latência
- **Manutenção**: Proxy deve ser mantido sincronizado com objeto real
- **Debugging**: Pode dificultar debugging

## Quando Usar
- Para implementar lazy loading de objetos custosos
- Para adicionar cache transparente
- Para controlar acesso a objetos sensíveis
- Para logging ou auditoria de chamadas
- Para representar objetos remotos localmente
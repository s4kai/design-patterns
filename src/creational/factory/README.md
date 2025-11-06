# Factory Method (Método Fábrica)

## Descrição do Padrão
O Factory Method define uma interface para criar objetos, mas permite que subclasses decidam qual classe instanciar. Delega a criação de objetos para subclasses.

## Implementação na Pasta
Esta implementação demonstra uma fábrica de meios de transporte:

- **Transport**: Interface comum para todos os tipos de transporte
- **Car, Bus, Bike**: Implementações concretas de transporte
- **TransportFactory**: Fábrica estática que cria transportes baseado em tipo
- **Main**: Cliente que usa a fábrica para criar transportes

### Fluxo de Execução
1. Cliente chama TransportFactory.createTransport() com tipo desejado
2. Factory analisa o tipo e decide qual classe concreta instanciar
3. Factory cria e retorna instância através da interface Transport
4. Cliente usa o objeto através da interface, sem conhecer implementação específica

## Relações com Outros Padrões

### Complementares
- **[Abstract Factory](../abstractFactory/)**: Factory Method é usado dentro de Abstract Factory
- **[Template Method](../../behavioral/template/)**: Factory Method pode ser usado em Template Method
- **[Prototype](../prototype/)**: Factory pode usar Prototype para criar objetos
- **[Singleton](../singleton/)**: Factory pode ser implementada como Singleton

### Alternativos
- **[Abstract Factory](../abstractFactory/)**: Factory Method cria um produto vs. Abstract Factory cria família
- **[Builder](../builder/)**: Factory Method cria de uma vez vs. Builder constrói passo a passo
- **[Prototype](../prototype/)**: Factory Method cria novo vs. Prototype clona existente

## Prós e Contras

### Prós ✅
- **Desacoplamento**: Cliente não conhece classes concretas
- **Extensibilidade**: Fácil adicionar novos tipos de produto
- **Single Responsibility**: Criação fica centralizada
- **Open/Closed**: Aberto para extensão, fechado para modificação
- **Polimorfismo**: Usa polimorfismo para criação de objetos

### Contras ❌
- **Complexidade**: Pode ser excessivo para casos simples
- **Número de classes**: Pode resultar em muitas subclasses
- **Acoplamento indireto**: Cliente fica acoplado à fábrica
- **Rigidez**: Mudanças na interface afetam todas as implementações

## Quando Usar
- Quando classe não pode antecipar tipo de objetos que deve criar
- Para delegar responsabilidade de criação para subclasses
- Quando você quer localizar conhecimento sobre qual classe criar
- Para fornecer hooks para subclasses estenderem criação
- Quando criação de objeto é complexa ou pode mudar
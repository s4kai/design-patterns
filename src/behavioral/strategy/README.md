# Strategy (Estratégia)

## Descrição do Padrão
O Strategy define uma família de algoritmos, encapsula cada um deles e os torna intercambiáveis. Permite que o algoritmo varie independentemente dos clientes que o utilizam.

## Implementação na Pasta
Esta implementação demonstra diferentes estratégias de cálculo de frete:

- **FreteStrategy**: Interface que define o contrato para estratégias de frete
- **FreteNormal, FreteExpresso, FreteGratis**: Estratégias concretas de cálculo
- **Pedido**: Contexto que usa uma estratégia para calcular frete
- **Main**: Demonstra troca dinâmica de estratégias

### Fluxo de Execução
1. Pedido recebe uma estratégia de frete via setFreteStrategy()
2. Quando calcularFrete() é chamado, delega para a estratégia atual
3. Estratégia executa seu algoritmo específico com os parâmetros fornecidos
4. Resultado é retornado para o cliente através do contexto

## Relações com Outros Padrões

### Complementares
- **[Factory Method](../../creational/factory/)**: Para criar estratégias apropriadas
- **[Command](../command/)**: Strategy encapsula algoritmo vs. Command encapsula ação
- **[Template Method](../template/)**: Strategy usa composição vs. Template usa herança
- **[State](../state/)**: Strategy é escolha manual vs. State muda automaticamente

### Alternativos
- **[State](../state/)**: Strategy não tem transições automáticas
- **[Template Method](../template/)**: Strategy é mais flexível que herança
- **[Command](../command/)**: Strategy foca em algoritmo vs. Command em ação

## Prós e Contras

### Prós ✅
- **Flexibilidade**: Algoritmos podem ser trocados em runtime
- **Extensibilidade**: Fácil adicionar novas estratégias
- **Eliminação de condicionais**: Remove if/else para escolher algoritmos
- **Testabilidade**: Cada estratégia pode ser testada independentemente
- **Single Responsibility**: Cada estratégia tem uma responsabilidade

### Contras ❌
- **Complexidade**: Pode ser excessivo para poucos algoritmos simples
- **Número de classes**: Cria uma classe para cada estratégia
- **Conhecimento do cliente**: Cliente precisa conhecer diferentes estratégias
- **Overhead**: Indireção pode impactar performance ligeiramente

## Quando Usar
- Quando você tem múltiplos algoritmos para a mesma tarefa
- Para eliminar condicionais complexas na escolha de algoritmos
- Quando algoritmos podem mudar independentemente do contexto
- Para permitir que clientes escolham algoritmos em runtime
- Quando você quer isolar detalhes de implementação de algoritmos
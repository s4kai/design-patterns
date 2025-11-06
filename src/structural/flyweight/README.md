# Flyweight (Peso-Mosca)

## Descrição do Padrão
O Flyweight minimiza o uso de memória compartilhando eficientemente dados comuns entre múltiplos objetos similares. Separa estado intrínseco (compartilhado) do extrínseco (específico do contexto).

## Implementação na Pasta
Esta implementação demonstra explorador de arquivos com ícones compartilhados:

- **IconType**: Flyweight que armazena estado intrínseco (imagem e tipo do ícone)
- **IconFactory**: Factory que gerencia e reutiliza flyweights
- **File**: Contexto que armazena estado extrínseco (nome, posição) e referência ao flyweight
- **FileExplorer**: Cliente que gerencia múltiplos arquivos

### Fluxo de Execução
1. FileExplorer cria arquivos com diferentes extensões
2. Para cada arquivo, IconFactory verifica se flyweight já existe
3. Se existe, reutiliza; se não, cria novo flyweight
4. File armazena referência ao flyweight + dados específicos (posição, nome)
5. Múltiplos arquivos do mesmo tipo compartilham o mesmo ícone

## Relações com Outros Padrões

### Complementares
- **[Factory Method](../../creational/factory/)**: Para criar e gerenciar flyweights
- **[Composite](../composite/)**: Flyweights podem ser usados em estruturas Composite
- **[State](../../behavioral/state/)**: Estado intrínseco pode incluir objetos State
- **[Strategy](../../behavioral/strategy/)**: Flyweight pode encapsular estratégias compartilhadas

### Alternativos
- **[Singleton](../../creational/singleton/)**: Flyweight permite múltiplas instâncias vs. Singleton uma única
- **[Prototype](../../creational/prototype/)**: Flyweight compartilha vs. Prototype clona

## Prós e Contras

### Prós ✅
- **Economia de memória**: Reduz drasticamente uso de memória
- **Performance**: Menos objetos significa menos overhead de GC
- **Compartilhamento**: Estado comum é compartilhado eficientemente
- **Escalabilidade**: Suporta grande número de objetos
- **Transparência**: Cliente pode não saber que está usando flyweight

### Contras ❌
- **Complexidade**: Separar estado intrínseco/extrínseco pode ser complexo
- **CPU vs Memória**: Pode trocar memória por processamento
- **Imutabilidade**: Flyweights devem ser imutáveis
- **Contexto**: Estado extrínseco deve ser passado como parâmetro
- **Overhead**: Pode não valer a pena para poucos objetos

## Quando Usar
- Quando aplicação precisa gerar grande número de objetos similares
- Quando custo de armazenamento é alto devido ao número de objetos
- Quando grupos de objetos podem ser substituídos por poucos objetos compartilhados
- Quando estado extrínseco pode ser removido e armazenado externamente
- Para otimizar uso de memória em sistemas com recursos limitados
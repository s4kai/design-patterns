# Memento (Lembrança)

## Descrição do Padrão
O Memento captura e externaliza o estado interno de um objeto sem violar o encapsulamento, permitindo que o objeto seja restaurado para este estado posteriormente.

## Implementação na Pasta
Esta implementação demonstra um editor de texto com funcionalidade de undo:

- **TextMemento**: Armazena o estado do texto (conteúdo e posição do cursor)
- **TextEditor**: Originator que cria e restaura mementos
- **EditorHistory**: Caretaker que gerencia o histórico de mementos
- **Main**: Demonstra o uso do padrão com operações de escrita e undo

### Fluxo de Execução
1. TextEditor modifica seu estado (escreve texto)
2. EditorHistory solicita um memento do estado atual
3. TextEditor cria e retorna um memento com seu estado
4. Para undo, EditorHistory recupera o memento anterior
5. TextEditor restaura seu estado usando o memento

## Relações com Outros Padrões

### Complementares
- **[Command](../command/)**: Memento pode ser usado para implementar undo em comandos
- **[Iterator](../iterator/)**: Para navegar pelo histórico de mementos
- **[Prototype](../../creational/prototype/)**: Memento pode usar clonagem para capturar estado
- **Caretaker**: Frequentemente implementado com [Singleton](../../creational/singleton/)

### Alternativos
- **[Command](../command/)**: Command foca na ação vs. Memento foca no estado
- **[Prototype](../../creational/prototype/)**: Clonagem completa vs. snapshot específico

## Prós e Contras

### Prós ✅
- **Encapsulamento**: Preserva encapsulamento do originator
- **Simplicidade**: Interface simples para salvar/restaurar estado
- **Undo/Redo**: Facilita implementação de funcionalidades de desfazer
- **Snapshot**: Permite capturar estado em pontos específicos
- **Isolamento**: Caretaker não precisa conhecer detalhes do estado

### Contras ❌
- **Uso de memória**: Pode consumir muita memória com estados grandes
- **Performance**: Criar mementos pode ser custoso
- **Ciclo de vida**: Difícil gerenciar quando descartar mementos antigos
- **Serialização**: Pode ser complexo para objetos com referências

## Quando Usar
- Para implementar operações de undo/redo
- Quando você precisa de snapshots do estado de um objeto
- Para implementar checkpoints em transações
- Quando você quer preservar encapsulamento ao salvar estado
- Para implementar funcionalidades de "salvar/carregar" em aplicações
# Command (Comando)

## Descrição do Padrão
O Command encapsula uma solicitação como um objeto, permitindo parametrizar clientes com diferentes solicitações, enfileirar operações, registrar logs e suportar operações de desfazer (undo).

## Implementação na Pasta
Esta implementação demonstra um editor de texto com funcionalidade de undo:

- **Command**: Interface que define o contrato para comandos (execute/undo)
- **WriteCommand**: Comando concreto que adiciona texto ao documento
- **Document**: Receptor que mantém o conteúdo do texto
- **Editor**: Invocador que executa comandos e mantém histórico para undo

### Fluxo de Execução
1. Editor recebe um comando para executar
2. Comando é executado e armazenado no histórico
3. Para undo, o último comando é recuperado e sua operação é revertida
4. Comando é removido do histórico

## Relações com Outros Padrões

### Complementares
- **[Memento](../memento/)**: Pode ser usado para implementar undo mais complexo
- **[Chain of Responsibility](../chains/)**: Pode determinar qual comando executar
- **[Composite](../../structural/composite/)**: Comandos podem ser compostos (macro comandos)
- **[Prototype](../../creational/prototype/)**: Para clonar comandos

### Alternativos
- **[Strategy](../strategy/)**: Command encapsula ação completa vs. algoritmo específico
- **[Observer](../observer/)**: Command é pull-based vs. Observer que é push-based

## Prós e Contras

### Prós ✅
- **Desacoplamento**: Separa invocador do receptor
- **Undo/Redo**: Facilita implementação de operações reversíveis
- **Logging**: Permite registrar todas as operações
- **Macro comandos**: Pode combinar comandos simples
- **Enfileiramento**: Comandos podem ser enfileirados e executados depois

### Contras ❌
- **Complexidade**: Adiciona camada extra de abstração
- **Número de classes**: Pode resultar em muitas classes pequenas
- **Overhead de memória**: Manter histórico consome memória
- **Performance**: Indireção pode impactar performance

## Quando Usar
- Quando você quer desacoplar o objeto que invoca a operação do que a executa
- Para implementar undo/redo
- Para logging de operações
- Para enfileirar, agendar ou executar operações remotamente
- Para implementar transações ou operações atômicas
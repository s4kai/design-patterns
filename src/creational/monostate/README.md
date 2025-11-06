# Monostate (Monoestado)

## Descrição do Padrão
O Monostate garante que todas as instâncias de uma classe compartilhem o mesmo estado, fazendo com que múltiplos objetos se comportem como um único objeto lógico. Alternativa ao Singleton que permite múltiplas instâncias.

## Implementação na Pasta
Esta implementação demonstra um logger com estado compartilhado:

- **Logger**: Classe com atributos estáticos compartilhados entre todas as instâncias
- **logPrefix, logCount**: Variáveis estáticas que mantêm estado compartilhado
- **Main**: Demonstra que diferentes instâncias compartilham o mesmo estado

### Fluxo de Execução
1. Múltiplas instâncias de Logger podem ser criadas normalmente
2. Todas as instâncias compartilham as mesmas variáveis estáticas
3. Mudanças feitas por uma instância são visíveis em todas as outras
4. Comportamento é idêntico ao Singleton, mas com sintaxe de objeto normal

## Relações com Outros Padrões

### Complementares
- **[Flyweight](../../structural/flyweight/)**: Ambos compartilham estado, mas Flyweight separa intrínseco/extrínseco
- **[Observer](../../behavioral/observer/)**: Monostate pode notificar mudanças de estado compartilhado
- **[Command](../../behavioral/command/)**: Monostate pode armazenar comandos executados globalmente

### Alternativos
- **[Singleton](../singleton/)**: Monostate permite múltiplas instâncias vs. Singleton uma única
- **Static Class**: Monostate permite herança vs. classe estática não permite

## Prós e Contras

### Prós ✅
- **Transparência**: Sintaxe normal de objeto (new, herança, polimorfismo)
- **Herança**: Permite herança normal, diferente do Singleton
- **Polimorfismo**: Pode ser usado polimorficamente
- **Serialização**: Mais fácil de serializar que Singleton
- **Thread-safety**: Não há problemas de inicialização lazy

### Contras ❌
- **Uso de memória**: Múltiplas instâncias consomem mais memória
- **Confusão conceitual**: Pode confundir desenvolvedores (múltiplos objetos, um estado)
- **Inicialização**: Estado estático é inicializado na carga da classe
- **Testing**: Difícil isolar estado em testes
- **Overhead**: Criação de múltiplas instâncias desnecessárias

## Quando Usar
- Quando você precisa de comportamento Singleton mas quer sintaxe normal de objeto
- Para permitir herança e polimorfismo com estado compartilhado
- Quando múltiplas instâncias precisam se comportar como uma única entidade
- Para migrar de Singleton mantendo compatibilidade de interface
- Quando serialização de Singleton é problemática
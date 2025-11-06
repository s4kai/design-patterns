# Prototype (Protótipo)

## Descrição do Padrão
O Prototype permite copiar objetos existentes sem tornar o código dependente de suas classes. Cria novos objetos clonando uma instância existente (protótipo).

## Implementação na Pasta
Esta implementação demonstra clonagem de documentos/relatórios:

- **Document**: Classe abstrata que implementa Cloneable e define interface comum
- **Report**: Implementação concreta de documento que pode ser clonado
- **Main**: Demonstra criação de template e clonagem para criar variações

### Fluxo de Execução
1. Template (protótipo) é criado com configuração base
2. Cliente chama clone() no template para criar nova instância
3. Método clone() usa super.clone() para criar cópia superficial
4. Cliente modifica a cópia conforme necessário
5. Processo se repete para criar múltiplas variações

## Relações com Outros Padrões

### Complementares
- **[Factory Method](../factory/)**: Prototype pode ser usado dentro de Factory Method
- **[Abstract Factory](../abstractFactory/)**: Factories podem usar Prototype para criar produtos
- **[Command](../../behavioral/command/)**: Prototype pode clonar comandos para reutilização
- **[Memento](../../behavioral/memento/)**: Ambos lidam com cópia de estado de objetos

### Alternativos
- **[Factory Method](../factory/)**: Prototype clona existente vs. Factory cria novo
- **[Builder](../builder/)**: Prototype clona e modifica vs. Builder constrói do zero
- **[Abstract Factory](../abstractFactory/)**: Prototype clona vs. Abstract Factory cria família

## Prós e Contras

### Prós ✅
- **Performance**: Clonagem pode ser mais rápida que criação do zero
- **Flexibilidade**: Permite criar objetos sem conhecer suas classes
- **Configuração complexa**: Evita reconfigurar objetos complexos
- **Runtime**: Pode adicionar/remover protótipos em tempo de execução
- **Redução de subclasses**: Evita criar subclasses apenas para variações

### Contras ❌
- **Clonagem complexa**: Objetos com referências circulares são difíceis de clonar
- **Deep vs Shallow**: Decidir entre cópia superficial ou profunda
- **Cloneable**: Interface Cloneable do Java tem limitações
- **Manutenção**: Mudanças na classe requerem atualização do clone
- **Debugging**: Difícil rastrear origem de objetos clonados

## Quando Usar
- Quando criação de objeto é custosa (banco de dados, rede, cálculos)
- Para evitar subclasses que diferem apenas no estado inicial
- Quando classes a instanciar são especificadas em tempo de execução
- Para criar objetos com configuração complexa
- Quando você quer isolar cliente das classes concretas
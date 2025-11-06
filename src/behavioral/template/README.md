# Template Method (Método Template)

## Descrição do Padrão
O Template Method define o esqueleto de um algoritmo em uma classe base, permitindo que subclasses sobrescrevam etapas específicas do algoritmo sem alterar sua estrutura geral.

## Implementação na Pasta
Esta implementação demonstra diferentes tipos de login com fluxo comum:

- **LoginProcess**: Classe abstrata que define o template method login()
- **EmailLogin, SocialLogin, AdminLogin**: Implementações concretas dos tipos de login
- **Main**: Demonstra diferentes fluxos de login usando o mesmo template

### Fluxo de Execução
1. Método template login() define a sequência: validar → autenticar → configurar sessão → redirecionar
2. Validação é comum para todos os tipos (implementada na classe base)
3. Autenticação, configuração e redirecionamento são específicos (métodos abstratos)
4. Cada subclasse implementa os métodos abstratos conforme sua lógica

## Relações com Outros Padrões

### Complementares
- **[Strategy](../strategy/)**: Template usa herança vs. Strategy usa composição
- **[Factory Method](../../creational/factory/)**: Frequentemente usado dentro de Template Methods
- **[Command](../command/)**: Template pode usar Command para executar etapas
- **[Observer](../observer/)**: Para notificar sobre etapas do template

### Alternativos
- **[Strategy](../strategy/)**: Template Method é menos flexível mas mais simples
- **[State](../state/)**: Template tem sequência fixa vs. State tem transições dinâmicas
- **[Bridge](../../structural/bridge/)**: Template usa herança vs. Bridge usa composição

## Prós e Contras

### Prós ✅
- **Reutilização**: Código comum fica na classe base
- **Controle**: Classe base controla o fluxo do algoritmo
- **Extensibilidade**: Fácil adicionar novos tipos sem duplicar código
- **Manutenibilidade**: Mudanças no fluxo afetam todas as subclasses
- **Inversão de controle**: "Don't call us, we'll call you"

### Contras ❌
- **Rigidez**: Estrutura do algoritmo é fixa
- **Herança**: Forte acoplamento através de herança
- **Complexidade**: Pode ser difícil entender o fluxo completo
- **Violação LSP**: Subclasses podem quebrar o contrato da classe base
- **Debugging**: Difícil debuggar fluxo que atravessa múltiplas classes

## Quando Usar
- Quando você tem algoritmos com estrutura similar mas etapas diferentes
- Para evitar duplicação de código em algoritmos relacionados
- Quando você quer controlar pontos de extensão de um algoritmo
- Para implementar frameworks onde usuários estendem funcionalidade
- Quando a sequência de operações é fixa mas implementações variam
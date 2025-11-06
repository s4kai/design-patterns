# Builder (Construtor)

## Descrição do Padrão
O Builder permite construir objetos complexos passo a passo. Permite produzir diferentes tipos e representações de um objeto usando o mesmo código de construção.

## Implementação na Pasta
Esta implementação demonstra a construção de um sanduíche personalizado:

- **Sandwich**: Produto final com múltiplos atributos opcionais
- **Sandwich.Builder**: Classe interna que constrói o sanduíche passo a passo
- **Main**: Demonstra o uso do builder com method chaining

### Fluxo de Execução
1. Cliente cria uma nova instância do Builder
2. Cliente chama métodos do builder para configurar atributos (bread, meat, cheese, etc.)
3. Cada método retorna o próprio builder (method chaining)
4. Cliente chama build() para criar o objeto final
5. Builder usa construtor privado para criar o Sandwich

## Relações com Outros Padrões

### Complementares
- **[Abstract Factory](../abstractFactory/)**: Builder pode usar Abstract Factory para criar componentes
- **[Composite](../../structural/composite/)**: Builder pode construir estruturas Composite complexas
- **[Strategy](../../behavioral/strategy/)**: Builder pode usar Strategy para diferentes algoritmos de construção
- **[Template Method](../../behavioral/template/)**: Para definir etapas de construção

### Alternativos
- **[Factory Method](../factory/)**: Builder constrói passo a passo vs. Factory cria de uma vez
- **[Abstract Factory](../abstractFactory/)**: Builder foca em um produto vs. Abstract Factory em família
- **[Prototype](../prototype/)**: Builder constrói do zero vs. Prototype clona existente

## Prós e Contras

### Prós ✅
- **Controle fino**: Permite construção passo a passo
- **Flexibilidade**: Pode criar diferentes representações do mesmo produto
- **Legibilidade**: Method chaining torna código mais legível
- **Validação**: Pode validar objeto antes da construção final
- **Imutabilidade**: Produto final pode ser imutável

### Contras ❌
- **Complexidade**: Adiciona código extra para casos simples
- **Duplicação**: Builder pode duplicar código do produto
- **Overhead**: Criação de builder adiciona overhead
- **Manutenção**: Mudanças no produto requerem mudanças no builder

## Quando Usar
- Para criar objetos com muitos parâmetros opcionais
- Quando construção de objeto é complexa e tem múltiplas etapas
- Para evitar construtores telescópicos (muitos parâmetros)
- Quando você quer diferentes representações do mesmo objeto
- Para garantir que objeto seja criado em estado válido
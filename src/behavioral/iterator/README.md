# Iterator (Iterador)

## Descrição do Padrão
O Iterator fornece uma maneira de acessar sequencialmente os elementos de uma coleção sem expor sua representação interna. Permite percorrer uma coleção independentemente de sua implementação.

## Implementação na Pasta
Esta implementação demonstra uma biblioteca de livros com iteração personalizada:

- **Iterator<T>**: Interface genérica que define hasNext() e next()
- **Book**: Classe que representa um livro com título e autor
- **BookCollection**: Coleção de livros que implementa a criação do iterador
- **BookIterator**: Implementação concreta do iterador para livros

### Fluxo de Execução
1. BookCollection mantém uma lista interna de livros
2. Método createIterator() retorna uma nova instância do iterador
3. Cliente usa hasNext() para verificar se há próximo elemento
4. Cliente usa next() para obter o próximo elemento da coleção

## Relações com Outros Padrões

### Complementares
- **[Factory Method](../../creational/factory/)**: Para criar diferentes tipos de iteradores
- **[Composite](../../structural/composite/)**: Para iterar sobre estruturas hierárquicas
- **[Visitor](../visitor/)**: Iterator pode ser usado para percorrer elementos que Visitor processa
- **[Memento](../memento/)**: Para salvar estado da iteração

### Alternativos
- **[Strategy](../strategy/)**: Iterator define como percorrer vs. Strategy define algoritmo
- **[Template Method](../template/)**: Iterator é mais flexível que template fixo

## Prós e Contras

### Prós ✅
- **Encapsulamento**: Esconde detalhes internos da coleção
- **Múltiplos iteradores**: Pode ter vários iteradores simultâneos
- **Interface uniforme**: Mesma interface para diferentes coleções
- **Responsabilidade única**: Separa lógica de iteração da coleção
- **Lazy loading**: Pode implementar carregamento sob demanda

### Contras ❌
- **Overhead**: Adiciona complexidade para coleções simples
- **Performance**: Pode ser mais lento que acesso direto
- **Sincronização**: Problemas com modificações concorrentes
- **Memória**: Múltiplos iteradores consomem mais memória

## Quando Usar
- Quando você quer acessar elementos de uma coleção sem expor sua estrutura
- Para fornecer múltiplas formas de percorrer a mesma coleção
- Quando você quer uma interface uniforme para diferentes tipos de coleção
- Para implementar iteração lazy ou sob demanda
- Quando a estrutura interna da coleção é complexa ou pode mudar
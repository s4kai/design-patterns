# Singleton (Único)

## Descrição do Padrão
O Singleton garante que uma classe tenha apenas uma instância e fornece um ponto global de acesso a essa instância. Controla a criação de objetos para garantir unicidade.

## Implementação na Pasta
Esta implementação demonstra um logger singleton simples:

- **Logger**: Classe com construtor privado e instância estática
- **getInstance()**: Método estático que retorna a única instância
- **Main**: Demonstra que múltiplas chamadas retornam a mesma instância

### Fluxo de Execução
1. Cliente chama Logger.getInstance() para obter instância
2. Se instância não existe, é criada e armazenada em variável estática
3. Se instância já existe, a mesma é retornada
4. Construtor privado impede criação direta de instâncias
5. Todas as chamadas subsequentes retornam a mesma instância

## Relações com Outros Padrões

### Complementares
- **[Abstract Factory](../abstractFactory/)**: Factories frequentemente implementadas como Singleton
- **[Builder](../builder/)**: Director pode ser Singleton
- **[Facade](../../structural/facade/)**: Facade frequentemente implementada como Singleton
- **[State](../../behavioral/state/)**: Estados podem ser Singleton se não têm estado próprio

### Alternativos
- **[Monostate](../monostate/)**: Singleton uma instância vs. Monostate múltiplas instâncias com estado compartilhado
- **Dependency Injection**: DI container vs. acesso global direto
- **Static Class**: Singleton permite herança vs. classe estática não

## Prós e Contras

### Prós ✅
- **Instância única**: Garante que só existe uma instância
- **Acesso global**: Ponto de acesso global controlado
- **Lazy initialization**: Instância criada apenas quando necessária
- **Economia de memória**: Apenas uma instância na memória
- **Controle**: Controle total sobre quando e como instância é criada

### Contras ❌
- **Acoplamento global**: Cria dependências globais difíceis de testar
- **Violação SRP**: Controla criação e funcionalidade principal
- **Thread-safety**: Implementação simples não é thread-safe
- **Testing**: Difícil criar mocks e isolar testes
- **Herança**: Dificulta herança e polimorfismo

## Quando Usar
- Para classes que devem ter exatamente uma instância (logger, cache, pool)
- Quando você precisa de acesso global a uma instância
- Para controlar acesso a recursos compartilhados (arquivo, banco de dados)
- Para coordenação de ações em todo o sistema
- Quando instância única é suficiente para todas as necessidades

## Implementações Thread-Safe
```java
// Double-checked locking
public static Logger getInstance() {
    if (instance == null) {
        synchronized (Logger.class) {
            if (instance == null) {
                instance = new Logger();
            }
        }
    }
    return instance;
}

// Enum Singleton (recomendado)
public enum Logger {
    INSTANCE;
    public void log(String message) { ... }
}
```
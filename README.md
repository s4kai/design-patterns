# Design Patterns Java

Uma implementação completa dos principais padrões de design (Design Patterns) em Java, organizados por categoria com exemplos práticos e documentação detalhada.

## 📁 Estrutura do Projeto

```
src/
├── behavioral/     # Padrões Comportamentais (10 padrões)
├── creational/     # Padrões Criacionais (6 padrões)
└── structural/     # Padrões Estruturais (7 padrões)
```

## 🎯 Padrões Implementados

### Comportamentais (Behavioral)
Focam na comunicação entre objetos e distribuição de responsabilidades.

| Padrão | Implementação | Descrição |
|--------|---------------|-----------|
| [Chain of Responsibility](src/behavioral/chains/) | Sistema de descontos | Cadeia de handlers para processar solicitações |
| [Command](src/behavioral/command/) | Editor com undo | Encapsula solicitações como objetos |
| [Iterator](src/behavioral/iterator/) | Biblioteca de livros | Acesso sequencial a elementos de coleção |
| [Mediator](src/behavioral/mediator/) | Controle de tráfego aéreo | Centraliza comunicação entre objetos |
| [Memento](src/behavioral/memento/) | Editor com snapshots | Captura e restaura estado de objetos |
| [Observer](src/behavioral/observer/) | Sistema de delivery | Notifica mudanças para múltiplos observadores |
| [State](src/behavioral/state/) | Estados de pedido | Altera comportamento baseado no estado |
| [Strategy](src/behavioral/strategy/) | Cálculo de frete | Encapsula algoritmos intercambiáveis |
| [Template Method](src/behavioral/template/) | Processo de login | Define esqueleto de algoritmo |
| [Visitor](src/behavioral/visitor/) | Processamento de documentos | Adiciona operações sem modificar classes |

### Criacionais (Creational)
Lidam com mecanismos de criação de objetos.

| Padrão | Implementação | Descrição |
|--------|---------------|-----------|
| [Abstract Factory](src/creational/abstractFactory/) | Gateways de pagamento | Cria famílias de objetos relacionados |
| [Builder](src/creational/builder/) | Construção de sanduíche | Constrói objetos complexos passo a passo |
| [Factory Method](src/creational/factory/) | Fábrica de transportes | Cria objetos sem especificar classes |
| [Monostate](src/creational/monostate/) | Logger compartilhado | Estado compartilhado entre instâncias |
| [Prototype](src/creational/prototype/) | Clonagem de documentos | Cria objetos clonando protótipos |
| [Singleton](src/creational/singleton/) | Logger único | Garante instância única |

### Estruturais (Structural)
Tratam da composição de classes e objetos.

| Padrão | Implementação | Descrição |
|--------|---------------|-----------|
| [Adapter](src/structural/adapter/) | Integração WhatsApp | Adapta interfaces incompatíveis |
| [Bridge](src/structural/bridge/) | Métodos de pagamento | Separa abstração de implementação |
| [Composite](src/structural/composite/) | Estrutura organizacional | Compõe objetos em estruturas de árvore |
| [Decorator](src/structural/decorator/) | Notificações múltiplas | Adiciona funcionalidades dinamicamente |
| [Facade](src/structural/facade/) | Processamento de pagamento | Simplifica interface de subsistema |
| [Flyweight](src/structural/flyweight/) | Ícones de arquivos | Compartilha dados para economizar memória |
| [Proxy](src/structural/proxy/) | Cache de documentos | Controla acesso a objetos |

## 🚀 Como Executar

### Pré-requisitos
- Java 17 ou superior
- IDE de sua preferência (IntelliJ IDEA, Eclipse, VS Code)

### Executando os Exemplos

1. Clone o repositório:
```bash
git clone <repository-url>
cd design-patterns-java
```

2. Abra o projeto na sua IDE

3. Execute a classe `Main.java` de qualquer padrão:
```bash
# Exemplo: executar Chain of Responsibility
java src/behavioral/chains/Main.java
```

## 📚 Documentação

Cada padrão possui documentação completa em seu respectivo diretório, incluindo:

- **Descrição do padrão** e sua finalidade
- **Implementação específica** com classes e fluxo
- **Relações com outros padrões**
- **Prós e contras** detalhados
- **Quando usar** o padrão

## 🎓 Objetivos de Aprendizado

Este projeto foi criado para:

- ✅ Demonstrar implementações práticas dos padrões GoF
- ✅ Fornecer exemplos do mundo real para cada padrão
- ✅ Explicar relacionamentos entre padrões
- ✅ Servir como referência para estudos e desenvolvimento

## 🤝 Contribuições

Contribuições são bem-vindas! Sinta-se à vontade para:

- Melhorar implementações existentes
- Adicionar novos exemplos
- Corrigir documentação
- Sugerir melhorias

## 📖 Referências

- **Design Patterns: Elements of Reusable Object-Oriented Software** - Gang of Four
- **Head First Design Patterns** - Freeman & Robson
- **Refactoring Guru** - Design Patterns

## 📄 Licença

Este projeto é disponibilizado para fins educacionais e de aprendizado.

---

⭐ **Dica**: Comece pelos padrões mais simples como Singleton e Factory Method, depois avance para os mais complexos como Visitor e Abstract Factory.
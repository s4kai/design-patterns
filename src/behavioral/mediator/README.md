# Mediator (Mediador)

## Descrição do Padrão
O Mediator define como um conjunto de objetos interage entre si. Promove baixo acoplamento ao evitar que objetos se refiram uns aos outros explicitamente, permitindo variar suas interações independentemente.

## Implementação na Pasta
Esta implementação demonstra um sistema de controle de tráfego aéreo:

- **AirTrafficControl**: Interface do mediador que define operações de controle
- **ControlTower**: Mediador concreto que coordena aeronaves
- **Aircraft**: Classe abstrata que representa uma aeronave
- **CommercialAircraft**: Aeronave comercial que se comunica via torre de controle

### Fluxo de Execução
1. Aeronaves se registram na torre de controle
2. Quando uma aeronave quer pousar/decolar, solicita à torre
3. Torre coordena as operações, evitando conflitos
4. Torre notifica outras aeronaves sobre mudanças de status

## Relações com Outros Padrões

### Complementares
- **[Observer](../observer/)**: Mediator pode usar Observer para notificar mudanças
- **[Command](../command/)**: Mediator pode usar Command para encapsular solicitações
- **[Facade](../../structural/facade/)**: Ambos simplificam interfaces, mas Mediator é bidirecional
- **[Singleton](../../creational/singleton/)**: Mediator frequentemente é implementado como Singleton

### Alternativos
- **[Observer](../observer/)**: Mediator centraliza comunicação vs. Observer que é distribuído
- **[Chain of Responsibility](../chains/)**: Mediator tem controle central vs. cadeia distribuída

## Prós e Contras

### Prós ✅
- **Baixo acoplamento**: Objetos não se conhecem diretamente
- **Centralização**: Lógica de interação fica em um lugar
- **Reutilização**: Componentes podem ser reutilizados em outros contextos
- **Controle**: Fácil modificar comportamento das interações
- **Single Responsibility**: Cada classe tem responsabilidade bem definida

### Contras ❌
- **Complexidade do mediador**: Pode se tornar muito complexo
- **Ponto único de falha**: Se mediador falha, todo sistema para
- **Performance**: Indireção pode impactar performance
- **God Object**: Mediador pode virar um objeto que sabe demais

## Quando Usar
- Quando objetos se comunicam de forma complexa e bem definida
- Para reduzir dependências entre classes que se comunicam
- Quando você quer reutilizar componentes em diferentes contextos
- Para centralizar lógica de controle complexa
- Quando mudanças em um objeto requerem mudanças em vários outros
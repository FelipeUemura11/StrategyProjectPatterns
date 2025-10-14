# Sistema de Combate - Padrão Strategy

Este projeto implementa um sistema de combate usando o padrão Strategy, onde personagens podem equipar diferentes armas com efeitos especiais únicos.

## Características do Sistema

### Padrão Strategy Implementado
- **Interface Arma**: Define o comportamento comum de todas as armas
- **Estratégias Concretas**: Cada arma implementa sua própria estratégia de combate
- **Contexto**: Personagens usam diferentes estratégias (armas) dinamicamente



### Sistema de Batalha Interativo
- Turnos alternados entre combatentes
- Troca de armas durante a batalha
- Aplicação automática de efeitos especiais
- Sistema de status effects (sangramento, queimadura, atordoamento)


### Padrão Strategy em Ação

1. **Interface Arma**: Define métodos comuns para todas as armas
2. **Implementações**: Cada arma tem sua própria lógica de efeitos especiais
3. **Contexto**: Personagens podem trocar armas dinamicamente
4. **Polimorfismo**: O mesmo método `atacar()` se comporta diferente para cada arma

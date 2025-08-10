# Sistema de Envio de Mensagens - Padrões de Projeto

## Problema Proposto

Atualmente, aplicações de diversas plataformas como web e mobile possuem recursos de envio de mensagens por diferentes meios como: email, sms, WhatsApp, notificações push, etc.

**Requisitos:**
- Trocar a forma de envio de mensagens por outra
- Alternar entre diferentes formas
- Não escrever `if()` em todos os locais onde precisa definir qual classe será instanciada
- Encapsular o processo de decisão de qual classe instanciar

## Padrão de Projeto Utilizado

### Factory Method + Strategy Pattern

Para resolver este problema, foi implementado uma **combinação dos padrões Factory Method e Strategy**:

#### 1. Factory Method (Padrão Principal)
- **Classe:** `MessageServiceFactory`
- **Responsabilidade:** Encapsular a lógica de criação dos serviços de mensagem
- **Benefícios:**
  - Elimina `if()` statements espalhados pelo código
  - Centraliza a decisão de qual classe instanciar
  - Permite extensibilidade sem modificar código existente
  - Facilita testes e manutenção

#### 2. Strategy Pattern (Padrão Complementar)
- **Interface:** `MessageService`
- **Estratégias:** `Email`, `Sms`, `WhatsApp`
- **Responsabilidade:** Permitir troca de algoritmos em tempo de execução
- **Benefícios:**
  - Flexibilidade para trocar estratégias dinamicamente
  - Injeção de dependência
  - Desacoplamento entre cliente e implementações


## Saída da Execução

```
Enviando WhatsApp para Ermeson ((63) 981201914): Aproveite as promoções de natal, Ermeson! Contato: (63) 981201914 / ermeson.balbinot@gmail.com
Enviando Email para Ermeson <ermeson.balbinot@gmail.com>: Olá Ermeson, seu cupom exclusivo está no seu email: ermeson.balbinot@gmail.com
Enviando SMS para Ermeson ((63) 981201914): Cupom SMS para Ermeson: NATAL15
Enviando Push para Ermeson: Notificação Push: oferta relâmpago, Ermeson!
```

## Por que Factory Method + Strategy?

### Factory Method
- **Ideal para criação de objetos** quando a lógica de criação é complexa
- **Elimina dependências** entre cliente e implementações concretas
- **Permite extensibilidade** sem modificar código existente

### Strategy Pattern
- **Complementa o Factory** permitindo troca dinâmica de comportamentos
- **Facilita testes** através de injeção de dependência
- **Mantém flexibilidade** para diferentes cenários de uso

## Conclusão

A combinação **Factory Method + Strategy** é a solução ideal para este problema porque:

1. **Resolve completamente** todos os requisitos propostos
2. **Oferece máxima flexibilidade** para trocar estratégias
3. **Mantém o código limpo** sem `if()` statements espalhados
4. **Permite extensibilidade** futura sem quebrar código existente
5. **Facilita manutenção** e testes

Esta implementação demonstra como padrões de projeto podem resolver problemas complexos de forma elegante e sustentável.

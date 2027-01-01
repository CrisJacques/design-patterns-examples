# Exemplos de Padrões de Projeto em Java

[![Java](https://img.shields.io/badge/linguagem-Java-orange?logo=openjdk)](https://www.java.com/)
[![Status](https://img.shields.io/badge/status-em%20constru%C3%A7%C3%A3o-yellow)](#)
[![Curso na Udemy](https://img.shields.io/badge/curso-Udemy-a435f0?logo=udemy&logoColor=white)](https://www.udemy.com/course/padroes-de-projeto-em-java-na-pratica/)

Repositório de exemplos práticos de padrões de projeto implementados em Java, organizados para facilitar o estudo e a execução de cada caso.

> **Status:** projeto em construção. Novos exemplos e melhorias poderão ser adicionados ao longo do tempo.

## Sobre o projeto

Os exemplos deste repositório são baseados no curso **[Padrões de Projeto em Java na Prática](https://www.udemy.com/course/padroes-de-projeto-em-java-na-pratica/)**. O código demonstra aplicações dos padrões em cenários simples, com classes de exemplo e descrições junto às implementações.

## Exemplos disponíveis

| Categoria | Padrão | Package | Exemplos |
| --- | --- | --- | --- |
| Criacional | Builder | `builder` | - Construção clássica de refeições com builders e classe diretora (`classic`)<br/> - Construção com Builder genérico e fluent API (`fluent`)<br/> - Construção funcional com Builder interno e refeição imutável (`functional`) |
| Criacional | Factory Method | `factory` | - Criação clássica de iPhones, com uma Factory por modelo (`classic`)<br/> - Criação simplificada de iPhones, com uma Factory por geração (`halfSimple`)<br/> - Criação centralizada de iPhones com Simple Factory (`simple`) |
| Criacional | Singleton | `singleton.connectionPool` | - Pool limitado a duas conexões implementado com Singleton (`singleton`)<br/> - Pool com estado compartilhado entre instâncias via Monostate (`monostate`); em ambos, a terceira consulta não obtém conexão enquanto as duas primeiras não forem devolvidas |
| Criacional | Abstract Factory | `abstractfactory` | - Criação de iPhones com regras de país e produtos relacionados (`apple`)<br/> - Criação de serviços de aplicação com diferentes implementações de infraestrutura (`app/service`) |
| Comportamental | Chain of Responsibility | `chain` | - Dispensador de cédulas (`billsDispenser`)<br/> - Fluxo de criação de usuário (`process`) |
| Comportamental | Command | `command` | - Comandos para controle de luzes com Alexa (`alexa`)<br/> - Execução e reversão de migrations (`migration`) |
| Comportamental | Iterator | `iterator` | - Listagem e sumarização de produtos de um carrinho (`cart`)<br/> - Busca de canais de televisão (`tvChannel`) |
| Comportamental | Observer | `observer` | - Notificação da chegada do aniversariante para interessados em uma festa (`party`)<br/> - Atualização de labels em uma interface gráfica a partir de cliques em botões (`swing`) |
| Comportamental | Strategy | `strategy` | - Operações matemáticas configuráveis (`calc`)<br/> - Gerador de pessoas com combinações de estratégias de alimentação, transporte e trabalho (`person`) |
| Comportamental | Template Method | `template` | - Persistência de dados com etapas comuns e pontos de personalização (`persist`)<br/> - Seleção da melhor oferta de um e-commerce entre diferentes regras (`sales`) |
| Estrutural | Adapter | `adapter` | - Compatibilização entre portas HDMI e VGA, com adaptadores de objeto e de classe (`tvPort`)<br/> - Aplicação do padrão Adapter em arquitetura hexagonal, com ports e adaptadores externos (`hexagonal`) |
| Estrutural | Decorator | `decorator` | - Café com opções de leite e dose dupla, sem criar subclasses para cada combinação (`coffeeShop`) |
| Estrutural | Facade | `facade` | - Central de atendimento com cliente isolado do domínio, dependendo apenas da fachada (`callCenter/isolated`)<br/> - Central de atendimento com cliente dependendo do domínio e da fachada (`callCenter/withDomain`) |
| Estrutural | Proxy | `proxy` | - Banco e ATM com controle das operações permitidas pelo caixa eletrônico (`bank`)<br/> - Carregamento de recursos com controle de acesso, lazy loading e cache (`remoteResource`) |

Cada exemplo inclui uma classe `Client` com método `main`, que pode ser executada para observar o padrão em funcionamento. As descrições estão nos arquivos `ExampleDescription.md` correspondentes.

## Estrutura

```text
creational-patterns/
└── src/main/java/br/com/examples/
    ├── abstractfactory/
    │   ├── app/
    │   │   └── service/
    │   └── apple/
    ├── builder/
    │   ├── classic/
    │   ├── fluent/
    │   └── functional/
    ├── factory/
    │   ├── classic/
    │   ├── halfSimple/
    │   └── simple/
    └── singleton/
        └── connectionPool/
            ├── singleton/
            └── monostate/

behavioral-patterns/
└── src/main/java/br/com/examples/
    ├── chain/
    │   ├── billsDispenser/
    │   └── process/
    ├── command/
    │   ├── alexa/
    │   └── migration/
    ├── iterator/
    │   ├── cart/
    │   └── tvChannel/
    ├── observer/
    │   ├── party/
    │   │   ├── observers/
    │   │   └── subject/
    │   └── swing/
    ├── strategy/
    │   ├── calc/
    │   └── person/
    └── template/
        ├── persist/
        │   └── models/
        └── sales/
            ├── model/
            └── service/
                └── template/

structural-patterns/
└── src/main/java/br/com/examples/
    ├── adapter/
    │   ├── hexagonal/
    │   └── tvPort/
    ├── decorator/
    │   └── coffeeShop/
    ├── facade/
    │   └── callCenter/
    │       ├── isolated/
    │       └── withDomain/
    └── proxy/
        ├── bank/
        └── remoteResource/
```

## Como executar

1. Instale um JDK compatível com o código do projeto.
2. Abra o repositório no IntelliJ IDEA. Os diretórios `creational-patterns/src/main/java`, `behavioral-patterns/src/main/java` e `structural-patterns/src/main/java` estão configurados como raízes de código-fonte.
3. Abra uma das classes `Client` abaixo e execute o método `main`.

Classes de entrada:

- `br.com.examples.abstractfactory.apple.Client`
- `br.com.examples.abstractfactory.app.service.Client`
- `br.com.examples.builder.classic.Client`
- `br.com.examples.builder.fluent.Client`
- `br.com.examples.builder.functional.Client`
- `br.com.examples.factory.classic.Client`
- `br.com.examples.factory.halfSimple.Client`
- `br.com.examples.factory.simple.Client`
- `br.com.examples.singleton.connectionPool.singleton.Client`
- `br.com.examples.singleton.connectionPool.monostate.Client`
- `br.com.examples.chain.billsDispenser.Client`
- `br.com.examples.chain.process.Client`
- `br.com.examples.command.alexa.Client`
- `br.com.examples.command.migration.Client`
- `br.com.examples.iterator.cart.Client`
- `br.com.examples.iterator.tvChannel.Client`
- `br.com.examples.observer.party.Client`
- `br.com.examples.observer.swing.Client`
- `br.com.examples.strategy.calc.Client`
- `br.com.examples.strategy.person.Client`
- `br.com.examples.template.persist.Client`
- `br.com.examples.template.sales.Client`
- `br.com.examples.adapter.tvPort.Client`
- `br.com.examples.adapter.hexagonal.Client`
- `br.com.examples.decorator.coffeeShop.Client`
- `br.com.examples.facade.callCenter.isolated.Client`
- `br.com.examples.facade.callCenter.withDomain.Client`
- `br.com.examples.proxy.bank.Client`
- `br.com.examples.proxy.remoteResource.Client`

No código Java, cada classe está organizada em um `package` correspondente ao exemplo, por exemplo: `package br.com.examples.strategy.calc;`.

O projeto não utiliza Maven ou Gradle; os exemplos usam as bibliotecas padrão do Java.

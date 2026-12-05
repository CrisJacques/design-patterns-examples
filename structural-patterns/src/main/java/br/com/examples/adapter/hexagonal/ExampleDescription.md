## Exemplo 2: Implementação do padrão Adapter - Uso do Adapter em Arquitetura Hexagonal

### Descrição:
- Este exemplo demonstra como os adapters podem ser usados dentro da arquitetura hexagonal (ports & adapters). Aqui a 
implementação dos adapters é um pouco diferente do mostrado no exemplo 1 (em que era feita a compatibilização de 
interfaces), mas ainda assim são considerados adapters.
- Basicamente, o core da aplicação disponibiliza ports (ou seja, interfaces para comunicação com o mundo exterior), e os
adapters serão classes que implementarão essas interfaces, fornecendo comunicação com elementos externos (bancos de 
dados, tópicos do Kafka, etc).
- Esta aplicação simula um sistema de cadastro de usuários, com uma simulação de API Rest que faz cadastro e consulta.

### Classes envolvidas:
- Pacote `core`: classes que pertencem ao core da aplicação (entidades e casos de uso). Não possuem nenhuma dependência 
do mundo externo. Para comunicação com o mundo exterior, expõe a porta `UserRepository`. O adapter será uma classe
concreta que irá implementar essa interface e prover o acesso a dados (provavelmente de um banco de dados, mas isso não
importa para o core da aplicação).
- Pacote `adapters`: classes que provêm os adapters para comunicação com o mundo externo:
    - `UserRest`: Controller Rest para que a aplicação possa receber requests.
    - `UserMemoryDatabaseAdapter`: Implementação da interface `UserRepository` (porta fornecida pelo core), que provê 
acesso a dados de um banco em memória.
- `Client`: classe principal da aplicação, que exercita o controller Rest de diversas formas.

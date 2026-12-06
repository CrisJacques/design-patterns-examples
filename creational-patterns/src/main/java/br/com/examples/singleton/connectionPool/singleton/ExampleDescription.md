## Exemplo 1: Implementação do padrão Singleton - Pool de Conexões com banco de dados

### Descrição:
- Este exemplo trata do uso do padrão Singleton para implementar um Pool de Conexões com um banco de dados.
- Como a criação de conexões com banco de dados demora um certo tempo e consome recursos, é vantajoso criar um Pool com
um determinado número de conexões já prontas e ir disponibilizando para quem precisar, ao invés de fechar e abrir
conexões com o banco de dados a todo momento. Tais conexões vão indo e voltando para o Pool, permitindo seu reuso
inúmeras vezes. Assim que o cliente termina de usar a conexão, ele deve devolvê-la ao Pool, para evitar que as conexões
do Pool se esgotem em algum momento.
- O padrão Singleton encaixa muito bem com este caso, porque ele permite que apenas uma única instância de uma classe 
seja criada e que exista um ponto de acesso global a ela. É interessante que seja criado apenas um único Pool de Conexões
para servir toda a aplicação, para evitar problemas relativos a abertura de um número ilimitado de conexões com o banco 
de dados.
- O estado do objeto fornecido pelo Singleton é mutável (neste exemplo, o número de conexões livres e em uso muda a todo
momento, conforme os clientes vão usando as conexões e devolvendo-as para o Pool).
- Desvantagens do padrão Singleton:
  - Ele não possibilita trabalhar com interfaces, temos que sempre trabalhar com classes concretas. Isso ocorre porque o
principal método dele (o `getInstance()`) deve ser estático, e não podemos colocar métodos estáticos em interfaces.
  - Ele viola o `S` do `SOLID`, pois o Singleton tem mais de uma responsabilidade: instanciar o objeto e fazer o 
gerenciamento dele.
- Porém, uma vantagem do padrão Singleton é que ele deixa bem claro que estamos usando uma instância única de uma classe,
ou seja, um conteúdo compartilhado e mutável, através do uso do método `getInstance()`, já que nunca usamos new(). Já no
Monostate, não fica claro que estamos criando objetos que usam um estado compartilhado, pois instanciamos a classe 
normalmente, o que pode dar a falsa impressão de que cada objeto tem o seu estado independente dos demais, como costuma 
ser com classes "normais".
- A escolha de usar o padrão Singleton sempre deve ser feita com muito cuidado. Não é que o padrão em si seja ruim, mas
em vários casos não é necessário (e nem adequado) ter dados mutáveis de escopo global na aplicação, pois isso pode levar
a uma série de comportamentos inesperados. O ideal é que o escopo de dados mutáveis seja o menor possível dentro da 
aplicação, justamente para reduzir a chance de acontecer comportamentos inesperados. Porém, existirão casos em que isso
vai fazer sentido (como o exemplo do Pool de Conexões mostrado aqui e também o exemplo do tema de aplicação, que é o
padrão visual que toda a aplicação deve seguir).

### Classes envolvidas:
- `ConnectionPool`: Singleton que implementa o Pool de Conexões. Possui construtor privado, que é acionado dentro da 
própria classe para garantir a criação de uma única instância. Tal instância é fornecida a quem precisar a partir do 
método estático `getInstance()`.
- `Connection`: Classe que representa uma conexão com o banco de dados. O Pool de Conexões conterá uma lista de objetos
desta classe.
- `Client`: Classe que simula uma aplicação consumindo conexões do Pool até se esgotarem. Ela utiliza a instância única
do Pool de Conexões, e vai pegando conexões para fazer as suas queries.

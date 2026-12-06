## Exemplo 2: Implementação do padrão Monostate (alternativa ao Singleton) - Pool de Conexões com banco de dados

### Descrição:
- Este exemplo trata do uso do padrão Monostate para implementar um Pool de Conexões com um banco de dados.
- Como a criação de conexões com banco de dados demora um certo tempo e consome recursos, é vantajoso criar um Pool com
um determinado número de conexões já prontas e ir disponibilizando para quem precisar, ao invés de fechar e abrir
conexões com o banco de dados a todo momento. Tais conexões vão indo e voltando para o Pool, permitindo seu reuso
inúmeras vezes. Assim que o cliente termina de usar a conexão, ele deve devolvê-la ao Pool, para evitar que as conexões
do Pool se esgotem em algum momento.
- Tanto o padrão Monostate quanto o padrão Singleton encaixam muito bem com este caso, mas de formas diferentes:
  - O padrão Singleton permite que apenas uma única instância de uma classe seja criada e que exista um ponto de acesso
global a ela. É interessante que seja criado apenas um único Pool de Conexões para servir toda a aplicação, para evitar 
problemas relativos a abertura de um número ilimitado de conexões com o banco de dados.
  - Já o padrão Monostate não impede a criação de várias instâncias da classe, mas faz com que todos os objetos criados 
compartilhem o mesmo estado, pois todos os atributos da classe são estáticos. O resultado final prático é o mesmo do 
Singleton, conseguimos limitar a quantidade de conexões criadas no banco de dados e disponibilizar para toda a aplicação.
- O estado do objeto fornecido tanto pelo Monostate quanto pelo Singleton é mutável (neste exemplo, o número de conexões
livres e em uso muda a todo momento, conforme os clientes vão usando as conexões e devolvendo-as para o Pool).
- Vantagem do padrão Monostate: permite trabalhar com interfaces, pois não há métodos estáticos obrigatórios na classe,
ao contrário do Singleton, que pelo fato de ter o método estático obrigatório `getInstance()` impede de trabalhar com
interfaces.
- Desvantagem do padrão Monostate: não fica claro ao ler o código do cliente que os ConnectionPool que estamos criando 
utilizam o mesmo estado compartilhado, isso está implícito, e tudo o que está implícito pode gerar confusão. Como a 
classe é instanciada normalmente, dá a falsa impressão de que cada objeto tem seu estado independente dos demais.

### Classes envolvidas:
- `ConnectionPool`: Monostate que implementa o Pool de Conexões. Possui construtor público, permitindo a criação de um
número ilimitado de objetos. Porém, todos esses objetos irão compartilhar o mesmo estado, pois todos os atributos da 
classe são estáticos. Possui um bloco de inicialização estática, que roda apenas uma vez, quando a classe é carregada.
- `Connection`: Classe que representa uma conexão com o banco de dados. O Pool de Conexões conterá uma lista de objetos
desta classe.
- `Client`: Classe que simula uma aplicação consumindo conexões do Pool até se esgotarem. A cada chamada, é criada uma 
nova instância do Pool de Conexões, mas como todos os objetos compartilham o mesmo estado, o Pool em si é o mesmo.

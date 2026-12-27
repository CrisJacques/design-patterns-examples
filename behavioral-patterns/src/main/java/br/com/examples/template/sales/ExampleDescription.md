# Uso do design pattern Template Method - exemplo 2: Escolha da melhor oferta em um e-commerce
- Este exemplo trata da escolha da melhor oferta para um cliente comparando as ofertas aplicáveis e escolhendo a que resulta no menor preço final em um e-commerce.
- Cada tipo de oferta tem suas regras de aplicabilidade e o percentual de desconto que proverá ao cliente. Porém, todos os tipos de oferta tem coisas em comum, ou seja, os pontos abaixo funcionam de forma idêntica para todos:
  - Fórmula de cálculo da taxa de entrega;
  - Fórmula de cálculo do somatório de preço dos produtos;
  - Fórmula de cálculo do preço total dos produtos aplicando a oferta.
- Essas 3 fórmulas de cálculo foram movidas para a classe base. Além disso, dentro dela existem dois métodos abstratos, os quais cada classe filha deverá implementar:
  - Definir as regras de aplicabilidade da oferta;
  - Calibração das variáveis.
- Esses dois métodos são justamente o que diferencia uma oferta da outra.

## Classes envolvidas:
- `BestOfferTemplate`: classe base que define os métodos comuns a todos os tipos de oferta, e que possui os dois métodos abstratos para que cada classe de oferta implemente o seu comportamento específico.
- `BigCartDiscounts`, `Black Friday`, `CategoryDiscounts`, `FreeDelivery`, `RegularPrice`, `SpecialClient`: classes filhas, onde cada uma representa um tipo de oferta e implementa as suas regras específicas.
- `Buyer`, `Cart`, `Category`, `Product`: classes de domínio, necessárias para o funcionamento do e-commerce.
- `BestOfferService`: classe responsável por calcular a melhor oferta, comparando as ofertas disponíveis para cada cliente e selecionando a que resultar no menor preço final.
- `Client`: classe principal, que demonstra o uso da seleção da melhor oferta para vários clientes em vários cenários.
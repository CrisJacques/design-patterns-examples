## Implementação do padrão Observer - Exemplo 2 - Interfaces gráficas
### Descrição:
- Uma aplicação muito comum do padrão Observer ocorre em interfaces gráficas, onde um evento de interesse (por exemplo, o clique em um botão) deve acionar certos comportamentos (mudar textos na tela, fechar a janela, etc).
- Neste exemplo, é criada uma pequena interface gráfica usando a biblioteca Swing, contendo 2 botões e 3 labels. Basicamente, os labels devem mudar seu texto a cada clique no botão correspondente. Neste caso, os botões são os Publishers (Subjects) e os Labels são os Subscribers (Observers).
- Como a biblioteca Swing possui toda a implementação base do padrão Observer (pois ela própria se baseia neste padrão), só o que precisamos fazer é estabelecer a relação entre Publishers e Subscribers e definir o que deve acontecer quando o evento de interesse ocorrer.

### Classes envolvidas:
- `Button`: classe que representa os botões da interface. Dentro dela há a chamada ao método `addActionListener()`, que é um método da classe `JButton` do Swing. Dentro dessa chamada, é estabelecido o que deve acontecer quando o botão for clicado (neste caso, será chamado o método `increment()` em todos os subscribers inscritos).
- `Label`: classe que representa os labels da interface. Dentro dela, há a implementação do método `increment()` que determina o que deve acontecer a cada clique do botão (no caso, incrementar em 1 unidade o valor numérico mostrado no texto do label).
- `Client`: classe principal da aplicação, que monta a estrutura da interface gráfica e conecta os publishers (botões) aos subscribers (labels).
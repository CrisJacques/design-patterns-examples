## Exemplo 1: Implementação do padrão Adapter - Monitor VGA se conectando a um computador com porta HDMI

### Descrição:
- Este exemplo é uma analogia com o mundo real para explicar o funcionamento do padrão Adapter: temos um computador
que pode naturalmente se conectar a uma TV porque ela implementa a interface HDMI, que é esperada pelo computador. Porém,
para que o computador consiga se comunicar com um monitor antigo, que implementa a interface VGA, será necessário usar 
um adaptador de VGA para HDMI.

### Classes envolvidas:
- `HDMIToOldMonitorAdapter`: adaptador de classe, que herda de `OldMonitor` e implementa a interface `HDMI`.
- `HDMIToVGAAdapter`: adaptador de objeto, que implementa a interface `HDMI` e recebe um objeto que implementa `VGA`
como dependência. Adaptadores de objeto são em geral mais usados, já que utilizam composição, que costuma ser mais 
interessante do que herança.
- `Computer`: classe que representa o computador, que possui uma dependência que deve implementar a interface HDMI.
- `OldMonitor`: classe que representa um monitor antigo, que implementa a interface VGA, que é incompatível com o que o 
computador espera.
- `TV`: classe que representa a TV, que implementa a interface HDMI, sendo naturalmente compatível com o computador.
- `HDMI`: interface que possui os métodos para enviar imagem e som.
- `VGA`: interface que apenas possui método para enviar imagem.
- `Client`: classe que demonstra o uso do adaptador de objeto e do adaptador de classe, mencionados acima.

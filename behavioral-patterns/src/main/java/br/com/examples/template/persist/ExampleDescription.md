# Uso do design pattern Template Method - exemplo 1: Persistência de dados
- Este exemplo trata do uso do design pattern Template Method para modelar um sistema de persistência de dados. A classe base possui comportamentos padrão para todas as classes de persistência, mas traz um método abstrato e vários métodos de implementação vazia, para permitir às classes filhas personalizarem algumas partes dos comportamentos.
- A classe base define os passos do algoritmo a ser seguido ao salvar o registro, mas permitindo às classes filhas que implementem ou modifiquem o comportamento desses passos.
- Essa abordagem evita duplicação de código, ao trazer para a classe base comportamentos que se repetem em várias classes de persistência de dados.

## Classes envolvidas:
- `ModelPersist`: classe abstrata que traz o algoritmo para salvar registros, mas permite às classes filhas que personalizem o comportamento dos passos desse algoritmo.
- `UserModel`: exemplo de classe filha, que personaliza o comportamento de alguns métodos da classe base.
- `Client`: classe principal, que mostra exemplos de uso da classe `UserModel`.
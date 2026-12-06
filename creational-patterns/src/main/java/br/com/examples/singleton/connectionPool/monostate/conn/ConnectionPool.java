package br.com.examples.singleton.connectionPool.monostate.conn;

import java.util.ArrayList;
import java.util.List;

/**
 * Implementação do padrão Monostate: aqui o construtor é público, ou seja, podem ser criadas quantas instâncias
 * quisermos de ConnectionPool, mas todas elas compartilham do mesmo estado (por isso o nome Monostate). Isso ocorre
 * porque todos os atributos desta classe são estáticos (ver linhas 12 e 13), ou seja, seus valores são compartilhados
 * entre todas as instâncias desta classe.
 *
 * A vantagem deste padrão em relação ao Singleton é que o Monostate permite trabalhar com interfaces, ou seja, é
 * possível criar uma interface de Pool de Conexões e ter diversas implementações diferentes.
 */
public class ConnectionPool {
	public final static int POOL_SIZE = 2;
	private static List<Connection> connectionsPool;

	/**
	 * Inicializando o estado compartilhado: O bloco static { ... } é um inicializador estático: o Java executa seu
	 * conteúdo uma única vez, quando a classe ConnectionPool é carregada, antes de ela ser usada.
	 *
	 * Neste caso, ele exibe a mensagem, cria a lista connectionsPool e adiciona POOL_SIZE conexões a ela. Como a lista
	 * é estática, ela é compartilhada por todas as instâncias de ConnectionPool; o bloco não é executado a cada criação
	 * de objeto.
	 */
	static {
		System.out.println("Creating Connection Pool");
		connectionsPool = new ArrayList<Connection>();
		for(int i = 0; i < POOL_SIZE; i++) {
			connectionsPool.add(new Connection());
		}
	}
	
	public ConnectionPool() {
		System.out.println("New instance of Connection Pool");
	}

	/**
	 * Fornece uma conexão, caso exista alguma disponível, e marca como em uso
	 */
	public Connection getConnection() {
		Connection avaiable = null;
		for(Connection conn: connectionsPool) {
			if(!conn.isInUse()) {
				avaiable = conn;
				break;
			}
		}
		if(avaiable == null) {
			System.out.println("No Connections avaiable");
			return null;
		}
		avaiable.setInUse(true);
		return avaiable;
	}

	/**
	 * Marca a conexão como não mais em uso, para que possa ser fornecida futuramente
	 */
	public void leaveConnection(Connection conn) {
		conn.setInUse(false);
	}
}

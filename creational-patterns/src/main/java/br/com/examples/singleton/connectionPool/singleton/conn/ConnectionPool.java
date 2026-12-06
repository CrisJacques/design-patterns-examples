package br.com.examples.singleton.connectionPool.singleton.conn;

import java.util.ArrayList;
import java.util.List;

public class ConnectionPool {
	/**
	 * Aqui é criada a única instância desta classe. Ela será fornecida ao mundo exterior pelo método getInstance(). Ou
	 * seja, quando a classe é instanciada dentro da própria classe, já é um indicativo de que está sendo implementado
	 * o padrão Singleton.
	 */
	private static ConnectionPool singleton = new ConnectionPool();
	public final static int POOL_SIZE = 2;
	private List<Connection> connectionsPool;

	/**
	 * Este método é responsável por fornecer um ponto de acesso global à instância única desta classe. Deve ser sempre
	 * estático, assim como o singleton em si (ver linha 7)
	 */
	public static ConnectionPool getInstance() {
		return singleton;
	}

	/**
	 * Uma das características principais do padrão Singleton é o fato de o construtor da classe ser privado, o que
	 * impede que a classe possa ser instanciada em outros pontos do código. Outra característica fundamental é que esse
	 * construtor é acionado dentro da própria classe (ver linha 7).
	 */
	private ConnectionPool() {
		System.out.println("Creating Connection Pool");
		connectionsPool = new ArrayList<Connection>();
		for(int i = 0; i < POOL_SIZE; i++) {
			connectionsPool.add(new Connection());
		}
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

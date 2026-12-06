package br.com.examples.singleton.connectionPool.singleton;

import br.com.examples.singleton.connectionPool.singleton.conn.Connection;
import br.com.examples.singleton.connectionPool.singleton.conn.ConnectionPool;

/**
 * Classe que demonstra o uso do Singleton do Pool de Conexões. Observe que o método doQuery3() vai falhar porque os
 * métodos doQuery1() e doQuery2() apenas pegaram uma conexão do Pool, sem devolvê-la após o final do processamento.
 * Como o Pool tem 2 conexões disponíveis, a terceira query não poderá ser executada por falta de conexão disponível.
 */
public class Client {
	public static void doQuery1() {
		ConnectionPool pool = ConnectionPool.getInstance(); // Pega a única instância, não cria uma nova
		Connection conn = pool.getConnection();
		if(conn != null)
			conn.query("SELECT * FROM A1");
	}
	
	public static void doQuery2() {
		ConnectionPool pool = ConnectionPool.getInstance(); // Pega a única instância, não cria uma nova
		Connection conn = pool.getConnection();
		if(conn != null)
			conn.query("SELECT * FROM A2");
	}
	
	public static void doQuery3() {
		ConnectionPool pool = ConnectionPool.getInstance(); // Pega a única instância, não cria uma nova
		Connection conn = pool.getConnection();
		if(conn != null)
			conn.query("SELECT * FROM A3");
	}

	public static void main(String[] args) throws InterruptedException {
		System.out.println("Connection Pool Size: " + ConnectionPool.POOL_SIZE);
		int pool = ConnectionPool.POOL_SIZE;
		System.out.println(pool);
		doQuery1();
		doQuery2();
		doQuery3(); // Vai falhar porque doQuery1() e doQuery2() não devolveram suas conexões para o Pool.
	}
}

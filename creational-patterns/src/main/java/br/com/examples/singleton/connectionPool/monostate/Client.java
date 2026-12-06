package br.com.examples.singleton.connectionPool.monostate;

import br.com.examples.singleton.connectionPool.monostate.conn.Connection;
import br.com.examples.singleton.connectionPool.monostate.conn.ConnectionPool;

/**
 * Classe que demonstra o uso do Monostate do Pool de Conexões. Observe que o método doQuery3() vai falhar porque os
 * métodos doQuery1() e doQuery2() apenas pegaram uma conexão do Pool, sem devolvê-la após o final do processamento.
 * Como o Pool tem 2 conexões disponíveis, a terceira query não poderá ser executada por falta de conexão disponível.
 *
 * Aqui, está sendo instanciado um novo ConnectionPool a cada execução de query. Como a lista de conexões do Pool é
 * um atributo estático, todas as instâncias dessa classe compartilham esse estado. O resultado prático final é o
 * mesmo do padrão Singleton, ou seja, conseguimos ter uma quantidade limitada e conhecida de conexões criadas no
 * banco de dados.
 */
public class Client {
	public static void doQuery1() {
		ConnectionPool pool = new ConnectionPool();
		Connection conn = pool.getConnection();
		if(conn != null)
			conn.query("SELECT * FROM A1");
	}
	
	public static void doQuery2() {
		ConnectionPool pool = new ConnectionPool();
		Connection conn = pool.getConnection();
		if(conn != null)
			conn.query("SELECT * FROM A2");
	}
	
	public static void doQuery3() {
		ConnectionPool pool = new ConnectionPool();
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
		doQuery3();
	}
}

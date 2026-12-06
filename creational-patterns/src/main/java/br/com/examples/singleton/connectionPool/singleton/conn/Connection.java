package br.com.examples.singleton.connectionPool.singleton.conn;

/**
 * Classe que representa uma conexão com o banco de dados. O Singleton que conterá o pool de conexões basicamente terá
 * uma lista de objetos desta classe
 */
public class Connection {
private boolean inUse;
	
	public Connection() {
		inUse = false;
	}
	
	public Object query(String sql) {
		System.out.println("Running '" + sql + "' in Connection " + this);
		return null;
	}
	
	boolean isInUse() {
		return inUse;
	}
	
	void setInUse(boolean status) {
		inUse = status;
	}
}

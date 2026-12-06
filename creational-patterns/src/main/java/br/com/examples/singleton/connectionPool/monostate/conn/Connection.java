package br.com.examples.singleton.connectionPool.monostate.conn;

/**
 * Classe que representa uma conexão com o banco de dados. Aqui é simplesmente uma classe comum. A implementação do
 * padrão Monostate está na classe ConnectionPool, que conterá uma lista de objetos Connection.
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

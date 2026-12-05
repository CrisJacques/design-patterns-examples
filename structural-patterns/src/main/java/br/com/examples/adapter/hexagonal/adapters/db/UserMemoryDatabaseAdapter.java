package br.com.examples.adapter.hexagonal.adapters.db;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import br.com.examples.adapter.hexagonal.core.model.User;
import br.com.examples.adapter.hexagonal.core.ports.UserRepository;

/**
 * Adapter que conecta a um banco de dados em memória
 */
public class UserMemoryDatabaseAdapter implements UserRepository {

	/**
	 * Simulação de um banco de dados em memória
	 */
	private Map<String, User> memoryUsers = new HashMap<String, User>(); 

	@Override
	public void save(User user) {
		memoryUsers.put(user.getEmail(), user);
	}

	@Override
	public List<User> getAll() {
		return new ArrayList<User>(memoryUsers.values());
	}

}

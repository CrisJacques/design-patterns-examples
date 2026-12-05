package br.com.examples.adapter.hexagonal.core.ports;

import java.util.List;

import br.com.examples.adapter.hexagonal.core.model.User;

/**
 * Port que a aplicação fornece para comunicação com o mundo externo (neste caso, para acesso a dados)
 */
public interface UserRepository {
	void save(User user);
	List<User> getAll();
}

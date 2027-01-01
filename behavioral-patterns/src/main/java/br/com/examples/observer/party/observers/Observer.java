package br.com.examples.observer.party.observers;

/**
 * Interface comum a todos os subscribers (observers). Todos os subscribers devem implementar o método update(), que
 * deve conter tudo o que deve acontecer quando o evento de interesse ocorrer.
 */
public interface Observer {
	void update(boolean status);
}

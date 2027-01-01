package br.com.examples.observer.party.subject;

import br.com.examples.observer.party.observers.Observer;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe abstrata para os Publishers, contendo a estrutura de notificações: lista de subscribers e método para
 * notificar os subscribers. Com isso, é possível ter vários Publishers na mesma aplicação, e todos seguirão a mesma
 * estrutura de notificações definida aqui.
 */
public abstract class Subject {
	/**
	 * Quaisquer classes que implementem a interface Observer podem se inscrever para receber notificações. Dessa
	 * forma, o Publisher não se acopla a nenhum dos subscribers.
	 *
	 * Por se tratar de uma lista, se um subscriber se inscrever duas vezes, ele será notificado duas vezes cada vez
	 * que o evento de interesse acontecer. Para evitar isso, basta fazer com que a lista de subscribers seja um Set,
	 * que não permite repetições.
	 */
	private List<Observer> observers = new ArrayList<Observer>();

	/**
	 * Método para inscrever novos subscribers
	 */
	public void add(Observer observer) {
		observers.add(observer);
	}

	/**
	 * Notifica todos os subscribers inscritos. Na prática, aciona o método que contém tudo o que deve ser executado
	 * quando o evento de interesse ocorrer (ou seja, o método update()). Cada subscriber tem sua própria
	 * implementação desse método, oriundo da interface Observer.
	 */
	public void notifyObservers(boolean status) {
		for(Observer o: observers) {
			o.update(status);
		}
	}
}

package br.com.examples.observer.party.observers;

/**
 * Subscriber (observer) que irá dar início à festa quando o evento de interesse acontecer (o marido chegar em casa).
 * A definição do evento de interesse está na classe do Publisher, pois esse evento pode ser de interesse de vários
 * subscribers. Lá, esse evento é representado pela mudança do atributo status.
 */
public class Wife implements Observer {
	
	public void partyTime() {
		System.out.println("Let´s Party! :D");
	}

	@Override
	public void update(boolean status) {
		if(status) {
			partyTime();
		} else {
			System.out.println("Hold!");
		}
	}
}

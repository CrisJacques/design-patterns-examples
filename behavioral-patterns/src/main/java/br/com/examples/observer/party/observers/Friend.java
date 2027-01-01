package br.com.examples.observer.party.observers;

/**
 * Subscriber (observer) que irá entregar o presente quando o evento de interesse acontecer (o amigo chegar em casa).
 * A definição do evento de interesse está na classe do Publisher, pois esse evento pode ser de interesse de vários
 * subscribers. Lá, esse evento é representado pela mudança do atributo status.
 */
public class Friend implements Observer {
	
	public void sendGift() {
		System.out.println("Look, I bought your favorite beer!");
	}

	@Override
	public void update(boolean status) {
		if(status) {
			sendGift();
		} else {
			System.out.println("Sleep...");
		}
	}
}

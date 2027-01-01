package br.com.examples.observer.party;

import br.com.examples.observer.party.observers.Friend;
import br.com.examples.observer.party.observers.Wife;
import br.com.examples.observer.party.subject.Doorman;

public class Client {

	public static void main(String[] args) {
		/**
		 * Publisher, ou seja, quem vai notificar os subscribers quando o evento de interesse acontecer.
		 */
		Doorman doorman = new Doorman();

		/**
		 * Inscrevendo Wife e Friend na lista de subscribers de Doorman, para que ele possa avisá-los quando o evento
		 * de interesse acontecer (ou seja, o status se tornar true).
		 */
		doorman.add(new Wife());
		doorman.add(new Friend());
		
		System.out.println("Husband is comming");

		/**
		 * Nesse momento, será disparado o método update() de Wife e de Friend
		 */
		doorman.setStatus(true);
	}
}

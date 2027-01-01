package br.com.examples.observer.party.subject;

/**
 * Publisher a ser usado neste exemplo. Pelo fato de extender a classe abstrata Subject, não precisa implementar a
 * estrutura de notificações, ele vai herdar isso da classe base.
 */
public class Doorman extends Subject {
	private boolean status = false;
	
	public boolean getStatus() {
		return this.status;
	}

	/**
	 * Só vai notificar os subscribers se o seu status realmente mudar
	 */
	public void setStatus(boolean newStatus) {
		if(newStatus != status){
			this.status = newStatus;
			notifyObservers(newStatus);
		}
	}
}

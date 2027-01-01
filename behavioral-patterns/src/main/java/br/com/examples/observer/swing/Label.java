package br.com.examples.observer.swing;

import javax.swing.*;
import java.awt.*;

/**
 * Neste exemplo, os subscribers (observers) serão os labels, que terão seu texto alterado a cada clique no botão
 * correspondente (quem conecta os subscribers aos publishers é a classe Client).
 */
public class Label extends JLabel {
	private static final long serialVersionUID = -6974338600947333550L;
	
	private int count;
	private String text;
	
	public Label(String text) {
		super(text);
		this.count = 0;
		this.text = text;
		
		setFont(new Font(getFont().getName(), Font.BOLD, 30));
		increment();
	}

	/**
	 * Método que será chamado quando o evento de interesse (ou seja, o clique no botão) ocorrer.
	 */
	public void increment() {
		setText(String.format("%s (%d)", text, count));
		count++;
	}
}

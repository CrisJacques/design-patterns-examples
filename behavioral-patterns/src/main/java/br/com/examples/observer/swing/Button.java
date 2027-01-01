package br.com.examples.observer.swing;

import javax.swing.*;

/**
 * Classe do publisher (subject), que irá acionar o método increment() dos subscribers (observers) cada vez que o
 * botão for clicado.
 */
public class Button extends JButton {
    private static final long serialVersionUID = -6974338600947333550L;

    public Button(String text, Label... labels) {
        super(text);

        /**
         * Cada vez que o botão for clicado, será chamado o método increment() dos labels correspondentes. Aqui temos
         * um exemplo de aplicação do padrão Observer dentro do contexto de interfaces gráficas. Toda a estrutura do
         * padrão já está implementada na biblioteca Swing, só precisamos dizer o que deve acontecer quando o evento
         * de interesse (neste caso, o clique no botão) ocorrer.
         *
         * Neste exemplo, o publisher é o Button e os subscribers são os objetos Label, que terão seu texto alterado
         * a cada clique no botão.
         */
        addActionListener(e -> {
            for (Label label : labels) {
                label.increment();
            }
        });
    }
}

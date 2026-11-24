package br.com.examples.adapter.tvPort.adapters;

import br.com.examples.adapter.tvPort.intefaces.HDMI;
import br.com.examples.adapter.tvPort.intefaces.VGA;

/**
 * Adaptador de objeto: implementa a interface desejada (HDMI) e recebe um objeto que implementa a interface a ser
 * convertida como dependência. Ou seja, adaptadores de objeto combinam herança com composição.
 */
public class HDMIToVGAAdapter implements HDMI {
	private VGA vga;

	public HDMIToVGAAdapter(VGA vga) {
		System.out.println("Conecting the HDMI/VGA adapter...");
		this.vga = vga;
	}

	@Override
	public void setImage(String image) {
		System.out.println("Converting the image from HDMI to VGA");
		vga.setImage(image);
	}
	
	@Override
	public void setSound(String sound) {
		System.out.println("Sorry, We don`t work with sound");
	}
}

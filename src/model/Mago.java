package model;

public class Mago extends Aventureiro{
	private String elemento;
	private int valorPoderMagico;
	
	public Mago(int codigo, String nome, int nivel, int energia, int experiencia, String elemento, int valorPoderMagico) {
		super(codigo, nome, nivel, energia, experiencia);
		
		validarElemento(elemento);
		validarPoderMagico(valorPoderMagico);
		
		this.elemento = elemento;
		this.valorPoderMagico = valorPoderMagico;
	}
	
	public String getElemento() {
		return elemento;
	}

	public int getValorPoderMagico() {
		return valorPoderMagico;
	}

	public void validarElemento (String elemento) {
		if (elemento == null || elemento.isBlank()) {
			throw new IllegalArgumentException("o elemento nao pode ser nulo");
		}
	}
	
	public void validarPoderMagico (int valorPoderMagico) {
		if (valorPoderMagico < 0) {
			throw new IllegalArgumentException("o valor nao pode ser negativo");
		}
	}

	@Override
	public void usarHabilidade() {
		if (energia >= 10) {
			energia -= 10;
		}
	}

	@Override
	public double calcularPoderTotal() {
		return energia  + experiencia +  (2 * nivel) + (4 * valorPoderMagico);
	}
	
	
}
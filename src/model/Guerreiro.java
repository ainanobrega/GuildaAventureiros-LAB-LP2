package model;

public class Guerreiro extends Aventureiro{
	private String nomeArma;
	private int valorForca;	
	
	public Guerreiro(int codigo, String nome, int nivel, int energia, int experiencia, String nomeArma, int valorForca) {
		super(codigo, nome, nivel, energia, experiencia);
		
		validarNomeArma(nomeArma);
		validarForca(valorForca);
		
		this.nomeArma = nomeArma;
		this.valorForca = valorForca;		
	}
	
	public String getNomeArma() {
		return nomeArma;
	}

	public int getValorForca() {
		return valorForca;
	}

	public void validarNomeArma(String nomeArma) {
		if (nomeArma == null || nomeArma.isBlank()) {
			throw new IllegalArgumentException("O nome nao pode ser vazio");
		}
	}
	
	public void validarForca (int valorForca) {
		if (valorForca < 0) {
			throw new IllegalArgumentException("O valor da forca nao pode ser negativo");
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
		return energia + experiencia + (2 * nivel) + (3 * valorForca);
	}
	
	
}
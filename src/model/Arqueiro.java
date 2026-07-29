package model;

public class Arqueiro extends Aventureiro{
	private String tipoArco;
	private int valorPrecisao;

	public Arqueiro(int codigo, String nome, int nivel, int energia, int experiencia, String tipoArco, int valorPrecisao) {
		super(codigo, nome, nivel, energia, experiencia);
		
		validarTipoArco(tipoArco);
		validarPrecisao(valorPrecisao);
		
		this.tipoArco = tipoArco;
		this.valorPrecisao = valorPrecisao;
	}
	
	public void validarTipoArco (String tipoArco) {
		if (tipoArco == null || tipoArco.isBlank()) {
			throw new IllegalArgumentException("O tipo do arco nao pode ser nulo");
		}
	}
	
	public void validarPrecisao (int valorPrecisao) {
		if (valorPrecisao < 0) {
			throw new IllegalArgumentException("O valor nao pode ser negativo");
		}
	}

	@Override
	public void usarHabilidade() {
		if (energia >= 10) {
			energia -=10;
		}
	}

	public String getTipoArco() {
		return tipoArco;
	}

	public int getValorPrecisao() {
		return valorPrecisao;
	}

	@Override
	public double calcularPoderTotal() {
		return energia + experiencia + (2 * nivel) + (3 * valorPrecisao);
	}
}
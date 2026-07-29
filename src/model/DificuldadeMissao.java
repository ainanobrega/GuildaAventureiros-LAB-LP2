package model;

public enum DificuldadeMissao {
	FACIL (5),
	NORMAL (10),
	DIFICIL (20),
	LENDARIA (40);
	
	private final int experiencia;
	
	 DificuldadeMissao (int experiencia) {
		this.experiencia = experiencia;
	}
	
	public int getExperiencia() {
		return experiencia;
	}
}

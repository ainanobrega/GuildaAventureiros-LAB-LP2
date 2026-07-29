package model;

public abstract class Aventureiro {
	protected int codigo;
	protected String nome;
	protected int nivel;
	protected int energia;
	protected int experiencia;
	

	public Aventureiro (int codigo, String nome, int nivel, int energia, int experiencia) {
		validarNome(nome);
		validarCodigo(codigo);
		validarNivel(nivel);
		validarEnergia(energia);
		validarExperiencia(experiencia);
		
		this.codigo = codigo;
		this.nome = nome;
		this.nivel = nivel;
		this.energia = energia; 
		this.experiencia = experiencia;
	}
	
	public abstract void usarHabilidade();
	
	public abstract double calcularPoderTotal();
	
	public void validarNome (String nome){
		if (nome == null || nome.isBlank()) {
			throw new IllegalArgumentException("o nome nao pode ser vazio");
		}
	}
	
	public void validarCodigo (int codigo) {
		if (codigo <= 0) {
			throw new IllegalArgumentException("o numero nao pode ser igual ou inferior de 0");
		}
	}
	
	public void validarNivel (int nivel) {
		if (nivel <= 0) {
			throw new IllegalArgumentException("o numero nao pode ser igual ou inferior de 0");
		}
	}
	
	public void validarEnergia (int energia) {
		if (energia <= 0) {
			throw new IllegalArgumentException("o numero nao pode ser igual ou inferior de 0");
		}
	}
	
	public void validarExperiencia (int experiencia) {
		if (experiencia < 0) {
			throw new IllegalArgumentException("o numero nao pode ser igual ou inferior de 0");
		}
	}
	
	public void concluirMissao (DificuldadeMissao dificuldade) {
		this.experiencia += dificuldade.getExperiencia();
	}

	public int getCodigo() {
		return codigo;
	}

	public String getNome() {
		return nome;
	}

	public int getNivel() {
		return nivel;
	}

	public int getEnergia() {
		return energia;
	}

	public int getExperiencia() {
		return experiencia;
	}

	

}
package Controlador;

import model.Aventureiro;
import model.DificuldadeMissao;
import teste.SistemaGuilda;

public class ControladorGuilda {

	private SistemaGuilda sistema;

	public ControladorGuilda() {
		sistema = new SistemaGuilda();
	}

	public boolean cadastrarGuerreiro(int codigo, String nome, int nivel, int energia, int experiencia, String arma,
			int forca) {
		return sistema.cadastrarGuerreiro(codigo, nome, nivel, energia, experiencia, arma, forca);
	}

	public boolean cadastrarMago(int codigo, String nome, int nivel, int energia, int experiencia, String elemento,
			int poderMagico) {
		return sistema.cadastrarMago(codigo, nome, nivel, energia, experiencia, elemento, poderMagico);
	}

	public boolean cadastrarArqueiro(int codigo, String nome, int nivel, int energia, int experiencia, String arco,
			int precisao) {
		return sistema.cadastrarArqueiro(codigo, nome, nivel, energia, experiencia, arco, precisao);
	}

	public int contarPersonagens() {
		return sistema.contarPersonagens();
	}

	public String listarPersonagens() {
		return sistema.listarPersonagens();
	}

	public String consultarPersonagem(int codigo) {
		return sistema.consultarPersonagem(codigo);
	}

	public String usarHabilidade(int codigo) {
		return sistema.usarHabilidade(codigo);
	}

	public String registrarConclusaoMissao(int codigo, DificuldadeMissao dificuldade) {
		return sistema.registrarConclusaoMissao(codigo, dificuldade);
	}

	public int calcularPoderTotalGuilda() {
		return sistema.calcularPoderTotalGuilda();
	}

	public Aventureiro localizarMaisPoderoso() {
		return sistema.localizarMaisPoderoso();
	}

	public String exibirResumo() {
		return sistema.exibirResumo();
	}
}
package model;

import java.util.ArrayList;
import java.util.List;

public class SistemaGuilda {

    private final List<Aventureiro> personagens;

    public SistemaGuilda() {
        this.personagens = new ArrayList<>();
    }

    public boolean cadastrarGuerreiro(int codigo, String nome, int nivel, int energia, int experiencia, String arma, int forca) {
        if (buscarPorCodigo(codigo) != null) {
            return false;
        }
        try {
            Guerreiro guerreiro = new Guerreiro(codigo, nome, nivel, energia, experiencia, arma, forca);
            personagens.add(guerreiro);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean cadastrarMago(int codigo, String nome, int nivel, int energia, int experiencia, String elemento, int poderMagico) {
        if (buscarPorCodigo(codigo) != null) {
            return false;
        }
        try {
            Mago mago = new Mago(codigo, nome, nivel, energia, experiencia, elemento, poderMagico);
            personagens.add(mago);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean cadastrarArqueiro(int codigo, String nome, int nivel, int energia, int experiencia, String arco, int precisao) {
        if (buscarPorCodigo(codigo) != null) {
            return false;
        }
        try {
            Arqueiro arqueiro = new Arqueiro(codigo, nome, nivel, energia, experiencia, arco, precisao);
            personagens.add(arqueiro);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public int contarPersonagens() {
        return personagens.size();
    }

    public String listarPersonagens() {
        if (personagens.isEmpty()) {
            return "Nenhum personagem cadastrado.";
        }
        
        String resultado = "";
        for (Aventureiro p : personagens) {
            resultado += formatarPersonagem(p) + "\n";
        }
        return resultado.trim();
    }

    public String consultarPersonagem(int codigo) {
        Aventureiro p = buscarPorCodigo(codigo);
        if (p == null) {
            return "Personagem nao encontrado.";
        }
        return formatarPersonagem(p);
    }

    public String usarHabilidade(int codigo) {
        Aventureiro p = buscarPorCodigo(codigo);
        if (p == null) {
            return "Personagem nao encontrado.";
        }

        if (p.getEnergia() < 10) {
            return p.getNome() + " nao possui energia suficiente para utilizar sua habilidade.";
        }

        p.usarHabilidade();

        if (p instanceof Guerreiro g) {
            return p.getNome() + " executa um golpe devastador com " + g.getNomeArma() + ".";
        } else if (p instanceof Mago m) {
            return p.getNome() + " conjura uma explosao arcana de " + m.getElemento() + ".";
        } else if (p instanceof Arqueiro a) {
            return p.getNome() + " dispara uma chuva de flechas com " + a.getTipoArco() + ".";
        }

        return "";
    }

    public String registrarConclusaoMissao(int codigo, DificuldadeMissao dificuldade) {
        Aventureiro p = buscarPorCodigo(codigo);
        if (p == null) {
            return "Personagem nao encontrado.";
        }

        p.concluirMissao(dificuldade);
        return p.getNome() + " concluiu uma missao " + dificuldade.name() + " e recebeu " + dificuldade.getExperiencia() + " pontos de experiencia.";
    }

    public int calcularPoderTotalGuilda() {
        double total = 0;
        for (Aventureiro p : personagens) {
            total += p.calcularPoderTotal();
        }
        return (int) total;
    }

    public Aventureiro localizarMaisPoderoso() {
        if (personagens.isEmpty()) {
            return null;
        }
        Aventureiro maisPoderoso = personagens.get(0);
        for (Aventureiro p : personagens) {
            if (p.calcularPoderTotal() > maisPoderoso.calcularPoderTotal()) {
                maisPoderoso = p;
            }
        }
        return maisPoderoso;
    }

    public String exibirResumo() {
        if (personagens.isEmpty()) {
            return "Quantidade de personagens: 0\n" +
                   "Poder total da guilda: 0\n" +
                   "Personagem mais poderoso: Nenhum\n" +
                   "Poder do personagem mais poderoso: 0";
        }

        Aventureiro maisPoderoso = localizarMaisPoderoso();

        return "Quantidade de personagens: " + personagens.size() + "\n" +
               "Poder total da guilda: " + calcularPoderTotalGuilda() + "\n" +
               "Personagem mais poderoso: " + maisPoderoso.getNome() + "\n" +
               "Poder do personagem mais poderoso: " + (int) maisPoderoso.calcularPoderTotal();
    }

    private Aventureiro buscarPorCodigo(int codigo) {
        for (Aventureiro p : personagens) {
            if (p.getCodigo() == codigo) {
                return p;
            }
        }
        return null;
    }

    private String formatarPersonagem(Aventureiro p) {
        String res = "Codigo: " + p.getCodigo() + "\n" +
                     "Nome: " + p.getNome() + "\n" +
                     "Nivel: " + p.getNivel() + "\n" +
                     "Energia: " + p.getEnergia() + "\n" +
                     "Experiencia: " + p.getExperiencia() + "\n";

        if (p instanceof Guerreiro g) {
            res += "Arma: " + g.getNomeArma() + "\n" +
                   "Forca: " + g.getValorForca() + "\n";
        } else if (p instanceof Mago m) {
            res += "Elemento: " + m.getElemento() + "\n" +
                   "Poder magico: " + m.getValorPoderMagico() + "\n";
        } else if (p instanceof Arqueiro a) {
            res += "Arco: " + a.getTipoArco() + "\n" +
                   "Precisao: " + a.getValorPrecisao() + "\n";
        }

        res += "Poder total: " + (int) p.calcularPoderTotal();
        return res;
    }
}
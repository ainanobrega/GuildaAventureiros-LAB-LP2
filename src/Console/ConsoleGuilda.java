package Console;

import model.DificuldadeMissao;
import Controlador.ControladorGuilda;

import java.util.Scanner;

public class ConsoleGuilda {
    private final Scanner scanner;
    private final ControladorGuilda controlador;

    public ConsoleGuilda() {
        this.scanner = new Scanner(System.in);
        this.controlador = new ControladorGuilda();
    }

    public void iniciarPrograma() {
        int opcao = -1;
        while (opcao != 0) {
            exibirMenuPrincipal();
            opcao = lerInteiro();
            switch (opcao) {
                case 1:
                    cadastrarPersonagem();
                    break;
                case 2:
                    listarPersonagens();
                    break;
                case 3:
                    consultarPersonagem();
                    break;
                case 4:
                    utilizarHabilidade();
                    break;
                case 5:
                    registrarConclusaoMissao();
                    break;
                case 6:
                    exibirResumoGuilda();
                    break;
                case 0:
                    System.out.println("Programa encerrado.");
                    break;
                default:
                    System.out.println("Opcao invalida.");
                    break;
            }
        }
    }

    private void exibirMenuPrincipal() {
        System.out.println("===");
        System.out.println("GUILDA DOS AVENTUREIROS");
        System.out.println("===");
        System.out.println("1 - Cadastrar personagem");
        System.out.println("2 - Listar personagens");
        System.out.println("3 - Consultar personagem por codigo");
        System.out.println("4 - Utilizar habilidade");
        System.out.println("5 - Registrar conclusao de missao");
        System.out.println("6 - Exibir resumo da guilda");
        System.out.println("0 - Sair");
        System.out.print("Opcao: ");
    }

    private void cadastrarPersonagem() {
        System.out.println("TIPO DE PERSONAGEM");
        System.out.println("1 - Guerreiro");
        System.out.println("2 - Mago");
        System.out.println("3 - Arqueiro");
        System.out.println("0 - Voltar");
        System.out.print("Tipo: ");

        int tipo = lerInteiro();
        if (tipo < 1 || tipo > 3) {
            return;
        }

        System.out.print("Codigo: ");
        int codigo = lerInteiro();
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Nivel: ");
        int nivel = lerInteiro();
        System.out.print("Energia: ");
        int energia = lerInteiro();
        System.out.print("Experiencia: ");
        int experiencia = lerInteiro();

        boolean cadastrado = false;
        if (tipo == 1) {
            System.out.print("Arma: ");
            String arma = scanner.nextLine();
            System.out.print("Forca: ");
            int forca = lerInteiro();
            cadastrado = controlador.cadastrarGuerreiro(codigo, nome, nivel, energia, experiencia, arma, forca);
        } 
        else if (tipo == 2) {
            System.out.print("Elemento: ");
            String elemento = scanner.nextLine();
            System.out.print("Poder magico: ");
            int poderMagico = lerInteiro();
            cadastrado = controlador.cadastrarMago(codigo, nome, nivel, energia, experiencia, elemento, poderMagico);
        } else if (tipo == 3) {
            System.out.print("Arco: ");
            String arco = scanner.nextLine();
            System.out.print("Precisao: ");
            int precisao = lerInteiro();
            cadastrado = controlador.cadastrarArqueiro(codigo, nome, nivel, energia, experiencia, arco, precisao);
        }

        if (cadastrado) {
            System.out.println("Personagem cadastrado com sucesso!");
        } else {
            System.out.println("Erro ao cadastrar personagem. Dados invalidos ou codigo ja existente.");
        }
    }

    private void listarPersonagens() {
        String resultado = controlador.listarPersonagens();
        System.out.println(resultado);
    }

    private void consultarPersonagem() {
        System.out.print("Codigo do personagem: ");
        int codigo = lerInteiro();
        String resultado = controlador.consultarPersonagem(codigo);
        System.out.println(resultado);
    }

    private void utilizarHabilidade() {
        System.out.print("Codigo do personagem: ");
        int codigo = lerInteiro();
        String resultado = controlador.usarHabilidade(codigo);
        System.out.println(resultado);
    }

    private void registrarConclusaoMissao() {
        System.out.print("Codigo do personagem: ");
        int codigo = lerInteiro();

        System.out.println("DIFICULDADE DA MISSÃO");
        System.out.println("1 - FACIL");
        System.out.println("2 - NORMAL");
        System.out.println("3 - DIFICIL");
        System.out.println("4 - LENDARIA");
        System.out.print("Dificuldade: ");
        int opcaoDif = lerInteiro();

        DificuldadeMissao dificuldade = null;
        switch (opcaoDif) {
            case 1:
                dificuldade = DificuldadeMissao.FACIL;
                break;
            case 2:
                dificuldade = DificuldadeMissao.NORMAL;
                break;
            case 3:
                dificuldade = DificuldadeMissao.DIFICIL;
                break;
            case 4:
                dificuldade = DificuldadeMissao.LENDARIA;
                break;
        }

        if (dificuldade != null) {
            String resultado = controlador.registrarConclusaoMissao(codigo, dificuldade);
            System.out.println(resultado);
        } else {
            System.out.println("Dificuldade invalida.");
        }
    }

    private void exibirResumoGuilda() {
        String resultado = controlador.exibirResumo();
        System.out.println(resultado);
    }

    private int lerInteiro() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
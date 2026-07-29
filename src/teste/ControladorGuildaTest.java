package teste;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import Controlador.ControladorGuilda;
import model.Aventureiro;
import model.DificuldadeMissao;

public class ControladorGuildaTest {

    // =========================================================
    // TESTES DOS CADASTROS COM DADOS INVALIDOS
    // Os construtores lancam Exception e o SistemaGuilda trata,
    // fazendo o cadastro retornar false.
    // =========================================================

    @Test
    public void testCadastrarGuerreiroComCodigoInvalido() {
        ControladorGuilda controlador = new ControladorGuilda();

        boolean resultado = controlador.cadastrarGuerreiro(
                0, "Ragnar", 5, 80, 20,
                "Machado de Ferro", 12);

        assertFalse(resultado);
        assertEquals(0, controlador.contarPersonagens());
    }

    @Test
    public void testCadastrarGuerreiroComNomeVazio() {
        ControladorGuilda controlador = new ControladorGuilda();

        boolean resultado = controlador.cadastrarGuerreiro(
                101, "", 5, 80, 20,
                "Machado de Ferro", 12);

        assertFalse(resultado);
        assertEquals(0, controlador.contarPersonagens());
    }

    @Test
    public void testCadastrarGuerreiroComNivelInvalido() {
        ControladorGuilda controlador = new ControladorGuilda();

        boolean resultado = controlador.cadastrarGuerreiro(
                101, "Ragnar", 0, 80, 20,
                "Machado de Ferro", 12);

        assertFalse(resultado);
        assertEquals(0, controlador.contarPersonagens());
    }

    @Test
    public void testCadastrarGuerreiroComEnergiaNegativa() {
        ControladorGuilda controlador = new ControladorGuilda();

        boolean resultado = controlador.cadastrarGuerreiro(
                101, "Ragnar", 5, -1, 20,
                "Machado de Ferro", 12);

        assertFalse(resultado);
        assertEquals(0, controlador.contarPersonagens());
    }

    @Test
    public void testCadastrarGuerreiroComExperienciaNegativa() {
        ControladorGuilda controlador = new ControladorGuilda();

        boolean resultado = controlador.cadastrarGuerreiro(
                101, "Ragnar", 5, 80, -1,
                "Machado de Ferro", 12);

        assertFalse(resultado);
        assertEquals(0, controlador.contarPersonagens());
    }

    @Test
    public void testCadastrarGuerreiroComArmaVazia() {
        ControladorGuilda controlador = new ControladorGuilda();

        boolean resultado = controlador.cadastrarGuerreiro(
                101, "Ragnar", 5, 80, 20,
                "", 12);

        assertFalse(resultado);
        assertEquals(0, controlador.contarPersonagens());
    }

    @Test
    public void testCadastrarGuerreiroComForcaNegativa() {
        ControladorGuilda controlador = new ControladorGuilda();

        boolean resultado = controlador.cadastrarGuerreiro(
                101, "Ragnar", 5, 80, 20,
                "Machado de Ferro", -1);

        assertFalse(resultado);
        assertEquals(0, controlador.contarPersonagens());
    }

    @Test
    public void testCadastrarMagoComElementoVazio() {
        ControladorGuilda controlador = new ControladorGuilda();

        boolean resultado = controlador.cadastrarMago(
                102, "Merlin", 4, 70, 25,
                "", 11);

        assertFalse(resultado);
        assertEquals(0, controlador.contarPersonagens());
    }

    @Test
    public void testCadastrarMagoComPoderMagicoNegativo() {
        ControladorGuilda controlador = new ControladorGuilda();

        boolean resultado = controlador.cadastrarMago(
                102, "Merlin", 4, 70, 25,
                "Fogo", -1);

        assertFalse(resultado);
        assertEquals(0, controlador.contarPersonagens());
    }

    @Test
    public void testCadastrarArqueiroComArcoVazio() {
        ControladorGuilda controlador = new ControladorGuilda();

        boolean resultado = controlador.cadastrarArqueiro(
                103, "Lyra", 6, 75, 15,
                "", 14);

        assertFalse(resultado);
        assertEquals(0, controlador.contarPersonagens());
    }

    @Test
    public void testCadastrarArqueiroComPrecisaoNegativa() {
        ControladorGuilda controlador = new ControladorGuilda();

        boolean resultado = controlador.cadastrarArqueiro(
                103, "Lyra", 6, 75, 15,
                "Arco Longo", -1);

        assertFalse(resultado);
        assertEquals(0, controlador.contarPersonagens());
    }

    // =========================================================
    // TESTES EM ABERTO 
    // =========================================================

    @Test
    public void testCadastrarGuerreiroValido() {
        ControladorGuilda controlador = new ControladorGuilda();

        boolean resultado = controlador.cadastrarGuerreiro(
                101, "Ragnar", 5, 80, 20,
                "Machado de Ferro", 12);

        assertTrue(resultado);
        assertEquals(1, controlador.contarPersonagens());
    }

    @Test
    public void testCadastrarMagoValido() {
        ControladorGuilda controlador = new ControladorGuilda();

        boolean resultado = controlador.cadastrarMago(
                102, "Merlin", 4, 70, 25,
                "Fogo", 11);

        assertTrue(resultado);
        assertEquals(1, controlador.contarPersonagens());
    }

    @Test
    public void testCadastrarArqueiroValido() {
        ControladorGuilda controlador = new ControladorGuilda();

        boolean resultado = controlador.cadastrarArqueiro(
                103, "Lyra", 6, 75, 15,
                "Arco Longo", 14);

        assertTrue(resultado);
        assertEquals(1, controlador.contarPersonagens());
    }

    @Test
    public void testNaoCadastrarCodigoDuplicado() {
        ControladorGuilda controlador = new ControladorGuilda();

        boolean primeiro = controlador.cadastrarGuerreiro(
                101, "Ragnar", 5, 80, 20,
                "Machado de Ferro", 12);

        boolean segundo = controlador.cadastrarMago(
                101, "Merlin", 4, 70, 25,
                "Fogo", 11);

        assertTrue(primeiro);
        assertFalse(segundo);
        assertEquals(1, controlador.contarPersonagens());
    }

    @Test
    public void testListarPersonagensSemCadastros() {
        ControladorGuilda controlador = new ControladorGuilda();

        String resultado = controlador.listarPersonagens();

        assertEquals("Nenhum personagem cadastrado.", resultado);
    }

    @Test
    public void testListarTodosOsPersonagens() {
        ControladorGuilda controlador = new ControladorGuilda();

        controlador.cadastrarGuerreiro(101, "Ragnar", 5, 80, 20, "Machado de Ferro", 12);
        controlador.cadastrarMago(102, "Merlin", 4, 70, 25, "Fogo", 11);
        controlador.cadastrarArqueiro(103, "Lyra", 6, 75, 15, "Arco Longo", 14);

        String resultado = controlador.listarPersonagens();

        assertTrue(resultado.contains("Ragnar"));
        assertTrue(resultado.contains("Merlin"));
        assertTrue(resultado.contains("Lyra"));
    }

    @Test
    public void testConsultarPersonagemExistente() {
        ControladorGuilda controlador = new ControladorGuilda();

        controlador.cadastrarGuerreiro(101, "Ragnar", 5, 80, 20, "Machado de Ferro", 12);

        String resultado = controlador.consultarPersonagem(101);

        assertTrue(resultado.contains("101"));
        assertTrue(resultado.contains("Ragnar"));
        assertTrue(resultado.contains("Machado de Ferro"));
    }

    @Test
    public void testConsultarPersonagemInexistente() {
        ControladorGuilda controlador = new ControladorGuilda();

        String resultado = controlador.consultarPersonagem(999);

        assertEquals("Personagem nao encontrado.", resultado);
    }

    @Test
    public void testUsarHabilidadeDoGuerreiro() {
        ControladorGuilda controlador = new ControladorGuilda();

        controlador.cadastrarGuerreiro(101, "Ragnar", 5, 80, 20, "Machado de Ferro", 12);

        String resultado = controlador.usarHabilidade(101);

        assertTrue(resultado.contains("Ragnar executa um golpe devastador com Machado de Ferro."));
        assertTrue(controlador.consultarPersonagem(101).contains("Energia: 70"));
    }

    @Test
    public void testUsarHabilidadeSemEnergiaSuficiente() {
        ControladorGuilda controlador = new ControladorGuilda();

        controlador.cadastrarGuerreiro(101, "Ragnar", 5, 5, 20, "Machado de Ferro", 12);

        String resultado = controlador.usarHabilidade(101);

        assertTrue(resultado.contains("Ragnar nao possui energia suficiente"));
        assertTrue(controlador.consultarPersonagem(101).contains("Energia: 5"));
    }

    @Test
    public void testRegistrarConclusaoDeMissao() {
        ControladorGuilda controlador = new ControladorGuilda();

        controlador.cadastrarGuerreiro(101, "Ragnar", 5, 80, 20, "Machado de Ferro", 12);

        String resultado = controlador.registrarConclusaoMissao(101, DificuldadeMissao.DIFICIL);

        assertTrue(resultado.contains("Ragnar concluiu uma missao DIFICIL e recebeu 20 pontos de experiencia."));
        assertTrue(controlador.consultarPersonagem(101).contains("Experiencia: 40"));
    }

    @Test
    public void testCalcularPoderTotalDaGuilda() {
        ControladorGuilda controlador = new ControladorGuilda();

        // Guerreiro Poder: 80 + 20 + (2x5) + (3x12) = 146
        controlador.cadastrarGuerreiro(101, "Ragnar", 5, 80, 20, "Machado de Ferro", 12);
        // Mago Poder: 70 + 25 + (2x4) + (4x11) = 147
        controlador.cadastrarMago(102, "Merlin", 4, 70, 25, "Fogo", 11);
        // Arqueiro Poder: 75 + 15 + (2x6) + (3x14) = 144
        controlador.cadastrarArqueiro(103, "Lyra", 6, 75, 15, "Arco Longo", 14);

        int poderTotalEsperado = 146 + 147 + 144; // 437

        assertEquals(poderTotalEsperado, controlador.calcularPoderTotalGuilda());
    }

    @Test
    public void testLocalizarPersonagemMaisPoderoso() {
        ControladorGuilda controlador = new ControladorGuilda();

        // Ragnar Poder: 146
        controlador.cadastrarGuerreiro(101, "Ragnar", 5, 80, 20, "Machado de Ferro", 12);
        // Merlin Poder: 147
        controlador.cadastrarMago(102, "Merlin", 4, 70, 25, "Fogo", 11);

        Aventureiro maisPoderoso = controlador.localizarMaisPoderoso();

        assertNotNull(maisPoderoso);
        assertEquals("Merlin", maisPoderoso.getNome());
        assertEquals(147.0, maisPoderoso.calcularPoderTotal(), 0.001);
    }

    @Test
    public void testExibirResumoDaGuilda() {
        ControladorGuilda controlador = new ControladorGuilda();

        controlador.cadastrarGuerreiro(101, "Ragnar", 5, 80, 20, "Machado de Ferro", 12);
        controlador.cadastrarMago(102, "Merlin", 4, 70, 25, "Fogo", 11);

        String resumo = controlador.exibirResumo();

        assertTrue(resumo.contains("Quantidade de personagens: 2"));
        assertTrue(resumo.contains("Poder total da guilda: 293"));
        assertTrue(resumo.contains("Personagem mais poderoso: Merlin"));
    }
}

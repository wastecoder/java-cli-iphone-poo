package implementations;

import interfaces.AparelhoTelefonico;
import interfaces.NavegadorInternet;
import interfaces.ReprodutorMusical;

public class iPhone {

    private String nome;
    private ReprodutorMusical player;
    private AparelhoTelefonico telefone;
    private NavegadorInternet navegador;

    public iPhone(String nome, ReprodutorMusical player, AparelhoTelefonico telefone, NavegadorInternet navegador) {
        this.nome = nome;
        this.player = player;
        this.telefone = telefone;
        this.navegador = navegador;
    }

    // Reprodutor Musical
    public void tocarMusica() {
        player.tocar();
    }

    public void pausarMusica() {
        player.pausar();
    }

    public void selecionarMusica(String musica) {
        player.selecionarMusica(musica);
    }

    public void avancarMusica() {
        player.avancar();
    }

    public void voltarMusica() {
        player.voltar();
    }

    public void ajustarVolume(int nivel) {
        player.ajustarVolume(nivel);
    }

    // Aparelho Telefônico
    public void ligarNumero(String numero) {
        telefone.ligar(numero);
    }

    public void atenderChamada() {
        telefone.atender();
    }

    public void encerrarChamada() {
        telefone.encerrarChamada();
    }

    public void iniciarCorreioVoz() {
        telefone.iniciarCorreioVoz();
    }

    public void colocarEmEspera() {
        telefone.colocarEmEspera();
    }

    // Navegador Internet
    public void abrirPagina(String url) {
        navegador.exibirPagina(url);
    }

    public void adicionarNovaAba() {
        navegador.abrirNovaAba();
    }

    public void atualizarPagina() {
        navegador.atualizarPagina();
    }

    public void fecharAba() {
        navegador.fecharAba();
    }

    public void voltarPagina() {
        navegador.voltarPagina();
    }

    public void avancarPagina() {
        navegador.avancarPagina();
    }
}

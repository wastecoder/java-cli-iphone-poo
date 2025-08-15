package implementations;

import interfaces.ReprodutorMusical;

public class ReprodutorMusicalImpl implements ReprodutorMusical {

    @Override
    public void tocar() {
        System.out.println("Reproduzindo música...");
    }

    @Override
    public void pausar() {
        System.out.println("Música pausada.");
    }

    @Override
    public void selecionarMusica(String musica) {
        System.out.println("Selecionando música: " + musica);
    }

    @Override
    public void avancar() {
        System.out.println("Avançando para a próxima faixa.");
    }

    @Override
    public void voltar() {
        System.out.println("Voltando para a faixa anterior.");
    }

    @Override
    public void ajustarVolume(int nivel) {
        System.out.println("Ajustando volume para: " + nivel);
    }
}

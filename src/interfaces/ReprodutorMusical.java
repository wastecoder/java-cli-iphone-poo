package interfaces;

public interface ReprodutorMusical {
    void tocar();
    void pausar();
    void selecionarMusica(String musica);
    void avancar();
    void voltar();
    void ajustarVolume(int nivel);
}

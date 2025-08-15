import implementations.AparelhoTelefonicoImpl;
import implementations.NavegadorInternetImpl;
import implementations.ReprodutorMusicalImpl;
import implementations.iPhone;
import interfaces.AparelhoTelefonico;
import interfaces.NavegadorInternet;
import interfaces.ReprodutorMusical;

public class Executar {
    public static void main(String[] args) {

        ReprodutorMusical player = new ReprodutorMusicalImpl();
        AparelhoTelefonico telefone = new AparelhoTelefonicoImpl();
        NavegadorInternet navegador = new NavegadorInternetImpl();

        iPhone meuIphone = new iPhone("iPhone 1", player, telefone, navegador);

        System.out.println("=== Testando Reprodutor Musical ===");
        meuIphone.selecionarMusica("Beach House - Over and Over");
        meuIphone.tocarMusica();
        meuIphone.avancarMusica();
        meuIphone.voltarMusica();
        meuIphone.ajustarVolume(7);
        meuIphone.pausarMusica();

        System.out.println("\n=== Testando Aparelho Telefônico ===");
        meuIphone.ligarNumero("1234-5678");
        meuIphone.atenderChamada();
        meuIphone.colocarEmEspera();
        meuIphone.encerrarChamada();
        meuIphone.iniciarCorreioVoz();

        System.out.println("\n=== Testando Navegador na Internet ===");
        meuIphone.abrirPagina("https://www.youtube.com");
        meuIphone.adicionarNovaAba();
        meuIphone.atualizarPagina();
        meuIphone.voltarPagina();
        meuIphone.avancarPagina();
        meuIphone.fecharAba();
    }
}

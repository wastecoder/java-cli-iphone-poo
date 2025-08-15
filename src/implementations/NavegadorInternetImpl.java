package implementations;

import interfaces.NavegadorInternet;

public class NavegadorInternetImpl implements NavegadorInternet {

    @Override
    public void exibirPagina(String url) {
        System.out.println("Exibindo página: " + url);
    }

    @Override
    public void abrirNovaAba() {
        System.out.println("Nova aba aberta.");
    }

    @Override
    public void atualizarPagina() {
        System.out.println("Página atualizada.");
    }

    @Override
    public void fecharAba() {
        System.out.println("Aba fechada.");
    }

    @Override
    public void voltarPagina() {
        System.out.println("Voltando para a página anterior.");
    }

    @Override
    public void avancarPagina() {
        System.out.println("Avançando para a próxima página.");
    }
}


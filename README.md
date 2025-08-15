# Modelagem de iPhone com POO em Java

Este projeto tem como objetivo modelar um iPhone utilizando conceitos de **Programação Orientada a Objetos (POO)** em Java, seguindo as funcionalidades de lançamento do iPhone de 2007.

O sistema representa as principais funcionalidades de um iPhone, divididas em três componentes principais:

1. **Reprodutor Musical**: Permite tocar, pausar, selecionar músicas, avançar, voltar faixas e ajustar o volume.
2. **Aparelho Telefônico**: Permite realizar chamadas, atender, encerrar chamadas, acessar o correio de voz e colocar chamadas em espera.
3. **Navegador de Internet**: Permite exibir páginas, adicionar e fechar abas, atualizar páginas, navegar para frente e para trás entre páginas.

A abordagem do projeto utiliza **composição**, onde a classe `iPhone` contém objetos que implementam cada uma das interfaces de funcionalidades. Isso garante **modularidade, flexibilidade e facilidade de manutenção**, permitindo trocar a implementação de qualquer componente sem afetar os outros.

O projeto inclui:

- Interfaces `ReprodutorMusical`, `AparelhoTelefonico` e `NavegadorInternet`.
- Implementações concretas para cada interface (`ReprodutorMusicalImpl`, `AparelhoTelefonicoImpl`, `NavegadorInternetImpl`).
- Classe `iPhone` que agrega todas as funcionalidades via composição.
- Classe `Executar` para demonstrar o funcionamento de todas as funcionalidades com testes simulados.


---


## Descrição do desafio

O projeto segue o desafio de **POO da DIO**, onde o objetivo é:

- Criar o diagrama UML do iPhone, representando suas funcionalidades de música, chamadas e internet.
- Implementar as classes e interfaces em Java, demonstrando o uso de composição para organizar as responsabilidades.
- Garantir que o iPhone funcione de maneira modular, podendo ser expandido ou alterado sem comprometer outras funcionalidades.

Link do desafio: [DIO - Desafio POO iPhone](https://github.com/digitalinnovationone/trilha-java-basico/blob/main/desafios/poo)


---


## Diagrama de classes

```mermaid
classDiagram
    %% Interfaces
    class ReprodutorMusical {
        <<interface>>
        +tocar()
        +pausar()
        +selecionarMusica(musica: String)
        +avancar()
        +voltar()
        +ajustarVolume(nivel: int)
    }

    class AparelhoTelefonico {
        <<interface>>
        +ligar(numero: String)
        +atender()
        +encerrarChamada()
        +iniciarCorreioVoz()
        +colocarEmEspera()
    }

    class NavegadorInternet {
        <<interface>>
        +exibirPagina(url: String)
        +abrirNovaAba()
        +atualizarPagina()
        +fecharAba()
        +voltarPagina()
        +avancarPagina()
    }

    %% Classe principal
    class iPhone {
        +nome: String
    }

    %% Composição (iPhone contém as funcionalidades)
    iPhone *-- ReprodutorMusical : player
    iPhone *-- AparelhoTelefonico : telefone
    iPhone *-- NavegadorInternet : navegador
```

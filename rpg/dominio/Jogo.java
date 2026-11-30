package rpg.dominio;

import java.util.Scanner;

public class Jogo {
    public String titulo;
    public Heroi heroi;
    public boolean emExecucao;


    public Fase[] fases;
    public int indiceFaseAtual;


    public void configurar(Heroi heroi, Fase[] fases) {
        this.heroi = heroi;
        this.fases = fases;
        this.indiceFaseAtual = 0;
        this.emExecucao = true;
    }


    public void exibirBoasVindas() {
        System.out.println("==================================================");
        System.out.println("    BEM-VINDO AO RPG: " + this.titulo.toUpperCase());
        System.out.println("==================================================");
        System.out.println("O maligno Guardião Sombrio dominou as terras de Eldoria.");
        System.out.println("Inimigos cruéis invadiram nossas florestas e cavernas.");
        System.out.println("Bravo guerreiro " + heroi.nome + ", o reino depende de você!");
        System.out.println("==================================================");
    }


    public void exibirMenu() {
        System.out.println("\n================================");
        System.out.println("         RPG - ELDORIA");
        System.out.println("================================");
        System.out.println("1 - Ver status do herói");
        System.out.println("2 - Explorar / Lutar");
        System.out.println("3 - Abrir inventário");
        System.out.println("4 - Visitar loja");
        System.out.println("5 - Sair do jogo");
        System.out.print("Escolha uma opção: ");
    }


    public int lerOpcao(Scanner scanner) {
        try {
            String linha = scanner.nextLine();
            return Integer.parseInt(linha);
        } catch (NumberFormatException e) {
            return -1; // Retorna opção inválida mapeada
        }
    }

    public void executarOpcao(int opcao, Scanner scanner) {
        ImpressoraRPG impressora = new ImpressoraRPG();
        Loja loja = new Loja();

        // Criando itens de apoio para os menus
        Pocao pocaoPadrao = new Pocao();
        pocaoPadrao.nome = "Poção de Cura de Eldoria";
        pocaoPadrao.pontosCura = 40;
        pocaoPadrao.preco = 15;

        Arma espadaFerro = new Arma();
        espadaFerro.nome = "Espada de Ferro";
        espadaFerro.bonusAtaque = 8;
        espadaFerro.preco = 40;

        switch (opcao) {
            case 1:
                impressora.imprimirHeroi(heroi);
                break;
            case 2:
                if (indiceFaseAtual >= fases.length) {
                    System.out.println("O mal já foi erradicado de Eldoria!");
                    break;
                }
                Fase faseAtual = fases[indiceFaseAtual];
                System.out.println("\nVocê entrou na região: " + faseAtual.nome);

                Batalha arena = new Batalha();
                boolean vitoria = arena.iniciarBatalha(heroi, faseAtual.inimigo, pocaoPadrao, scanner);

                if (vitoria) {
                    avancarFase();
                } else if (!heroi.estaVivo()) {
                    this.emExecucao = false;
                }
                break;
            case 3:
                impressora.imprimirInventario(heroi);
                break;
            case 4:
                abrirMenuLoja(loja, pocaoPadrao, espadaFerro, scanner);
                break;
            case 5:
                System.out.println("Você abandonou Eldoria à própria sorte...");
                this.emExecucao = false;
                break;
            default:
                System.out.println("⚠️ Opção inválida! Digite um número de 1 a 5.");
        }
    }


    private void abrirMenuLoja(Loja loja, Pocao p, Arma a, Scanner scanner) {
        System.out.println("\n--- BEM-VINDO À CABANA DO MERCADOR ---");
        System.out.println("Seu Ouro: " + heroi.ouro + "G");
        System.out.println("1 - Comprar Poção (" + p.nome + ") -> Preço: " + p.preco + "G");
        System.out.println("2 - Comprar Arma (" + a.nome + " +8 Atk) -> Preço: " + a.preco + "G");
        System.out.println("3 - Voltar ao Menu Principal");
        System.out.print("Escolha o que comprar: ");

        int escolha = lerOpcao(scanner);
        if (escolha == 1) {
            if (loja.comprarPocao(heroi, p)) System.out.println("Poção comprada com sucesso!");
            else System.out.println("Ouro insuficiente!");
        } else if (escolha == 2) {
            if (loja.comprarArma(heroi, a)) System.out.println("Arma comprada e equipada com sucesso!");
            else System.out.println("Ouro insuficiente!");
        }
    }


    public void avancarFase() {
        Fase concluida = fases[indiceFaseAtual];
        if (!concluida.concluida) {
            concluida.concluida = true;
            System.out.println("\n🎉 Você limpou a área: " + concluida.nome + "!");
            heroi.receberRecompensa(concluida.inimigo);
            indiceFaseAtual++;

            if (indiceFaseAtual >= fases.length) {
                this.emExecucao = false; // Finalizou o chefe final
            }
        }
    }

    // Exercício 37 — Loop Principal
    public void iniciar(Scanner scanner) {
        exibirBoasVindas();
        while (this.emExecucao) {
            exibirMenu();
            int opc = lerOpcao(scanner);
            executarOpcao(opc, scanner);
        }
    }
}


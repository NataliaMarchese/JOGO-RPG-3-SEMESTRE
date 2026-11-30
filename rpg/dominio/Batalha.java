package rpg.dominio;

import java.util.Scanner;

public class Batalha {


    public void atacarComHeroi(Heroi heroi, Monstro monstro) {
        if (heroi.estaVivo() && monstro.estaVivo()) {
            int dano = heroi.calcularDano(monstro.defesa);
            monstro.receberDano(dano);
            System.out.println(heroi.nome + " atacou " + monstro.nome + " causando " + dano + " de dano!");
        }
    }


    public void atacarComMonstro(Monstro monstro, Heroi heroi) {
        if (monstro.estaVivo() && heroi.estaVivo()) {
            int dano = monstro.calcularDano(heroi.defesa);
            heroi.receberDano(dano);
            System.out.println(monstro.nome + " contra-atacou " + heroi.nome + " causando " + dano + " de dano!");
        }
    }


    public void executarTurno(Heroi heroi, Monstro monstro) {
        atacarComHeroi(heroi, monstro);
        if (monstro.estaVivo()) {
            atacarComMonstro(monstro, heroi);
        }
        System.out.println("Status atual -> " + heroi.nome + " HP: " + heroi.vida + " | " + monstro.nome + " HP: " + monstro.vida);
    }


    public boolean iniciarBatalha(Heroi heroi, Monstro monstro, Pocao pocao, Scanner scanner) {
        System.out.println("\n--- UM COMBATE SE INICIA CONTRA O " + monstro.nome.toUpperCase() + "! ---");

        while (heroi.estaVivo() && monstro.estaVivo()) {
            System.out.println("\n1 - Atacar | 2 - Usar poção | 3 - Fugir");
            System.out.print("Escolha sua ação: ");
            String entrada = scanner.nextLine();

            if (entrada.equals("1")) {
                executarTurno(heroi, monstro);
            } else if (entrada.equals("2")) {
                if (heroi.usarPocao(pocao)) {
                    System.out.println(heroi.nome + " usou uma poção e recuperou vida!");
                    if (monstro.estaVivo()) {
                        atacarComMonstro(monstro, heroi);
                    }
                } else {
                    System.out.println("Ação inválida ou sem poções. Você perdeu sua chance!");
                    if (monstro.estaVivo()) {
                        atacarComMonstro(monstro, heroi);
                    }
                }
            } else if (entrada.equals("3")) {
                System.out.println(heroi.nome + " fugiu do combate de forma covarde!");
                return false;
            } else {
                System.out.println("Opção inválida! O monstro aproveitou sua distração!");
                atacarComMonstro(monstro, heroi);
            }
        }

        return heroi.estaVivo();
    }
}

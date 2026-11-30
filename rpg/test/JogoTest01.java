package rpg.test;

import rpg.dominio.*;
import java.util.Scanner;

public class JogoTest01 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        Jogo jogo = new Jogo();
        jogo.titulo = "A Jornada de Eldoria";

        System.out.println("=== CRIAÇÃO DE PERSONAGEM ===");
        System.out.print("Digite o nome do seu Herói: ");
        String nomeHeroi = scanner.nextLine();

        Heroi heroi = new Heroi();
        CadastroHeroi cadastrante = new CadastroHeroi();

        cadastrante.cadastrar(heroi, nomeHeroi, 100, 15, 5);


        CadastroMonstro fabricaMonstros = new CadastroMonstro();

        Monstro goblin = new Monstro();
        fabricaMonstros.cadastrar(goblin, "Goblin", 30, 6, 1, 20, 100);

        Monstro esqueleto = new Monstro();
        fabricaMonstros.cadastrar(esqueleto, "Esqueleto", 45, 9, 2, 30, 150);

        Monstro boss = new Monstro();
        fabricaMonstros.cadastrar(boss, "Guardião Sombrio", 75, 12, 3, 100, 300);

        Fase f1 = new Fase(); f1.nome = "Floresta Sombria"; f1.inimigo = goblin;
        Fase f2 = new Fase(); f2.nome = "Caverna dos Ossos"; f2.inimigo = esqueleto;
        Fase f3 = new Fase(); f3.nome = "Castelo das Sombras"; f3.inimigo = boss;

        Fase[] mundo = {f1, f2, f3};
        jogo.configurar(heroi, mundo);


        jogo.iniciar(scanner);


        if (!heroi.estaVivo()) {
            System.out.println("""
            =====================================
                         GAME OVER
            =====================================
            
            Seu herói foi derrotado.
            
            Sua jornada terminou...
            =====================================
            """);
        } else if (mundo[2].concluida) {
            System.out.println("""
            =====================================
                       PARABÉNS, HERÓI!
            =====================================
            
            Você derrotou o Guardião Sombrio!
            
            O Reino de Eldoria foi salvo!
            
            Obrigado por jogar.
            =====================================
            """);
        }

        scanner.close();
    }
}

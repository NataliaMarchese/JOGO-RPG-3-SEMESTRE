package rpg.test;

import rpg.dominio.Monstro;


public class MonstroTeste01 {
    static void main(String[] args) {

        Monstro goblin= new Monstro();
        Monstro esqueleto= new Monstro();
        Monstro guardiaoSombrio= new Monstro();

        goblin.nome = "Goblin";
        goblin.vida= 30;
        goblin.ataque= 6;
        goblin.defesa= 1;
        String goblinEstaVivo = goblin.estaVivo() ? "Vivo" : "Morto";

        esqueleto.nome = "Esqueleto";
        esqueleto.vida= 45;
        esqueleto.ataque= 9;
        esqueleto.defesa= 2;
        String esqueletoEstaVivo = esqueleto.estaVivo() ? "Vivo" : "Morto";

        guardiaoSombrio.nome = "Guardião Sombrio";
        guardiaoSombrio.vida= 75;
        guardiaoSombrio.ataque= 12;
        guardiaoSombrio.defesa= 3;
        String guardiaoSombrioEstaVivo = guardiaoSombrio.estaVivo() ? "Vivo" : "Morto";

        System.out.printf("""
                Monstro %s
                
                [Vida] - %d
                [Ataque] - %d
                [Defesa] %d
                [Status] - %s
                """, goblin.nome, goblin.vida, goblin.ataque, goblin.defesa, goblinEstaVivo);

        System.out.println("------------------------------------");
        System.out.printf("""
                Monstro %s
                
                [Vida] - %d
                [Ataque] - %d
                [Defesa] %d
                [Status] - %s
                """, esqueleto.nome, esqueleto.vida, esqueleto.ataque, esqueleto.defesa, esqueletoEstaVivo);

        System.out.println("------------------------------------");
        System.out.printf("""
                Monstro %s
                
                [Vida] - %d
                [Ataque] - %d
                [Defesa] %d
                [Status] - %s
                """, guardiaoSombrio.nome, guardiaoSombrio.vida, guardiaoSombrio.ataque, guardiaoSombrio.defesa, esqueletoEstaVivo);






    }
}

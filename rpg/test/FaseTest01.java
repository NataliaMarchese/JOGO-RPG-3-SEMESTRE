package rpg.test;

import rpg.dominio.Fase;
import rpg.dominio.Monstro;

public class FaseTest01 {

    public static void main(String[] args) {

        Fase florestaSombia = new Fase();

        florestaSombia.nome = "Floresta Sombria";

        Monstro goblin = new Monstro();
        goblin.nome = "Goblin";
        goblin.vida = 15;
        goblin.defesa = 1;


        florestaSombia.inimigo = goblin;

        System.out.printf("""
                Fase %s
                
                Monstro encontrado [%s]
                """, florestaSombia.nome, florestaSombia.inimigo.nome);
    }
}

package rpg.test;

import rpg.dominio.Arma;

public class ArmaTest01 {
    public static void main(String[] args) {

        Arma espadaMadeira = new Arma();
        Arma espadaFerro = new Arma();


        espadaMadeira.nome = "Espada de Madeira";
        espadaMadeira.bonusAtaque = 2;
        espadaMadeira.preco = 50;


        espadaFerro.nome = "Espada de Ferro";
        espadaFerro.bonusAtaque = 8;
        espadaFerro.preco = 150;


        System.out.printf("""
            %s
            [Bônus Ataque] - %d
            [Preço] - %.2f
            """, espadaMadeira.nome, espadaMadeira.bonusAtaque, espadaMadeira.preco);

        System.out.println("----------------------------------");


        System.out.printf("""
            %s
            [Bônus Ataque] - %d
            [Preço] - %.2f
            """, espadaFerro.nome, espadaFerro.bonusAtaque, espadaFerro.preco);
    }
}


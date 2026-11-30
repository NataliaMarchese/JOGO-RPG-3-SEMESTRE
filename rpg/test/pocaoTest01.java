package rpg.test;

import rpg.dominio.Pocao;

public class pocaoTest01 {
    public static void main(String[] args) {
    Pocao pocaoPequena = new Pocao();
    Pocao pocaoGrande = new Pocao();

    pocaoPequena.nome = "Porção Pequena";
    pocaoPequena.pontosCura = 50;
    pocaoPequena.preco= 25;

    pocaoGrande.nome = "Porção Grande";
    pocaoGrande.pontosCura = 50;
    pocaoGrande.preco= 25;

        System.out.printf("""
                %s
                [Pontos Cura] - %d
                [Preço] - %f
                """, pocaoPequena.nome, pocaoPequena.pontosCura, pocaoPequena.preco);
        System.out.println("--------------------------");
        System.out.printf("""
                %s
                [Pontos Cura] - %d
                [Preço] - %f
                """, pocaoGrande.nome, pocaoGrande.pontosCura, pocaoGrande.preco);



    }
}

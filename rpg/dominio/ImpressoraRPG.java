package rpg.dominio;

public class ImpressoraRPG {

    public void imprimirHeroi(Heroi heroi) {
        System.out.println("==================================");
        System.out.println(heroi.gerarResumo());
        imprimirInventario(heroi);
        System.out.println("==================================");
    }

    public void imprimirMonstro(Monstro monstro) {
        System.out.println("==================================");
        System.out.println(monstro.gerarResumo());
        System.out.println("==================================");
    }


    public void imprimirInventario(Heroi heroi) {
        System.out.println("------- INVENTÁRIO DO HERÓI -------");
        System.out.println("Herói: " + heroi.nome);
        System.out.println("Ouro Disponível: " + heroi.ouro + "G");
        System.out.println("Quantidade de Poções: " + (heroi.inventario != null ? heroi.inventario.quantidadePocoes : 0));

        if (heroi.inventario == null || heroi.inventario.armaequipada == null) {
            System.out.println("Arma Equipada: Nenhuma arma equipada.");
        } else {
            System.out.println("Arma Equipada: " + heroi.inventario.armaequipada.nome + " (+" + heroi.inventario.armaequipada.bonusAtaque + " Ataque)");
        }
    }
}


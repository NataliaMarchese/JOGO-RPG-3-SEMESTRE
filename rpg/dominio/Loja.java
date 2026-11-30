package rpg.dominio;

public class Loja {


    public boolean comprarPocao(Heroi heroi, Pocao pocao) {
        if (pocao.preco < 0) return false;
        if (heroi.ouro >= pocao.preco && heroi.inventario != null) {
            heroi.ouro -= pocao.preco;
            heroi.inventario.quantidadePocoes++;
            return true;
        }
        return false;
    }


    public boolean comprarArma(Heroi heroi, Arma arma) {
        if (arma.preco < 0) return false;
        if (heroi.ouro >= arma.preco && heroi.inventario != null) {
            heroi.ouro -= arma.preco;
            heroi.inventario.armaequipada = arma;
            return true;
        }
        return false;
    }
}

package rpg.dominio;

public class Heroi {
    public  String nome;
    public int vida;
    public int vidaMaxima;
    public int ataque;
    public int defesa;
    public int nivel;
    public int experiencia;
    public int ouro;
    public Inventario inventario;

    public boolean estaVivo(){
        return vida > 0;
    }

    public int calcularAtaqueTotal(){
        if (inventario == null || inventario.armaequipada == null){
            return ataque;

        }
        return ataque + inventario.armaequipada.bonusAtaque;
    }
    public String gerarResumo() {
        return "Nome: " + nome + " | Nível: " + nivel + " | Vida: " + vida + "/" + vidaMaxima + " | Ataque Base: " + ataque + " | Defesa: " + defesa;
    }

    public int calcularDano(int defesaInimigo) {
        int dano = calcularAtaqueTotal() - defesaInimigo;
        return dano < 1 ? 1 : dano; // Dano mínimo é sempre 1
    }


    public void receberDano(int dano) {
        if (dano > 0) {
            this.vida -= dano;
            if (this.vida < 0) {
                this.vida = 0; // Vida não pode ser menor que zero
            }
        }
    }


    public boolean usarPocao(Pocao pocao) {
        if (this.inventario == null || this.inventario.quantidadePocoes <= 0) {
            System.out.println("Você não tem poções!");
            return false;
        }
        if (this.vida >= this.vidaMaxima) {
            System.out.println("Sua vida já está cheia!");
            return false;
        }


        this.vida += pocao.pontosCura;
        if (this.vida > this.vidaMaxima) {
            this.vida = this.vidaMaxima;
        }

        this.inventario.quantidadePocoes--;
        return true;
    }

    public void receberRecompensa(Monstro monstro) {
        this.ouro += monstro.ouroRecompensa;
        this.experiencia += monstro.experienciaRecompensa;
        System.out.println("Você ganhou " + monstro.ouroRecompensa + " de ouro e " + monstro.experienciaRecompensa + " de XP!");

        // Chama a verificação para ver se o herói passa de nível
        verificarSubidaDeNivel();
    }


    public void verificarSubidaDeNivel() {
        int xpNecessaria = this.nivel * 100;
        while (this.experiencia >= xpNecessaria) {
            this.experiencia -= xpNecessaria;
            this.nivel++;
            this.ataque += 3;
            this.vidaMaxima += 10;
            this.vida = this.vidaMaxima; // Cura totalmente ao subir de nível
            System.out.println("✨ PARABÉNS! Você subiu para o nível " + this.nivel + "! Seus atributos aumentaram!");
            xpNecessaria = this.nivel * 100;
        }
    }
}

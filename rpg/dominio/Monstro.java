package rpg.dominio;

public class Monstro {
    public String nome;
    public int vida;
    public int ataque;
    public int defesa;
    public int ouroRecompensa;
    public int experienciaRecompensa;

    public boolean estaVivo() {
        return vida > 0;
    }

    public String gerarResumo() {
        return "Inimigo: " + nome + " | Vida: " + vida + " | Ataque: " + ataque + " | Defesa: " + defesa;
    }

    public int calcularDano(int defesaHeroi) {
        int dano = this.ataque - defesaHeroi;
        return dano < 1 ? 1 : dano; // Dano mínimo é 1
    }


    public void receberDano(int dano) {
        if (dano > 0) {
            this.vida -= dano;
            if (this.vida < 0) {
                this.vida = 0;
            }
        }
    }
}

package rpg.dominio;

public class CadastroHeroi {


    public void cadastrar(Heroi heroi, String nome, int vidaMaxima, int ataque, int defesa) {
        if (nome == null || nome.trim().isEmpty()) {
            System.out.println("[Erro Cadastro]: O nome não pode ser vazio.");
            return;
        }
        if (vidaMaxima <= 0) {
            System.out.println("[Erro Cadastro]: A vida máxima deve ser maior que zero.");
            return;
        }
        if (ataque < 0) {
            System.out.println("[Erro Cadastro]: O ataque não pode ser negativo.");
            return;
        }
        if (defesa < 0) {
            System.out.println("[Erro Cadastro]: A defesa não pode ser negativa.");
            return;
        }

        heroi.nome = nome;
        heroi.vidaMaxima = vidaMaxima;
        heroi.vida = vidaMaxima;
        heroi.ataque = ataque;
        heroi.defesa = defesa;
        heroi.nivel = 1;
        heroi.experiencia = 0;
        heroi.ouro = 30;

        Inventario novoInventario = new Inventario();
        novoInventario.quantidadePocoes = 2;
        novoInventario.armaequipada = null;
        heroi.inventario = novoInventario;

        System.out.println("Herói " + nome + " cadastrado com sucesso!");
    }
}

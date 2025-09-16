package dia15;
class Personagem {
    String nome;
    int vida = 100;
    void sofrerDano(int dano) {
        vida -= dano;
        if (vida < 0) vida = 0;
        System.out.println(nome + " sofreu " + dano + " de dano. Vida atual: " + vida);
    }
    void curar(int cura) {
        vida += cura;
        if (vida > 100) vida = 100;
        System.out.println(nome + " recuperou " + cura + " de vida. Vida atual: " + vida);
    
    void exibirStatus() {
        System.out.println("Personagem: " + nome + " | Vida: " + vida);
    }
}
public class Jogo {
    public static void main(String[] args) {
        Personagem p1 = new Personagem();
        p1.nome = "Guerreiro";
        p1.exibirStatus();
        p1.sofrerDano(30);
        p1.curar(20);
        p1.sofrerDano(100);
    }
}

// O sistema deve armazenar os dados do personagem (Nome, Vida) e permitir sofrer dano, curar e exibir status.
// Nome da classe: Personagem; Atributos: Nome, Vida; Métodos: sofrerDano(), curar(), exibirStatus().


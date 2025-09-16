package dia15;
class Cachorro {
    String nome;
    String raca;
    int idade;
    void exibirInfo() {
        System.out.println("Nome: " + nome + " | Raça:" + raca + " | Idade: " + idade);
    }
}
public class Petshop {
    public static void main(String[] args) {
        Cachorro c1 = new Cachorro();
        c1.nome = "Pipoca";
        c1.raca = "Yorkshire";
        c1.idade = 9;
        c1.exibirInfo();
        System.out.println();
        Cachorro c2 = new Cachorro();
        c2.nome = "Bela";
        c2.raca = "Pug";
        c2.idade = 3;
        c2.exibirInfo();
    }
}

// O sistema deve armazenar os dados do cachorro (Nome, raça, idade) e possibilitar a exibição do cadastro.
// Nome da classe: Cachorro; Atributos: Nome, raça, idade; Métodos: exibirInfo().


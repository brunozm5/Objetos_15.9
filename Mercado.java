package dia15;
class Produto {
    String nome;
    double preco;
    int quantidade;
    void calcularTotal() {
        double total = preco * quantidade;
        System.out.println("Total gasto: R$" + total);
    }
    void exibirInfo() {
        System.out.println("Produto: " + nome + " | Preço: R$" + preco + " | Quantidade: " + quantidade);
    }
}
public class Mercado {
    public static void main(String[] args) {
        Produto p1 = new Produto();
        p1.nome = "Arroz";
        p1.preco = 5.50;
        p1.quantidade = 3;
        p1.exibirInfo();
        p1.calcularTotal();
        System.out.println();
        Produto p2 = new Produto();
        p2.nome = "Leite";
        p2.preco = 4.00;
        p2.quantidade = 2;
        p2.exibirInfo();
        p2.calcularTotal();
    }
}

// O sistema deve armazenar os dados do produtos (Nome, Preco, Qtd) e permitir cálculo do valor total (Preco x Qtd).
// Nome da classe: Produto; Atributos: Nome, Preco, Quantidade; Métodos: calcularTotal(), exibirInfo().


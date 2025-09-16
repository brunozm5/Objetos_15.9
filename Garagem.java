package dia15;
class Carro {
    String marca;
    String modelo;
    int ano;
    void exibirInfo() {
        System.out.println("Marca: " + marca + " | Modelo:" + modelo + " | Ano: " + ano);
    }
}
public class Garagem {
    public static void main(String[] args) {
        Carro c1 = new Carro();
        c1.marca = "Ford";
        c1.modelo = "Explorer";
        c1.ano = 2006;
        c1.exibirInfo();
        System.out.println();
        Carro c2 = new Carro();
        c2.marca = "Chevrolet";
        c2.modelo = "Onix";
        c2.ano = 1997;
        c2.exibirInfo();
    }
}

// O sistema deve amazenar os dados do carro que chega na garagem (Marca, modelo, ano) e permitir a exibição dos dados.
// Nome da classe: Carro; Atributos: Marca, modelo, ano; Métodos: exibirCarro().

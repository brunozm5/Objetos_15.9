package dia15;
class Funcionario {
    String nome;
    double salarioBase;
    void exibirInfo() {
        System.out.println("Funcionário: " + nome + " | Salário Base: R$" + salarioBase);
    }
}
    void exibirInfo() {
        System.out.println("Gerente: " + nome + " | Setor: " + setor + " | Salário Base: R$" + salarioBase);
    }
}
    void exibirInfo() {
        System.out.println("Vendedor: " + nome + " | Comissão: R$" + comissao + " | Salário Base: R$" + salarioBase);
    }
}
public class Empresa {
    public static void main(String[] args) {
        Gerente g1 = new Gerente();
        g1.nome = "Marcos";
        g1.salarioBase = 5000;
        g1.setor = "TI";
        g1.exibirInfo();
        System.out.println();
        Vendedor v1 = new Vendedor();
        v1.nome = "Paula";
        v1.salarioBase = 2000;
        v1.comissao = 500;
        v1.exibirInfo();
    }
}

// O sistema deve armazenar os dados do funcionário (Nome, Salário Base) e permitir especialização para gerente e vendedor.
// Nome das classes: Funcionario, Gerente, Vendedor; Atributos: Nome, Salário Base (+ setor ou comissão); Métodos: exibirInfo().

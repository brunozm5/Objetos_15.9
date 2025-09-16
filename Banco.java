package dia15;
class Conta {
    int numero;
    double saldo;
    void depositar(double valor) {
        saldo += valor;
        System.out.println("Depósito de R$" + valor + " realizado. Saldo atual: R$" + saldo);
    }
    void sacar(double valor) {
        if (valor <= saldo) {
            saldo -= valor;
            System.out.println("Saque de R$" + valor + " realizado. Saldo atual: R$" + saldo);
        } else {
            System.out.println("Saldo insuficiente para saque!");
        }
    }
    void exibirInfo() {
        System.out.println("Conta nº: " + numero + " | Saldo: R$" + saldo);
    }
}
public class Banco {
    public static void main(String[] args) {
        Conta c1 = new Conta();
        c1.numero = 123;
        c1.saldo = 500;
        c1.exibirInfo();
        c1.depositar(200);
        c1.sacar(100);
        c1.sacar(700);
    }
}


// O sistema deve armazenar os dados da conta (Número, Saldo) e possibilitar depósitos, saques e exibição.
// Nome da classe: Conta; Atributos: Número, Saldo; Métodos: depositar(), sacar(), exibirInfo().


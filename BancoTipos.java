package dia15;
class ContaBancaria {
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
            System.out.println("Saldo insuficiente!");
        }
    }
    void exibirInfo() {
        System.out.println("Conta nº: " + numero + " | Saldo: R$" + saldo);
    }
}
class ContaCorrente {
    void sacar(double valor) {
        double total = valor + taxaSaque;
        if (total <= saldo) {
            saldo -= total;
            System.out.println("Saque de R$" + valor + " realizado (Taxa: R$" + taxaSaque + "). Saldo atual: R$" + saldo);
        } else {
            System.out.println("Saldo insuficiente para saque com taxa!");
        }
    }
}
class ContaPoupanca extends ContaBancaria {
    double taxaJuros;
    void renderJuros() {
        double rendimento = saldo * taxaJuros;
        saldo += rendimento;
        System.out.println("Rendimento de R$" + rendimento + " aplicado. Saldo atual: R$" + saldo);
    }
}
public class BancoTipos {
    public static void main(String[] args) {
        ContaCorrente cc = new ContaCorrente();
        cc.numero = 111;
        cc.saldo = 1000;
        cc.taxaSaque = 2.5;
        cc.exibirInfo();
        cc.sacar(100);
        cc.depositar(200);
        System.out.println();
        ContaPoupanca cp = new ContaPoupanca();
        cp.numero = 222;
        cp.saldo = 500;
        cp.taxaJuros = 0.05;
        cp.exibirInfo();
        cp.renderJuros();
    }
}

// O sistema deve armazenar os dados da conta (Número, Saldo) e permitir operações diferentes de acordo com o tipo de conta.
// Nome das classes: ContaBancaria, ContaCorrente, ContaPoupanca; Atributos: Número, Saldo (+ taxaSaque ou taxaJuros); 
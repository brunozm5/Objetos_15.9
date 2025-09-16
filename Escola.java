package dia15;

class Aluno {
    String nome;
    double nota1;
    double nota2;
    void exibirInfo() {
        double media = (nota1 + nota2) / 2;
        System.out.println("Aluno: " + nome + " | Nota1: " + nota1 + " | Nota2: " + nota2 + " | Média: " + media);
        if (media >= 7) {
            System.out.println("Situação: Aprovado");
        } else {
            System.out.println("Situação: Reprovado");
        }
    }
}
public class Escola {
    public static void main(String[] args) {
        Aluno a1 = new Aluno();
        a1.nome = "Carlos";
        a1.nota1 = 8.5;
        a1.nota2 = 7.0;
        a1.exibirInfo();
        System.out.println();
        Aluno a2 = new Aluno();
        a2.nome = "Ana";
        a2.nota1 = 5.5;
        a2.nota2 = 6.0;
        a2.exibirInfo();
    }
}

// O sistema deve armazenar os dados dos alunos (Nome, Nota1, Nota2) e possibilitar a exibição do cadastro com o resultado.
// Nome da classe: Aluno; Atributos: Nome, Nota1, Nota2; Métodos: exibirInfo().


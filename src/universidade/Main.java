package universidade;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println();

        System.out.println("========PROGRAMA DE CÁLCULO MÉDIA UNIVERSITÁRIA========");
        System.out.println();

        System.out.println("Entre com o nome do aluno.");
        String nome = sc.nextLine();
        System.out.println("Entre com o nome da disciplina.");
        String disciplina = sc.nextLine();
        System.out.println("Entre com as três notas da disciplina.");
        double n1 = sc.nextDouble();
        double n2 = sc.nextDouble();
        double n3 = sc.nextDouble();
        Matricula m1 = new Matricula(nome,disciplina,n1,n2,n3);
        System.out.println();

        System.out.println("=============DADOS DO ALUNO==========");
        System.out.println();

        System.out.println(m1.toString());

    }
    
}

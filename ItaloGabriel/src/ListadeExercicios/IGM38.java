package ListadeExercicios;

public class IGM38 {
    public static void main(String[] args) {
        System.out.println("*******************************");
        System.out.println("* Aluno: Ítalo Gabriel Mesquita de Lima - RA 0024042 ");
        System.out.println("* Classe IGM38 - Confirmar saída com 's'");
        System.out.println("*******************************");

        java.util.Scanner sc = new java.util.Scanner(System.in);
        char resposta;

        do {
            System.out.println("Executando o programa...");
            System.out.print("Deseja sair? (s/n): ");
            resposta = sc.next().charAt(0);
        } while (resposta != 's' && resposta != 'S');

        System.out.println("Programa encerrado.");
        sc.close();
    }
}


package ListadeExercicios;

public class IGM15 {
    public static void main(String[] args) {
        System.out.println("*******************************");
        System.out.println("* Aluno: Ítalo Gabriel Mesquita de Lima - RA 0024042 ");
        System.out.println("* Classe IGM15 - Fatorial de um número");
        System.out.println("*******************************");

        java.util.Scanner sc = new java.util.Scanner(System.in);

        System.out.print("Digite um número: ");
        int n = sc.nextInt();
        int fat = 1;

        for (int i = 1; i <= n; i++) {
            fat *= i;
        }

        System.out.println("O fatorial de " + n + " é: " + fat);
        sc.close();
    }
}


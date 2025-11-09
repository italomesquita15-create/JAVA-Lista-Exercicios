package ListadeExercicios;

public class IGM26 {
    public static void main(String[] args) {
        System.out.println("*******************************");
        System.out.println("* Aluno: Ítalo Gabriel Mesquita de Lima - RA 0024042 ");
        System.out.println("* Classe IGM26 - Número primo com while");
        System.out.println("*******************************");

        java.util.Scanner sc = new java.util.Scanner(System.in);
        System.out.print("Digite um número: ");
        int n = sc.nextInt();

        int i = 1, divisores = 0;

        while (i <= n) {
            if (n % i == 0) divisores++;
            i++;
        }

        if (divisores == 2)
            System.out.println(n + " é primo.");
        else
            System.out.println(n + " não é primo.");

        sc.close();
    }
}


package ListadeExercicios;

public class IGM19 {
    public static void main(String[] args) {
        System.out.println("*******************************");
        System.out.println("* Aluno: Ítalo Gabriel Mesquita de Lima - RA 0024042 ");
        System.out.println("* Classe IGM19 - Verificar se um número é primo");
        System.out.println("*******************************");

        java.util.Scanner sc = new java.util.Scanner(System.in);
        System.out.print("Digite um número: ");
        int n = sc.nextInt();
        int divisores = 0;

        for (int i = 1; i <= n; i++) {
            if (n % i == 0) divisores++;
        }

        if (divisores == 2)
            System.out.println(n + " é primo.");
        else
            System.out.println(n + " não é primo.");

        sc.close();
    }
}

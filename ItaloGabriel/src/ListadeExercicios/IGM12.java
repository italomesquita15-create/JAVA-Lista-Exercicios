package ListadeExercicios;

public class IGM12 {
    public static void main(String[] args) {
        System.out.println("*******************************");
        System.out.println("* Aluno: Ítalo Gabriel Mesquita de Lima - RA 0024042");
        System.out.println("* Classe IGM12 - Tabuada de um número");
        System.out.println("*******************************");

        java.util.Scanner sc = new java.util.Scanner(System.in);

        System.out.print("Digite um número para ver sua tabuada: ");
        int n = sc.nextInt();

        for (int i = 1; i <= 10; i++) {
            System.out.println(n + " x " + i + " = " + (n * i));
        }

        sc.close();
    }
}


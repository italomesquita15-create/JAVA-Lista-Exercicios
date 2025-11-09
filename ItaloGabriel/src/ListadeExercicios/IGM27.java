package ListadeExercicios;

public class IGM27 {
    public static void main(String[] args) {
        System.out.println("*******************************");
        System.out.println("* Aluno: Ítalo Gabriel Mesquita de Lima - RA 0024042 ");
        System.out.println("* Classe IGM27 - Quantidade de números ímpares digitados");
        System.out.println("*******************************");

        java.util.Scanner sc = new java.util.Scanner(System.in);
        int i = 1, impares = 0;

        while (i <= 10) {
            System.out.print("Digite o " + i + "º número: ");
            int num = sc.nextInt();
            if (num % 2 != 0) impares++;
            i++;
        }

        System.out.println("Quantidade de ímpares digitados: " + impares);
        sc.close();
    }
}


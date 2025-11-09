package ListadeExercicios;

public class IGM22 {
    public static void main(String[] args) {
        System.out.println("*******************************");
        System.out.println("* Aluno: Ítalo Gabriel Mesquita de Lima - RA 0024042 ");
        System.out.println("* Classe IGM22 - Soma de números até digitar zero");
        System.out.println("*******************************");

        java.util.Scanner sc = new java.util.Scanner(System.in);
        int soma = 0;
        int num;

        System.out.print("Digite um número (0 para sair): ");
        num = sc.nextInt();

        while (num != 0) {
            soma += num;
            System.out.print("Digite outro número (0 para sair): ");
            num = sc.nextInt();
        }

        System.out.println("Soma total = " + soma);
        sc.close();
    }
}


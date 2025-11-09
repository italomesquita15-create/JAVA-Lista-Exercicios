package ListadeExercicios;

public class IGM40 {
    public static void main(String[] args) {
        System.out.println("*******************************");
        System.out.println("* Aluno: Ítalo Gabriel Mesquita de Lima - RA 0024042 ");
        System.out.println("* Classe IGM40 - Ler números e mostrar o maior (até digitar negativo)");
        System.out.println("*******************************");

        java.util.Scanner sc = new java.util.Scanner(System.in);
        int num, maior = Integer.MIN_VALUE;

        do {
            System.out.print("Digite um número (negativo para sair): ");
            num = sc.nextInt();

            if (num >= 0 && num > maior)
                maior = num;
        } while (num >= 0);

        if (maior != Integer.MIN_VALUE)
            System.out.println("O maior número digitado foi: " + maior);
        else
            System.out.println("Nenhum número válido foi digitado.");

        sc.close();
    }
}


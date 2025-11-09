package ListadeExercicios;

public class IGM29 {
    public static void main(String[] args) {
        System.out.println("*******************************");
        System.out.println("* Aluno: Ítalo Gabriel Mesquita de Lima - RA 0024042 ");
        System.out.println("* Classe IGM29 - Contar dígitos de um número");
        System.out.println("*******************************");

        java.util.Scanner sc = new java.util.Scanner(System.in);
        System.out.print("Digite um número positivo: ");
        int num = sc.nextInt();

        int contador = 0;
        while (num > 0) {
            num /= 10;
            contador++;
        }

        System.out.println("O número tem " + contador + " dígitos.");
        sc.close();
    }
}


package ListadeExercicios;

public class IGM39 {
    public static void main(String[] args) {
        System.out.println("*******************************");
        System.out.println("* Aluno: Ítalo Gabriel Mesquita de Lima - RA 0024042 ");
        System.out.println("* Classe IGM39 - Validar número entre 1 e 5");
        System.out.println("*******************************");

        java.util.Scanner sc = new java.util.Scanner(System.in);
        int num;

        do {
            System.out.print("Digite um número entre 1 e 5: ");
            num = sc.nextInt();
        } while (num < 1 || num > 5);

        System.out.println("Número válido digitado: " + num);
        sc.close();
    }
}

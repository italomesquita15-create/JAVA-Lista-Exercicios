package ListadeExercicios;

public class IGM24 {
    public static void main(String[] args) {
        System.out.println("*******************************");
        System.out.println("* Aluno: Ítalo Gabriel Mesquita de Lima - RA 0024042 ");
        System.out.println("* Classe IGM24 - Verificar se um número é positivo");
        System.out.println("*******************************");

        java.util.Scanner sc = new java.util.Scanner(System.in);
        int num = -1;

        while (num <= 0) {
            System.out.print("Digite um número positivo: ");
            num = sc.nextInt();
        }

        System.out.println("Número válido digitado: " + num);
        sc.close();
    }
}


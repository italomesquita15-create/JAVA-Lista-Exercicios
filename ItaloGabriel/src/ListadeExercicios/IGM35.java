package ListadeExercicios;

public class IGM35 {
    public static void main(String[] args) {
        System.out.println("*******************************");
        System.out.println("* Aluno: Ítalo Gabriel Mesquita de Lima - RA 0024042 ");
        System.out.println("* Classe IGM35 - Número positivo obrigatório");
        System.out.println("*******************************");

        java.util.Scanner sc = new java.util.Scanner(System.in);
        int num;

        do {
            System.out.print("Digite um número positivo: ");
            num = sc.nextInt();
        } while (num <= 0);

        System.out.println("Número válido: " + num);
        sc.close();
    }
}


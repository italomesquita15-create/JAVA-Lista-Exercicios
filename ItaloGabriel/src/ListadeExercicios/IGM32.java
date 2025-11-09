package ListadeExercicios;

public class IGM32 {
    public static void main(String[] args) {
        System.out.println("*******************************");
        System.out.println("* Aluno: Ítalo Gabriel Mesquita de Lima - RA 0024042 ");
        System.out.println("* Classe IGM32 - Tabuada de um número com do...while");
        System.out.println("*******************************");

        java.util.Scanner sc = new java.util.Scanner(System.in);
        System.out.print("Digite um número: ");
        int n = sc.nextInt();

        int i = 1;
        do {
            System.out.println(n + " x " + i + " = " + (n * i));
            i++;
        } while (i <= 10);

        sc.close();
    }
}


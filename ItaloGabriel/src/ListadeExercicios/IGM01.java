package ListadeExercicios;
public class IGM01 {
    public static void main(String[] args) {
    	System.out.println("*******************************");
        System.out.println("* Aluno: Ítalo Gabriel Mesquita de Lima - RA 0024042 ");
        System.out.println("* Classe IGM01 - Número positivo ou negativo");
        System.out.println("*******************************");
        java.util.Scanner sc = new java.util.Scanner(System.in);

        System.out.print("Digite um número: ");
        int num = sc.nextInt();

        if (num > 0)
            System.out.println("O número é positivo.");
        else if (num < 0)
            System.out.println("O número é negativo.");
        else
            System.out.println("O número é zero.");

        sc.close();
    }
}

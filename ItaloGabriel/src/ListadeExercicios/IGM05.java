package ListadeExercicios;

public class IGM05 {
    public static void main(String[] args) {
    	System.out.println("*******************************");
        System.out.println("* Aluno: Ítalo Gabriel Mesquita de Lima - RA 0024042 ");
        System.out.println("* Classe IGM05 - Notas e aprovação");
        System.out.println("*******************************");
        java.util.Scanner sc = new java.util.Scanner(System.in);

        System.out.print("Digite a nota: ");
        double nota = sc.nextDouble();

        if (nota >= 7)
            System.out.println("Aprovado!");
        else if (nota >= 5)
            System.out.println("Recuperação.");
        else
            System.out.println("Reprovado.");

        sc.close();
    }
}

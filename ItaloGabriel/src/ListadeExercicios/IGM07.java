package ListadeExercicios;

public class IGM07 {
    public static void main(String[] args) {
    	System.out.println("*******************************");
        System.out.println("* Aluno: Ítalo Gabriel Mesquita de Lima - RA 0024042 ");
        System.out.println("* Classe IGM07 - Triângulo válido");
        System.out.println("*******************************");
        java.util.Scanner sc = new java.util.Scanner(System.in);

        System.out.print("Lado A: ");
        int a = sc.nextInt();
        System.out.print("Lado B: ");
        int b = sc.nextInt();
        System.out.print("Lado C: ");
        int c = sc.nextInt();

        if (a + b > c && a + c > b && b + c > a)
            System.out.println("Os lados formam um triângulo.");
        else
            System.out.println("Os lados não formam um triângulo.");

        sc.close();
    }
}

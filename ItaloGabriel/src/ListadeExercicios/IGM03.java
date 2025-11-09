package ListadeExercicios;
public class IGM03 {
    public static void main(String[] args) {
    	System.out.println("*******************************");
        System.out.println("* Aluno: Ítalo Gabriel Mesquita de Lima - RA 0024042 ");
        System.out.println("* Classe IGM03 - Maior de dois números");
        System.out.println("*******************************");
        java.util.Scanner sc = new java.util.Scanner(System.in);

        System.out.print("Digite o primeiro número: ");
        int a = sc.nextInt();
        System.out.print("Digite o segundo número: ");
        int b = sc.nextInt();

        if (a > b)
            System.out.println("O maior é: " + a);
        else if (b > a)
            System.out.println("O maior é: " + b);
        else
            System.out.println("Os dois são iguais.");

        sc.close();
    }
}

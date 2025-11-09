package ListadeExercicios;

public class IGM10 {
    public static void main(String[] args) {
        System.out.println("*******************************");
        System.out.println("* Aluno: Ítalo Gabriel Mesquita de Lima - RA 0024042 ");
        System.out.println("* Classe IGM10 - Ano bissexto");
        System.out.println("*******************************");

        java.util.Scanner sc = new java.util.Scanner(System.in);

        System.out.print("Digite o ano: ");
        int ano = sc.nextInt();

        if ((ano % 4 == 0 && ano % 100 != 0) || (ano % 400 == 0))
            System.out.println("O ano é bissexto.");
        else
            System.out.println("O ano não é bissexto.");

        sc.close();
    }
}


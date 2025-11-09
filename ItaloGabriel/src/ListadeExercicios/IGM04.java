package ListadeExercicios;

public class IGM04 {
    public static void main(String[] args) {
    	System.out.println("*******************************");
        System.out.println("* Aluno: Ítalo Gabriel Mesquita de Lima - RA 0024042 ");
        System.out.println("* Classe IGM04 - Pode votar?");
        System.out.println("*******************************");
        java.util.Scanner sc = new java.util.Scanner(System.in);

        System.out.print("Digite sua idade: ");
        int idade = sc.nextInt();

        if (idade >= 16)
            System.out.println("Você pode votar.");
        else
            System.out.println("Você ainda não pode votar.");

        sc.close();
    }
}


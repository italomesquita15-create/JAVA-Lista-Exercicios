package ListadeExercicios;

public class IGM34 {
    public static void main(String[] args) {
        System.out.println("*******************************");
        System.out.println("* Aluno: Ítalo Gabriel Mesquita de Lima - RA 0024042 ");
        System.out.println("* Classe IGM34 - Pedir senha até acertar");
        System.out.println("*******************************");

        java.util.Scanner sc = new java.util.Scanner(System.in);
        final int senhaCorreta = 1111;
        int senha;

        do {
            System.out.print("Digite a senha: ");
            senha = sc.nextInt();
        } while (senha != senhaCorreta);

        System.out.println("Acesso liberado!");
        sc.close();
    }
}


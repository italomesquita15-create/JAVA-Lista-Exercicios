package ListadeExercicios;

public class IGM23 {
    public static void main(String[] args) {
        System.out.println("*******************************");
        System.out.println("* Aluno: Ítalo Gabriel Mesquita de Lima - RA 0024042 ");
        System.out.println("* Classe IGM23 - Senha correta");
        System.out.println("*******************************");

        java.util.Scanner sc = new java.util.Scanner(System.in);
        final String senhaCorreta = "1234";
        String senha = "";

        while (!senha.equals(senhaCorreta)) {
            System.out.print("Digite a senha: ");
            senha = sc.nextLine();
        }

        System.out.println("Acesso liberado!");
        sc.close();
    }
}


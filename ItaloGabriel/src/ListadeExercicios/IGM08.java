package ListadeExercicios;

public class IGM08 {
    public static void main(String[] args) {
    	System.out.println("*******************************");
        System.out.println("* Aluno: Ítalo Gabriel Mesquita de Lima - RA 0024042 ");
        System.out.println("* Classe IGM08 - Login simples");
        System.out.println("*******************************");
        java.util.Scanner sc = new java.util.Scanner(System.in);

        final String usuarioCorreto = "admin";
        final String senhaCorreta = "1234";

        System.out.print("Usuário: ");
        String usuario = sc.next();
        System.out.print("Senha: ");
        String senha = sc.next();

        if (usuario.equals(usuarioCorreto) && senha.equals(senhaCorreta))
            System.out.println("Login realizado com sucesso!");
        else
            System.out.println("Usuário ou senha incorretos.");

        sc.close();
    }
}


package ListadeExercicios;

public class IGM33 {
    public static void main(String[] args) {
        System.out.println("*******************************");
        System.out.println("* Aluno: Ítalo Gabriel Mesquita de Lima - RA 0024042 ");
        System.out.println("* Classe IGM33 - Menu com opção de sair");
        System.out.println("*******************************");

        java.util.Scanner sc = new java.util.Scanner(System.in);
        int opcao;

        do {
            System.out.println("\nMENU:");
            System.out.println("1 - Mensagem");
            System.out.println("2 - Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();

            if (opcao == 1) {
                System.out.println("Você escolheu a mensagem!");
            }
        } while (opcao != 2);

        System.out.println("Programa encerrado.");
        sc.close();
    }
}


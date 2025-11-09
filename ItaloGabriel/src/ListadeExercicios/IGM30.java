package ListadeExercicios;

public class IGM30 {
    public static void main(String[] args) {
        System.out.println("*******************************");
        System.out.println("* Aluno: Ítalo Gabriel Mesquita de Lima - RA 0024042 ");
        System.out.println("* Classe IGM30 - Menu até escolher sair");
        System.out.println("*******************************");

        java.util.Scanner sc = new java.util.Scanner(System.in);
        int opcao = 0;

        while (opcao != 3) {
            System.out.println("\nMENU");
            System.out.println("1 - Dizer olá");
            System.out.println("2 - Mostrar data/hora");
            System.out.println("3 - Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();

            if (opcao == 1)
                System.out.println("Olá, usuário!");
            else if (opcao == 2)
                System.out.println("Data/Hora atual: " + java.time.LocalDateTime.now());
            else if (opcao != 3)
                System.out.println("Opção inválida!");
        }

        System.out.println("Encerrando o programa...");
        sc.close();
    }
}


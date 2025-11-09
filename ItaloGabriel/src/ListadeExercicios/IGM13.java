package ListadeExercicios;

public class IGM13 {
    public static void main(String[] args) {
        System.out.println("*******************************");
        System.out.println("* Aluno: Ítalo Gabriel Mesquita de Lima - RA 0024042");
        System.out.println("* Classe IGM13 - Soma dos 100 primeiros números naturais");
        System.out.println("*******************************");

        int soma = 0;

        for (int i = 1; i <= 100; i++) {
            soma += i;
        }

        System.out.println("A soma de 1 até 100 é: " + soma);
    }
}


package ListadeExercicios;

public class IGM28 {
    public static void main(String[] args) {
        System.out.println("*******************************");
        System.out.println("* Aluno: Ítalo Gabriel Mesquita de Lima - RA 0024042 ");
        System.out.println("* Classe IGM28 - Soma dos pares entre 1 e 100");
        System.out.println("*******************************");

        int i = 1, soma = 0;

        while (i <= 100) {
            if (i % 2 == 0) soma += i;
            i++;
        }

        System.out.println("Soma dos números pares entre 1 e 100: " + soma);
    }
}

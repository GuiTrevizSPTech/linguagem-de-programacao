package school.sptech;

public class ArquivoLegal {
    public static void main(String[] args) {
        // Isso é um comentário blableblibloblublão

        /*
        * Blablabla
        * blebleble
        * bliblibli
        * blobloblo
        * blublublu
        * blãoblãoblão
        * */

        // Prints
        System.out.println("Hello World");
        System.out.println("General Kenobi");

        System.out.print("My name is Guilherme.\n");
        System.out.print("What is your name?");

        // Variáveis Wrapper
        // variáveis Wrapper permitem ter um valor igual a nulo
        // TODO: Attention!!!
        String nome = "Guilherme"; // Texto é um vetor de char
        Character primeiraLetra = 'G'; // Wrapper do char
        Integer idade = 19; // Números Inteiros
        Double altura = 1.75; // Números de Ponto Flutuante (decimais)
        Boolean casado = false; // Booleano

        String endereco = "rua Xpto", cep;


        cep = "0134934";
        idade = 20;

        // Variáveis de Tipos Primitivos
        // As variáveis de tipo primitivo
        char letra = 'A';
        int numero = 65;
        double profundidade = 2.5;
        boolean nadar = true;


        String nome1 = "Emma";
        String nome2 = "emma";

        // equals / equalsIgnoreCase

        if (nome1.equalsIgnoreCase(nome2)) {
            System.out.println("É igual.");
        } else {
            System.out.println("É diferente.");
        }

        if (letra == numero) {
            System.out.println("A = 65");
        }

        int contador = 0;
        while (contador < 5) {
            System.out.println("Vez " + contador);
            contador++;
        }

        /*
        * int a,b;
        * a = 2;
        * a++; (a = 3)
        * ++a; (a = 4)
        * b = a++; (b = 4, a = 5)
        * b = ++a; (a = 6, b = 6)
        * */

        for (int i = 0; i < 5; i++) {
            System.out.println("Vez " + (i + 1));
        }
    }
}

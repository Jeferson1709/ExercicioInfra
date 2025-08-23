import java.util.Scanner;

// Classe principal do programa
public class ExercicioInfra2 {

    // Unidade de Controle (UC): valida intervalo
    public static boolean isForaDoIntervalo(int valor) {

        return valor < 0 || valor > 100;

    }

    public static void main(String[] args) {
        // Entrada do usuário.
        Scanner scanner = new Scanner(System.in);

        // Definindo nossos objetos
        Numero n1 = new Numero();
        Numero n2 = new Numero();
        ULA ula = new ULA();
        Registrador registrador = new Registrador();

        // Menssagem inicial para usuário.
        System.out.println("Soma de 2 números (entre 0 e 100)");
        System.out.println();
        // Entrada do Primeiro Número

        while (isForaDoIntervalo(n1.getValor())) {

            System.out.print("Digite o primeiro número entre 0 e 100: ");

            if (scanner.hasNextInt()) {

                n1.setValor(scanner.nextInt());

                if (isForaDoIntervalo(n1.getValor())) {

                    System.out.println("O número deve estar entre 0 e 100. Você Digitou: " + n1.getValor());
                    System.out.println();
                }
            } else {

                System.out.println();
                System.out.println("Entrada inválida! Digite números inteiros. ");
                System.out.println();

                scanner.next();
            }
        }

        System.out.println();
        // Entrada do Segundo Número
        while (isForaDoIntervalo(n2.getValor())) {

            System.out.print("Digite um segundo número entre 0 e 100: ");

            if (scanner.hasNextInt()) {

                n2.setValor(scanner.nextInt());

                if (isForaDoIntervalo(n2.getValor())) {
                    System.out.println();
                    System.out.println("O número deve estar entre 0 e 100. Você Digitou: " + n2.getValor());
                    System.out.println();
                }
            } else {
                System.out.println();
                System.out.println("Entrada inválida!");
                System.out.println();
                scanner.next();
            }
        }

        // Execução da soma na ULA
        int resultado = ula.somar(n1.getValor(), n2.getValor());

        // Armazenando resultado no registrador
        registrador.armazenar(resultado);
        System.out.println();
        // Saída final
        System.out.println("Resultado da soma: " + resultado);

        scanner.close();
    }
}

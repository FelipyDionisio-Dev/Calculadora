import Calc.Calcular;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Seja bem-vindo a nossa calculadora!!!");

        System.out.println("Digite seu nome:");
        String nome = sc.nextLine();

        System.out.println("Seja bem vindo Sr° " + nome);

        String continuar = "s";

        while (continuar.equalsIgnoreCase("s")) {
            System.out.println("Qual será o cálculo ( +, -, *, / ):");
            String operacao = sc.nextLine().trim();

            System.out.println("Digite o primeiro valor:");
            double num1 = sc.nextDouble();

            System.out.println("Digite o segundo valor:");
            double num2 = sc.nextDouble();

            sc.nextLine();

            Calcular calc = new Calcular(operacao, num1, num2);

            try {
                double resultado = calc.calcular();
                System.out.println("Resultado: " + num1 + " " + operacao + " " + num2 + " = " + resultado);
            }

            catch (IllegalArgumentException | ArithmeticException | IllegalStateException e) {
                System.out.println("Erro: " + e.getMessage());
            }

            System.out.println("Deseja fazer outro cálculo? (s/n)");
            continuar = sc.nextLine().trim();
        }

        System.out.println("Até mais, Sr° " + nome + "!");
        sc.close();
    }
}
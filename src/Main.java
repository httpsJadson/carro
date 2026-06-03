import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== BEM-VINDO AO SIMULADOR DE CARRO ===");

        Carro carro = new Carro();
        int opcao = 0;




        while (opcao != 7) {
            System.out.println("\n==================================");
            System.out.println("        MENU INTERATIVO           ");
            System.out.println("==================================");
            System.out.println("1. Ligar/Desligar o carro");
            System.out.println("2. Consultar velocidade");
            System.out.println("3. Trocar marcha");
            System.out.println("4. Acelerar");
            System.out.println("5. Desacelerar");
            System.out.println("6. Virar");
            System.out.println("7. Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();
            System.out.println("----------------------------------");

            switch (opcao) {
                case 1:
                    carro.ligarCarro();
                    System.out.println("----------------------------------");

                    break;
                case 2:
                    carro.getVelocidade();
                    System.out.println("----------------------------------");

                    break;
                case 3:
                    System.out.print("Digite a marcha que você quer engatar (0 a 5): ");
                    int marcha = scanner.nextInt();
                    carro.trocarMarcha(marcha);
                    System.out.println("----------------------------------");

                    break;
                case 4:
                    carro.acelerar();
                    System.out.println("----------------------------------");

                    break;
                case 5:
                    carro.desacelerar();
                    System.out.println("----------------------------------");

                    break;
                case 6:
                    System.out.print("Digite 1 para virar à direita ou 2 para virar à esquerda: ");
                    int direcao = scanner.nextInt();
                    carro.virar(direcao);
                    System.out.println("----------------------------------");

                    break;
                case 7:
                    System.out.println("Desligando o simulador. Até logo!");
                    break;
                default:
                    System.out.println("Opção inválida! Tente novamente.");
                    System.out.println("----------------------------------");

            }
        }

        scanner.close();
    }
}
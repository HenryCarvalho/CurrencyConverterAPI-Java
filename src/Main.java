import service.CurrencyService;
import java.io.IOException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        String apiKey = "SUA_CHAVE_API_VEM_AQUI";

        CurrencyService service = new CurrencyService(apiKey);

        try {

            System.out.println("Buscando cotações de moedas...");
            service.fetchRates();
            System.out.println("Cotações carregadas com sucesso!");


            runMenu(service);

        } catch (IOException | InterruptedException e) {
            System.out.println("Erro crítico ao conectar com a API de cotações.");
            System.out.println("Verifique sua chave de API ou conexão com a internet.");
            e.printStackTrace();
        }
    }

    private static void runMenu(CurrencyService service) {
        Scanner scanner = new Scanner(System.in);
        int option = 0;

        while (option != 7) {
            exibirMenu();

            try {
                option = scanner.nextInt();

                if (option == 7) {
                    System.out.println("Obrigado por usar o Conversor de Moeda. Até logo!");
                    break;
                }

                if (option < 1 || option > 6) {
                    System.out.println("Opção inválida. Tente novamente.");
                    continue;
                }

                System.out.print("Digite o valor que deseja converter: ");
                double amount = scanner.nextDouble();


                service.processConversion(option, amount);

            } catch (Exception e) {
                System.out.println("Entrada inválida. Por favor, digite um número.");
                scanner.nextLine();
            }
        }
        scanner.close();
    }

    private static void exibirMenu() {
        System.out.println("\n*************************************************\n");
        System.out.println("              Seja bem-vindo(a).");
        System.out.println("       CONVERSOR DE MOEDAS - CurrencyApp       ");
        System.out.println("\n*************************************************");
        System.out.println("1) Dólar (USD) --> Peso argentino (ARS)");
        System.out.println("2) Peso argentino (ARS) --> Dólar (USD)");
        System.out.println("3) Dólar (USD) --> Real brasileiro (BRL)");
        System.out.println("4) Real brasileiro (BRL) --> Dólar (USD)");
        System.out.println("5) Dólar (USD) --> Peso colombiano (COP)");
        System.out.println("6) Peso colombiano (COP) --> Dólar (USD)");
        System.out.println("7) Sair");
        System.out.print("Escolha uma opção válida: ");
        System.out.println("\n*************************************************");
    }
}
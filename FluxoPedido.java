import java.util.Scanner;

public class FluxoPedido {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Abrindo aplicativo...");
        System.out.println("Selecionando restaurante...");
        System.out.println("Escolhendo itens...");

        System.out.print("Carrinho vazio? (sim/nao): ");
        String carrinho = sc.nextLine();

        if (carrinho.equalsIgnoreCase("sim")) {

            System.out.println("Voltando ao menu...");

        } else {

            System.out.println("Revisando pedido...");
            System.out.println("Selecionando forma de pagamento...");

            System.out.print("Pagamento aprovado? (sim/nao): ");
            String pagamento = sc.nextLine();

            if (pagamento.equalsIgnoreCase("sim")) {

                System.out.println("Enviando pedido ao restaurante...");

            } else {

                System.out.println("Erro no pagamento!");
            }
        }

        sc.close();
    }
}
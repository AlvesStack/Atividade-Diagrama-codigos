class GatewayPagamento {

    public boolean solicitarCobranca() {

        System.out.println("Processando cobrança...");

        return true;
    }
}

class Servidor {

    GatewayPagamento gateway = new GatewayPagamento();

    public boolean processarPedido(int pedidoID) {

        System.out.println("Processando pedido: " + pedidoID);

        return gateway.solicitarCobranca();
    }
}

class InterfaceApp {

    Servidor servidor = new Servidor();

    public void confirmarPagamento(int pedidoID) {

        boolean aprovado = servidor.processarPedido(pedidoID);

        if (aprovado) {

            System.out.println("Pedido realizado!");
            System.out.println("Notificando sucesso ao cliente.");

        } else {

            System.out.println("Erro no cartão!");
        }
    }
}

public class Main {

    public static void main(String[] args) {

        InterfaceApp app = new InterfaceApp();

        app.confirmarPagamento(1001);
    }
}
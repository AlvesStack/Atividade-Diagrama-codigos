class Cliente {

    public void fazerPedido() {
        System.out.println("Cliente realizando pedido...");
    }

    public void realizarPagamento() {
        System.out.println("Cliente realizando pagamento...");
    }

    public void acompanharEntrega() {
        System.out.println("Cliente acompanhando entrega...");
    }
}

class Restaurante {

    public void gerenciarCardapio() {
        System.out.println("Restaurante gerenciando cardápio...");
    }

    public void aceitarPedido() {
        System.out.println("Restaurante aceitando pedido...");
    }
}

class Entregador {

    public void acompanharEntrega() {
        System.out.println("Entregador realizando entrega...");
    }
}

public class SistemaDelivery {

    public static void main(String[] args) {

        Cliente cliente = new Cliente();
        Restaurante restaurante = new Restaurante();
        Entregador entregador = new Entregador();

        cliente.fazerPedido();
        cliente.realizarPagamento();

        restaurante.aceitarPedido();
        restaurante.gerenciarCardapio();

        entregador.acompanharEntrega();
        cliente.acompanharEntrega();
    }
}
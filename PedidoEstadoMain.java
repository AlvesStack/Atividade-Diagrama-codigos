class PedidoEstado {

    private String estado;

    public PedidoEstado() {
        estado = "Criado";
    }

    public void checkoutIniciado() {
        estado = "AguardandoPagamento";
        mostrarEstado();
    }

    public void pagamentoConfirmado() {
        estado = "Pago";
        mostrarEstado();
    }

    public void restauranteAceitou() {
        estado = "EmPreparo";
        mostrarEstado();
    }

    public void cozinhaFinalizou() {
        estado = "ProntoParaRetirada";
        mostrarEstado();
    }

    public void motoboyColetou() {
        estado = "EmEntrega";
        mostrarEstado();
    }

    public void clienteRecebeu() {
        estado = "Entregue";
        mostrarEstado();
    }

    public void cancelarPedido() {
        estado = "Cancelado";
        mostrarEstado();
    }

    public void mostrarEstado() {
        System.out.println("Estado atual: " + estado);
    }
}

public class Main {

    public static void main(String[] args) {

        PedidoEstado pedido = new PedidoEstado();

        pedido.checkoutIniciado();
        pedido.pagamentoConfirmado();
        pedido.restauranteAceitou();
        pedido.cozinhaFinalizou();
        pedido.motoboyColetou();
        pedido.clienteRecebeu();
    }
}
import java.time.LocalDateTime;
import java.util.ArrayList;

class Usuario {

    protected String nome;
    protected String email;

    public void login() {
        System.out.println("Usuário logado!");
    }
}

class Cliente extends Usuario {

    private String endereco;
    private ArrayList<Pedido> pedidos = new ArrayList<>();

    public Cliente(String nome, String email, String endereco) {
        this.nome = nome;
        this.email = email;
        this.endereco = endereco;
    }

    public void fazerPedido(Pedido pedido) {
        pedidos.add(pedido);
        System.out.println("Pedido realizado!");
    }
}

class Produto {

    String nome;
    float preco;

    public Produto(String nome, float preco) {
        this.nome = nome;
        this.preco = preco;
    }
}

class ItemPedido {

    int quantidade;
    float precoUnitario;
    Produto produto;

    public ItemPedido(int quantidade, Produto produto) {
        this.quantidade = quantidade;
        this.produto = produto;
        this.precoUnitario = produto.preco;
    }

    public float calcularSubtotal() {
        return quantidade * precoUnitario;
    }
}

class Pedido {

    int id;
    LocalDateTime data;
    float total;

    ArrayList<ItemPedido> itens = new ArrayList<>();

    public Pedido(int id) {
        this.id = id;
        this.data = LocalDateTime.now();
    }

    public void adicionarItem(ItemPedido item) {
        itens.add(item);
        atualizarStatus();
    }

    public void atualizarStatus() {

        total = 0;

        for (ItemPedido item : itens) {
            total += item.calcularSubtotal();
        }

        System.out.println("Total atualizado: R$ " + total);
    }
}

public class Main {

    public static void main(String[] args) {

        Cliente cliente = new Cliente(
                "Chrismary",
                "chrismary@email.com",
                "Rua A"
        );

        Produto produto = new Produto("Pizza", 50);

        ItemPedido item = new ItemPedido(2, produto);

        Pedido pedido = new Pedido(1);

        pedido.adicionarItem(item);

        cliente.fazerPedido(pedido);

        cliente.login();
    }
}
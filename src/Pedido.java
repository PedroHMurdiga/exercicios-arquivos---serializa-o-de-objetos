import java.io.Serializable;
import java.util.ArrayList;

public class Pedido implements Serializable {
    private static final long serialVersionUID = 1L;

    private int codigo;
    private ArrayList<Produto> produtos;

    public Pedido(int codigo) {
        this.codigo = codigo;
        this.produtos = new ArrayList<>();
    }

    public void adicionarProduto(Produto p) {
        produtos.add(p);
    }

    public double calcularTotal() {
        double total = 0;
        for (Produto p : produtos) {
            total += p.getPreco();
        }
        return total;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Código: ").append(codigo).append("\nProdutos:\n");

        for (Produto p : produtos) {
            sb.append(p).append("\n");
        }

        sb.append("Total: R$ ").append(calcularTotal());
        return sb.toString();
    }
}
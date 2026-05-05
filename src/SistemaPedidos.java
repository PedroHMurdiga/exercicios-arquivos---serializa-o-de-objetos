import java.io.*;

public class SistemaPedidos {
    public static void main(String[] args) {

        Produto p1 = new Produto("Mouse", 50.0);
        Produto p2 = new Produto("Teclado", 120.0);

        Pedido pedido = new Pedido(1);
        pedido.adicionarProduto(p1);
        pedido.adicionarProduto(p2);

        // Serializar
        try (ObjectOutputStream oos =
                     new ObjectOutputStream(new FileOutputStream("pedido.ser"))) {
            oos.writeObject(pedido);
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Desserializar
        try (ObjectInputStream ois =
                     new ObjectInputStream(new FileInputStream("pedido.ser"))) {

            Pedido p = (Pedido) ois.readObject();
            System.out.println(p);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
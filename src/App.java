import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class App {
    public static void main(String[] args) {

        // Leitura com FileReader (caractere por caractere)
        try (FileReader fr = new FileReader("arquivo.txt")) {
            int c;
            while ((c = fr.read()) != -1) {
                System.out.print((char) c);
            }
            System.out.println("\n---");

        } catch (IOException e) {
            System.out.println("Erro ao ler com FileReader:");
            e.printStackTrace();
        }

        // Leitura com BufferedReader (linha por linha)
        try (BufferedReader br = new BufferedReader(
                new FileReader("arquivo.txt"))) {

            String linha;
            while ((linha = br.readLine()) != null) {
                System.out.println(linha);
            }

        } catch (IOException e) {
            System.out.println("Erro ao ler com BufferedReader:");
            e.printStackTrace();
        }

        // Escrita com BufferedWriter
        try (BufferedWriter bw = new BufferedWriter(
                new FileWriter("arquivo2.txt"))) {

            bw.write("Olá mundo!");
            bw.newLine();
            bw.write("Segunda linha");

        } catch (IOException e) {
            System.out.println("Erro ao escrever no arquivo:");
            e.printStackTrace();
        }

        // Desserialização de objeto Pessoa
        try (ObjectInputStream ois =
                     new ObjectInputStream(
                             new FileInputStream("pessoa.ser"))) {

            Pessoa p1 = (Pessoa) ois.readObject();
            System.out.println(p1);
            System.out.println(p1.getSenha());
            System.out.println(p1.getIdade());

        } catch (IOException e) {
            System.out.println("Erro de arquivo na desserialização:");
            e.printStackTrace();
        } catch (ClassNotFoundException e) {
            System.out.println("Classe Pessoa não encontrada:");
            e.printStackTrace();
        }
    }
    
}

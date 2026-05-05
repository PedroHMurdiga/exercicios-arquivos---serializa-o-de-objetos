import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Exercicio1e2 {
    public static void main(String[] args) throws IOException{
        Scanner sc = new Scanner(System.in);

        BufferedWriter bw = new BufferedWriter(
            new FileWriter("nomes.txt")
        );
        
        while (true) {
            System.out.print("Digite um nome (0 para sair): ");
            String nome = sc.nextLine();

            if (nome.equals("0")) {
                break;
            }

            bw.write(nome);
            bw.newLine();
        }

        System.out.println("Nomes gravados com sucesso!");

        sc.close();
        bw.close();
        
        int contador = 0;

        BufferedReader br = new BufferedReader(
            new FileReader("nomes.txt")
        );

        while (br.readLine() != null) {
            contador++;
        }

        System.out.println("Quantidade de linhas: " + contador);
    
     
    }
}

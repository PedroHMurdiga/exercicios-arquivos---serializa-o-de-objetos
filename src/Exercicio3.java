import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Exercicio3 {
    private static final String ARQUIVO = "pessoas.ser";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<PessoaExercicio3> lista = new ArrayList<>();
        int op;

        do{
            System.out.println("\n1 - Cadastrar");
            System.out.println("2 - Listar");
            System.out.println("0 - Sair");
            op = sc.nextInt();
            sc.nextLine();

            if (op == 1) {
                System.out.print("Nome: ");
                String nome = sc.nextLine();

                System.out.print("Idade: ");
                int idade = sc.nextInt();
                sc.nextLine();

                lista.add(new PessoaExercicio3(nome, idade));

                try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARQUIVO))) {
                    oos.writeObject(lista);
                } catch (IOException e) {
                    e.printStackTrace();
                }

            } else if (op == 2) {
                lista = carregar();
                for (PessoaExercicio3 p : lista) {
                    System.out.println(p);
                }

            } else if (op == 0) {
                break;
            }
        }while (op != 0); 

        sc.close();
    }
    
    public static ArrayList<PessoaExercicio3> carregar() {
        try (ObjectInputStream ois =new ObjectInputStream(new FileInputStream(ARQUIVO))) {
            return (ArrayList<PessoaExercicio3>) ois.readObject();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }
}
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) throws IOException, InterruptedException {

        Scanner scanner = new Scanner(System.in);
//        FileWriter arquivo = new FileWriter("Endereco.json");

        try {
            ConexaoApiViaCep consulta = new ConexaoApiViaCep();
            System.out.println("Digite um CEP válido para consultar: ");
            Endereco novoEndereco = consulta.obterEndereco(scanner.nextInt());
            System.out.println(novoEndereco);

//            arquivo.close();
        } catch (IOException e) {
            System.out.println("Erro: " + e.getMessage());
        }








    }
}

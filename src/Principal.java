import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) throws IOException, InterruptedException {

        Scanner scanner = new Scanner(System.in);
        FileWriter arquivo = new FileWriter("Endereco.json");

        try {
            System.out.println("Digite um CEP válido para consultar: ");
            int cep = scanner.nextInt();
            ConexaoApiViaCep consulta = new ConexaoApiViaCep(cep);
            System.out.println(consulta.obterEndereco());
            arquivo.write(consulta.obterEndereco());
            arquivo.close();
        } catch (IOException e) {
            System.out.println("Erro: " + e.getMessage());
        }

//        Gson gson = new GsonBuilder()
//                .setFieldNamingPolicy(FieldNamingPolicy.UPPER_CAMEL_CASE)
//                .setPrettyPrinting()
//                .create();





    }
}

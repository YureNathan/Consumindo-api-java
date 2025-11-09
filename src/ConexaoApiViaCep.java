import com.google.gson.Gson;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConexaoApiViaCep {
    private int cep;
    private HttpClient client;

    public Endereco obterEndereco(int cep) throws IOException, InterruptedException {
        this.client = HttpClient.newHttpClient();

        URI endereco = URI.create("https://viacep.com.br/ws/"+cep+"/json");

        HttpRequest request = HttpRequest.newBuilder()
                .uri(endereco)
                .build();
        HttpResponse<String> response = client
                .send(request, HttpResponse.BodyHandlers.ofString());

        if(response.statusCode() == 400) {
            throw new RuntimeException("Erro na digitação do CEP!");
        }

         return new Gson().fromJson(response.body(), Endereco.class);

    }

}


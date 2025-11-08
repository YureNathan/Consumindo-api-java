import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConexaoApiViaCep {
    private int cep;
    private HttpClient client;

    public ConexaoApiViaCep(int cep) {
        this.client = HttpClient.newHttpClient();
        this.cep = cep;
    }

    public String obterEndereco() throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://viacep.com.br/ws/"+cep+"/json"))
                .build();
        HttpResponse<String> response = client
                .send(request, HttpResponse.BodyHandlers.ofString());

        if(response.statusCode() == 400) {
            throw new RuntimeException("Erro na digitação do CEP!");
        }

         return response.body();

    }

}


package services;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import model.EntregaModel;
import org.checkerframework.checker.nullness.qual.NonNull;

import static io.restassured.RestAssured.given;

public class CadastroEntregasService {

    private final EntregaModel entregaModel = new EntregaModel();

    public final Gson gson = new GsonBuilder()
            .excludeFieldsWithoutExposeAnnotation()
            .create();

    private Response response;

    private final String baseUrl = System.getenv("API_URL") != null 
            ? System.getenv("API_URL") 
            : "http://localhost:8080";

    public Response getResponse() {
        return response;
    }

    /**
     * Seta os campos do modelo de entrega dinamicamente, via tabela Gherkin.
     */
    public void setFieldsDelivery(@NonNull String field, String value) {
        switch (field) {
            case "numeroPedido"   -> entregaModel.setNumeroPedido(Integer.parseInt(value));
            case "nomeEntregador" -> entregaModel.setNomeEntregador(value);
            case "statusEntrega"  -> entregaModel.setStatusEntrega(value);
            case "dataEntrega"    -> entregaModel.setDataEntrega(value);
            default -> throw new IllegalStateException("Campo inesperado: " + field);
        }
    }

    /**
     * Envia POST para o endpoint de cadastro de entregas.
     */
    public void createDelivery(String endPoint) {
        String url = baseUrl + endPoint;
        String bodyToSend = gson.toJson(entregaModel);
        System.out.println("Enviando POST para: " + url);
        System.out.println("Body: " + bodyToSend);
        response = given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .body(bodyToSend)
                .when()
                .post(url)
                .then()
                .extract()
                .response();
    }

    /**
     * Envia GET para listar todas as entregas.
     */
    public void listDeliveries(String endPoint) {
        String url = baseUrl + endPoint;
        System.out.println("Enviando GET para: " + url);
        response = given()
                .accept(ContentType.JSON)
                .when()
                .get(url)
                .then()
                .extract()
                .response();
    }

    /**
     * Envia PUT para atualizar uma entrega por ID.
     */
    public void updateDelivery(String endPoint, int id) {
        String url = baseUrl + endPoint + "/" + id;
        String bodyToSend = gson.toJson(entregaModel);
        System.out.println("Enviando PUT para: " + url);
        System.out.println("Body: " + bodyToSend);
        response = given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .body(bodyToSend)
                .when()
                .put(url)
                .then()
                .extract()
                .response();
    }

    /**
     * Envia DELETE para remover uma entrega por ID.
     */
    public void deleteDelivery(String endPoint, int id) {
        String url = baseUrl + endPoint + "/" + id;
        System.out.println("Enviando DELETE para: " + url);
        response = given()
                .accept(ContentType.JSON)
                .when()
                .delete(url)
                .then()
                .extract()
                .response();
    }
}

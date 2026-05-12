package steps;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.E;
import io.cucumber.java.pt.Então;
import io.cucumber.java.pt.Quando;
import services.CadastroEntregasService;

import java.util.List;
import java.util.Map;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class CadastroEntregasSteps {

    private final CadastroEntregasService service = new CadastroEntregasService();

    // =============================================
    // DADO
    // =============================================

    @Dado("que eu tenha os seguintes dados da entrega:")
    public void queEuTenhaOsSeguintesDadosDaEntrega(DataTable dataTable) {
        List<Map<String, String>> rows = dataTable.asMaps(String.class, String.class);
        for (Map<String, String> row : rows) {
            service.setFieldsDelivery(row.get("campo"), row.get("valor"));
        }
    }

    // =============================================
    // QUANDO
    // =============================================

    @Quando("eu enviar a requisição para o endpoint {string} de cadastro de entregas")
    public void euEnviarARequisicaoParaOEndpointDeCadastroDeEntregas(String endPoint) {
        service.createDelivery(endPoint);
    }

    @Quando("eu enviar uma requisição GET para o endpoint {string}")
    public void euEnviarUmaRequisicaoGETParaOEndpoint(String endPoint) {
        service.listDeliveries(endPoint);
    }

    @Quando("eu enviar uma requisição DELETE para o endpoint {string} com id {int}")
    public void euEnviarUmaRequisicaoDELETEParaOEndpointComId(String endPoint, int id) {
        service.deleteDelivery(endPoint, id);
    }

    @Quando("eu enviar uma requisição PUT para o endpoint {string} com id {int}")
    public void euEnviarUmaRequisicaoPUTParaOEndpointComId(String endPoint, int id) {
        service.updateDelivery(endPoint, id);
    }

    // =============================================
    // ENTÃO / E
    // =============================================

    @Então("o status code da resposta deve ser {int}")
    public void oStatusCodeDaRespostaDeveSer(int statusCode) {
        assertThat(
                "Status code incorreto",
                service.getResponse().getStatusCode(),
                equalTo(statusCode)
        );
    }

    @E("o corpo da resposta deve conter o campo {string} com o valor {string}")
    public void oCorpoDaRespostaDeveConterOCampoComOValor(String campo, String valor) {
        String valorRetornado = service.getResponse().jsonPath().getString(campo);
        assertThat(
                "Campo '" + campo + "' não possui o valor esperado",
                valorRetornado,
                equalTo(valor)
        );
    }

    @E("o corpo da resposta deve ser uma lista")
    public void oCorpoDaRespostaDeveSerUmaLista() {
        List<?> lista = service.getResponse().jsonPath().getList("$");
        assertThat("A resposta não é uma lista", lista, is(notNullValue()));
    }

    @E("o corpo da resposta deve ser válido conforme o schema {string}")
    public void oCorpoDaRespostaDeveSerValidoConformeOSchema(String schemaFile) {
        service.getResponse().then()
                .assertThat()
                .body(matchesJsonSchemaInClasspath("schemas/" + schemaFile));
    }
}

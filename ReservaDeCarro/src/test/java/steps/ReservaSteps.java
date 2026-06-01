package steps;

import reserva.ReservaService;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ReservaSteps {

    private String cidade;
    private String resultado;

    @Given("que o passageiro está em {string}")
    public void queOPassageiroEstaEm(String cidade) {
        this.cidade = cidade;
    }

    @When("solicitar uma reserva")
    public void solicitarUmaReserva() {

        ReservaService service = new ReservaService();

        resultado =
                service.reservar(cidade, "Endereço teste");
    }

    @Then("deve retornar {string}")
    public void deveRetornar(String mensagem) {

        assertEquals(mensagem, resultado);
    }
}
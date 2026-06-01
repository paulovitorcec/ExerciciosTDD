package runner;

import reserva.ReservaService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ReservaServiceTest {

    @Test
    void deveReservarEmBeloHorizonte() {

        ReservaService service = new ReservaService();

        String resultado =
                service.reservar("Belo Horizonte", "Rua A");

        assertEquals("Motorista a caminho", resultado);
    }

    @Test
    void deveReservarEmContagem() {

        ReservaService service = new ReservaService();

        String resultado =
                service.reservar("Contagem", "Rua B");

        assertEquals("Motorista a caminho", resultado);
    }

    @Test
    void deveRetornarForaDeCobertura() {

        ReservaService service = new ReservaService();

        String resultado =
                service.reservar("Betim", "Rua C");

        assertEquals("Área fora de cobertura", resultado);
    }
}
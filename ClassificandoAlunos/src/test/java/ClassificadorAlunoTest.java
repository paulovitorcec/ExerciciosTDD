import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ClassificadorAlunoTest {

    @Test
    public void deveRetornarAprovado() {

        ClassificadorAluno classificador = new ClassificadorAluno();

        String resultado = classificador.classificar(8.0, 90.0);

        assertEquals("Aprovado", resultado);
    }

    @Test
    public void deveRetornarRecuperacao() {

        ClassificadorAluno classificador = new ClassificadorAluno();

        String resultado = classificador.classificar(6.0, 80.0);

        assertEquals("Recuperação", resultado);
    }

    @Test
    public void deveRetornarReprovadoPorNota() {

        ClassificadorAluno classificador = new ClassificadorAluno();

        String resultado = classificador.classificar(4.0, 90.0);

        assertEquals("Reprovado por nota", resultado);
    }

    @Test
    public void deveRetornarReprovadoPorFrequencia() {

        ClassificadorAluno classificador = new ClassificadorAluno();

        String resultado = classificador.classificar(9.0, 60.0);

        assertEquals("Reprovado por frequência", resultado);
    }

    @Test
    public void deveAprovarComNotaSete() {

        ClassificadorAluno classificador = new ClassificadorAluno();

        String resultado = classificador.classificar(7.0, 75.0);

        assertEquals("Aprovado", resultado);
    }

    @Test
    public void deveRetornarRecuperacaoComNotaCinco() {

        ClassificadorAluno classificador = new ClassificadorAluno();

        String resultado = classificador.classificar(5.0, 75.0);

        assertEquals("Recuperação", resultado);
    }

    @Test
    public void deveLancarErroParaNotaInvalida() {

        ClassificadorAluno classificador = new ClassificadorAluno();

        assertThrows(IllegalArgumentException.class, () -> {
            classificador.classificar(11.0, 80.0);
        });
    }

    @Test
    public void deveLancarErroParaFrequenciaInvalida() {

        ClassificadorAluno classificador = new ClassificadorAluno();

        assertThrows(IllegalArgumentException.class, () -> {
            classificador.classificar(8.0, 120.0);
        });
    }
}
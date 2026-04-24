import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    void deveFiltrarApenasMulheres() {
        List<Pessoa> lista = Arrays.asList(
                new Pessoa("Maria", "F"),
                new Pessoa("João", "M"),
                new Pessoa("Ana", "F"),
                new Pessoa("Carlos", "M")
        );

        List<Pessoa> mulheres = Main.filtrarMulheres(lista);

        assertTrue(mulheres.stream()
                .allMatch(p -> p.sexo.equalsIgnoreCase("F")));

        assertEquals(2, mulheres.size());
    }

    @Test
    void deveRetornarListaVaziaQuandoNaoHouverMulheres() {
        List<Pessoa> lista = Arrays.asList(
                new Pessoa("João", "M"),
                new Pessoa("Carlos", "M")
        );

        List<Pessoa> mulheres = Main.filtrarMulheres(lista);

        assertTrue(mulheres.isEmpty());
    }
}
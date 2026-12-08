package dam.gastos;

import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import static org.junit.jupiter.api.Assertions.*;

class CalculadoraTest {
    @Test
    void sumaDosGastos() {
        var gastos = List.of(new Gasto("Cartulinas", new BigDecimal("12.50")),
                             new Gasto("Rotuladores", new BigDecimal("7.25")));
        assertEquals(new BigDecimal("19.75"), Calculadora.total(gastos));
    }

    @Test
    void listaVaciaDevuelveCero() {
        assertEquals(new BigDecimal("0.00"), Calculadora.total(List.of()));
    }

    @ParameterizedTest
    @ValueSource(strings = {"0", "-1.00", "1.001"})
    void rechazaImporteInvalido(String importe) {
        var gastos = List.of(new Gasto("Material", new BigDecimal(importe)));
        assertThrows(IllegalArgumentException.class, () -> Calculadora.total(gastos));
    }

    @Test
    void rechazaConceptoEnBlanco() {
        var gastos = List.of(new Gasto("  ", BigDecimal.ONE));
        assertThrows(IllegalArgumentException.class, () -> Calculadora.total(gastos));
    }
}

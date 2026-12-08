
package dam.gastos;

import java.math.BigDecimal;
import java.util.List;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculadoraTest {

    @Test
    void sumaDosGastos() {
        List<Gasto> gastos = List.of(
            new Gasto("Cartulinas", new BigDecimal("12.50")),
            new Gasto("Rotuladores", new BigDecimal("7.25"))
        );

        BigDecimal resultado = Calculadora.total(gastos);

        assertEquals(new BigDecimal("19.75"), resultado);
    }

    @Test
    void rechazaListaNula() {
        assertThrows(IllegalArgumentException.class,
            () -> Calculadora.total(null));
    }

    @Test
    void rechazaGastoNulo() {
        List<Gasto> gastos = java.util.Arrays.asList(
            (Gasto) null
        );

        assertThrows(IllegalArgumentException.class,
            () -> Calculadora.total(gastos));
    }

    @Test
    void rechazaConceptoVacio() {
        List<Gasto> gastos = List.of(
            new Gasto(" ", new BigDecimal("10.00"))
        );

        assertThrows(IllegalArgumentException.class,
            () -> Calculadora.total(gastos));
    }

    @Test
    void rechazaImportesInvalidos() {
        List<Gasto> gastosCero = List.of(
            new Gasto("Cartulinas", BigDecimal.ZERO)
        );

        List<Gasto> gastosNegativos = List.of(
            new Gasto("Cartulinas", new BigDecimal("-5.00"))
        );

        List<Gasto> gastosNulos = List.of(
            new Gasto("Cartulinas", null)
        );

        assertThrows(IllegalArgumentException.class,
            () -> Calculadora.total(gastosCero));

        assertThrows(IllegalArgumentException.class,
            () -> Calculadora.total(gastosNegativos));

        assertThrows(IllegalArgumentException.class,
            () -> Calculadora.total(gastosNulos));
    }

    @Test
    void rechazaMasDeDosDecimales() {
        List<Gasto> gastos = List.of(
            new Gasto("Cartulinas", new BigDecimal("2.555"))
        );

        assertThrows(IllegalArgumentException.class,
            () -> Calculadora.total(gastos));
    }
}

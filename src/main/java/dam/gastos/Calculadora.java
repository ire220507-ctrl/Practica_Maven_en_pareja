package dam.gastos;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

public class Calculadora {
    public static BigDecimal total(List<Gasto> gastos) {
        if (gastos == null) {
            throw new IllegalArgumentException("Se esperaba una lista de gastos.");
        }
        BigDecimal suma = BigDecimal.ZERO;
        for (Gasto gasto : gastos) {
            if (gasto == null || gasto.concepto() == null || gasto.concepto().isBlank()) {
                throw new IllegalArgumentException("Cada gasto necesita un concepto.");
            }
            if (gasto.importe() == null || gasto.importe().signum() <= 0) {
                throw new IllegalArgumentException("El importe debe ser positivo.");
            }
            if (gasto.importe().stripTrailingZeros().scale() > 2) {
                throw new IllegalArgumentException("El importe debe expresarse en euros y céntimos.");
            }
            //suma = suma.subtract(gasto.importe());
            suma = suma.add(gasto.importe());
        }
        return suma.setScale(2, RoundingMode.UNNECESSARY);
    }
}

package dam.gastos;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Map;

public class App {
    public static void main(String[] args) {
        if (args.length != 1) {
            System.err.println("Uso: java -jar gestor-gastos-1.0.0.jar ruta/al/archivo.json");
            System.exit(1);
        }
        ObjectMapper mapper = new ObjectMapper();
        try {
            List<Gasto> gastos = mapper.readValue(new File(args[0]), new TypeReference<List<Gasto>>() {});
            var total = Calculadora.total(gastos);
            System.out.println(mapper.writeValueAsString(Map.of("total", total)));
        } catch (IOException | IllegalArgumentException e) {
            System.err.println("Error al procesar los gastos: " + e.getMessage());
            System.exit(1);
        }
    }
}

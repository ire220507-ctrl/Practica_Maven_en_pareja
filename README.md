# Gastos de material de clase

Una clase guarda las compras de material en una lista JSON. La aplicación lee la lista, valida cada gasto y escribe un resumen JSON con el total en euros. Por ejemplo, 12,50 € de cartulinas y 7,25 € de rotuladores dan 19,75 €. En un número JSON el separador decimal es el punto.

## Ejecutar en Windows, Linux o macOS

Se necesita un JDK 17 o posterior, Maven 3.9 y acceso a Internet la primera vez. Abrir la terminal en la carpeta que contiene este README y pom.xml.

~~~sh
mvn clean verify
java -jar target/gestor-gastos-1.0.0.jar datos/gastos.json
~~~

Salida esperada: `{"total":19.75}`. Para ejecutar solo las pruebas: `mvn test`. Para ejecutar una sola: `mvn "-Dtest=CalculadoraTest#sumaDosGastos" test`.

## Cómo está construido

- **Gasto.java** representa una compra mediante concepto e importe. BigDecimal conserva los céntimos en las sumas.
- **App.java** recibe la ruta por argumento. Jackson convierte el JSON en una lista de objetos Gasto con readValue. Después convierte el resumen Java a JSON con writeValueAsString.
- **Calculadora.total** empieza con cero, recorre los gastos y acumula importes con add. Rechaza conceptos vacíos, importes nulos, importes menores o iguales a cero y fracciones de céntimo. Una lista vacía da 0.00. Una entrada incorrecta produce un mensaje de error y un código de salida distinto de cero.
- **CalculadoraTest.java** prueba la suma, la lista vacía y entradas incorrectas con JUnit. El caso parametrizado ejecuta la misma comprobación con tres importes distintos.
- **pom.xml** identifica el proyecto como es.dam:gestor-gastos:1.0.0, define Java 17 y declara Jackson y JUnit. JUnit tiene alcance test. El plugin Surefire ejecuta las pruebas y Shade reúne la aplicación y sus dependencias en un JAR con dam.gastos.App como clase principal.
- **.github/workflows/ci.yml** ejecuta Maven en Ubuntu al hacer push a cualquier rama y al abrir o actualizar un pull request dirigido a main. Verifica el archivo, busca una clase de Jackson dentro, ejecuta el JAR con el ejemplo y comprueba la salida. Si todo pasa, publica el artefacto gestor-gastos-ejecutable. GitHub lo descarga en ZIP. Dentro está gestor-gastos-1.0.0.jar.

## Comprobar el fat JAR en PowerShell

~~~powershell
jar tf target/gestor-gastos-1.0.0.jar | Select-String 'com/fasterxml/jackson/databind/ObjectMapper.class'
~~~

El resultado debe mostrar la clase de Jackson. El archivo original-gestor-gastos-1.0.0.jar que puede aparecer en target es la versión anterior al empaquetado con Shade. Usar siempre gestor-gastos-1.0.0.jar.

## Cambiar los datos

En datos/gastos.json, añadir una tercera compra de 1.25 y ejecutar otra vez el JAR. El total debe ser 21.00. Restaurar el ejemplo antes de subir cambios: el workflow comprueba el total de los datos de referencia.

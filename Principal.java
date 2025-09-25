public class Principal {
    public static void main(String[] args) {
        // Crear un docente con valores de prueba
        Docente docente1 = new Docente(
                "Luis Pérez",      // nombre
                "123456-7",        // NIT
                "Guatemala",       // dirección
                5000.0,            // salario base
                10,                // horas de ausencia
                12,                // años de antigüedad
                "Master"           // grado científico
        );

        // Imprimir datos y salario final
        System.out.println("=== DOCENTE ===");
        System.out.println(docente1.toString());
        System.out.println("Salario final: Q" + docente1.calcularSalario());
    }
}

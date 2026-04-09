package controlactivoscampo;

public class ActivoTest {

    public static void main(String[] args) {
        Activo activo = new Activo(
                "ACT-100",
                "Llave ajustable",
                "Herramienta manual",
                "Truper",
                "SER-100",
                "Hector",
                "Campo Norte",
                "2026-04-08",
                "Disponible"
        );

        if (!activo.getCodigo().equals("ACT-100")) {
            throw new RuntimeException("Error en codigo");
        }

        if (!activo.getNombre().equals("Llave ajustable")) {
            throw new RuntimeException("Error en nombre");
        }

        if (!activo.getEstado().equals("Disponible")) {
            throw new RuntimeException("Error en estado");
        }

        System.out.println("Prueba completada correctamente");
    }
}
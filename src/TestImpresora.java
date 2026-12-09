public class TestImpresora {
    public static void main(String[] args) {
        Impresora imp = new Impresora();

        // Llamada a cada versión sobrecargada
        imp.imprimir(42);
        imp.imprimir(3.14);
        imp.imprimir("Hola Java");
        imp.imprimir("Repitiendo mensaje", 3);
    }
}

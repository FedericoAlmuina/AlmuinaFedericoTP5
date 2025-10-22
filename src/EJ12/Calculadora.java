
package EJ12;

public class Calculadora {
    public void calcular(Impuesto impuesto) {
        System.out.println("Calculando impuesto $" + impuesto.getMonto() +
                " para " + impuesto.getContribuyente().getNombre() +
                " (CUIL " + impuesto.getContribuyente().getCuil() + ")");
    }
}

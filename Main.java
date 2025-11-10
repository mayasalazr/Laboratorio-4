import controlador.ControladorContenido;
import vista.VistaCMS;

public class Main {
    public static void main(String[] args) {
        ControladorContenido controlador = new ControladorContenido();
        VistaCMS vista = new VistaCMS(controlador);
        vista.iniciar();
    }
}

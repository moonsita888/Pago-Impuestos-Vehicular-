import Controlador.Controlador;
import Modelo.CalculadoraImpuestos;
import Vista.VistaConsola;

public class Main {
    public static void main(String[] args) {
        CalculadoraImpuestos calculadora = new CalculadoraImpuestos(10, 15, 2000000);
        VistaConsola vista = new VistaConsola();
        Controlador controlador = new Controlador(calculadora, vista);

        controlador.iniciar();
    }
}
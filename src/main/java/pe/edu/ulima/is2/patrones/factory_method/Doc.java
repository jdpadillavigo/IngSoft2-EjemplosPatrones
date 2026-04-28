package pe.edu.ulima.is2.patrones.factory_method;

public class Doc extends Documento {
    @Override
    public void abrir() {
        System.out.println("Se abrirá documento de Word");
    }

    @Override
    public void cerrar() {
        System.out.println("Se cerrará documento de Word");
    }
}

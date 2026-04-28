package pe.edu.ulima.is2.patrones.factory_method;

public class Ppt extends Documento {
    @Override
    public void abrir() {
        System.out.println("Se abrirá documento de PowerPoint");
    }

    @Override
    public void cerrar() {
        System.out.println("Se cerrará documento de PowerPoint");
    }
}

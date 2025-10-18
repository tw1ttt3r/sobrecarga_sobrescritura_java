package core;

import java.util.ArrayList;
import java.util.List;

public class Utils {

    List<Contacto> contactos = new ArrayList<Contacto>();

    int contactosSinNombre = 0;

    public void registrarNuevoContactoVacio() {
        this.contactosSinNombre += 1;
    }

    public String registroContactoNuevoExitoso(Contacto c) {
        this.contactos.add(c);
        return c.getNombre() + " ha sido registrado correctamente ";
    }
}

package core;

import java.util.Objects;

public class Contacto {

    private String nombre = "";
    private String telefono = "";
    private String email = "";

    public Contacto(String nombre, String telefono) {
        this.nombre = nombre;
        this.telefono = telefono;
    }

    public Contacto(String nombre, String telefono, String email) {
        this.nombre = nombre;
        this.telefono = telefono;
        this.email = email;
    }

    public Contacto() {
        this.nombre = "Contacto temp";
    }

    public String getTelefono() {
        return this.telefono;
    }

    public String getNombre() {
        return this.nombre;
    }

    public String getEmail() {
        return this.email;
    }

    @Override
    public String toString() {
        return "Información del contacto: { nombre='%s', telefono='%s', email='%s' }".formatted(nombre, telefono, email);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.nombre, this.telefono);
    }

    @Override
    public boolean equals(Object obj) {
        Contacto c = (Contacto) obj;
        boolean equalsNombre = this.nombre.equals(c.getNombre());
        boolean equalsTelefono = this.telefono.equals(c.getTelefono());
        boolean equalsEmail = this.email.equals(c.getEmail());
        return equalsEmail && equalsTelefono && equalsNombre;
    }
}

package core;

import java.util.Objects;

public class Persona {

    // información mutable
    /*
    * edad
    * dirección
    * estado civil
    * */

    // informacion inmutable
    /**
     *
     * tipo de sangre
     * huellas
     * numero identificación
     */

    private int edad;
    private String direccion;
    private char edo_civil;
    private String nombre;

    private final String tipo_sangre;
    private final String huellas;
    private final String numero_identificacion;
    private char genero;

    public Persona(String numero_identificacion, String huellas, String nombre, String tipo_sangre) {
        this.numero_identificacion = numero_identificacion;
        this.huellas = huellas;
        this.nombre = nombre;
        this.tipo_sangre = tipo_sangre;
    }

    public int getEdad() { return this.edad; }
    public String getDireccion() { return this.direccion; }
    public char getEdo_civil() { return this.edo_civil; }
    public String getTipo_sangre() { return this.tipo_sangre; }
    public String getHuellas() { return this.huellas; }
    public String getNumero_identificacion() { return this.numero_identificacion; }
    public char getGenero() { return this.genero; }
    public String getNombre() { return this.nombre; }

    public void setEdad(int edad) { this.edad = edad; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
    public void setEdo_civil(char edo) { this.edo_civil = edo; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setGenero(char genero) { this.genero = genero; }

    @Override
    public String toString() {
        return "Hola soy nombre='%s', mi edad es edad='%s'".formatted(nombre, edad);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.numero_identificacion);
    }

}

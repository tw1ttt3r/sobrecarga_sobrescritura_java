import core.*;

public class Main {

    public  static void main(String[] args) {
        Contacto c1 = new Contacto("Pedro", "2536982350");
        System.out.println("Nombre del contacto: "+c1.getNombre());
        System.out.println("Telefono del contacto: "+c1.getTelefono());
        System.out.println("Hash c1: "+c1.hashCode());
        System.out.println("Hash c1: "+c1.toString());

        Contacto c11 = new Contacto("Pedro", "2536982350");
        System.out.println("Nombre del contacto: "+c11.getNombre());
        System.out.println("Telefono del contacto: "+c11.getTelefono());
        System.out.println("THash c11 "+c11.hashCode());
        System.out.println("THash c11 "+c11.toString());

        Contacto c2 = new Contacto("Pedro", "2536982350", "pedrito@correo.com");
        System.out.println("Nombre del contacto: "+c2.getNombre());
        System.out.println("Telefono del contacto: "+c2.getTelefono());
        System.out.println("Email del contacto: "+c2.getEmail());

        Contacto c3 = new Contacto();
        System.out.println("Nombre del contacto: "+c3.getNombre());
        System.out.println("Telefono del contacto: "+c3.getTelefono());
        System.out.println("Email del contacto: "+c3.getEmail());

        System.out.println("Objeto c1: "+ c1.toString());
        System.out.println("Objeto c1: "+ c1.hashCode());
        System.out.println("Objeto c1: "+ c1.equals(c2));

        System.out.println(c1.equals(c11));

        Persona p1 = new Persona("pe0235dewd33d5", "c4dscds5_c6ds0ds6c","Pedrito Sola", "A+");

        System.out.println("Persona: "+ p1.getNombre());
        System.out.println("Persona: "+ p1.getEdad());
        p1.setEdad(24);
        System.out.println("Persona: "+ p1.getEdad());
    }
}

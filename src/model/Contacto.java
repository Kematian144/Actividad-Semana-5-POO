package model;

/**
 * Clase que representa los datos de contacto.
 * Se utilizará como parte de la composición en la clase abstracta Persona.
 */
public class Contacto {
    // Atributos encapsulados
    private String telefono;
    private String correo;

    // Constructor para inicializar el contacto
    public Contacto(String telefono, String correo) {
        this.telefono = telefono;
        this.correo = correo;
    }

    // Getters y setters
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    @Override
    public String toString() {
        return "Tel: " + telefono + " | Correo: " + correo;
    }
}

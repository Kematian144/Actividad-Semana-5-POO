package model;

/**
 * Clase abstracta que define el molde para cualquier tipo de persona en la agencia.
 * Aplica el principio de abstracción y encapsulamiento.
 */
public abstract class Persona {
    private String rut;
    private String nombre;
    
    // Relación de composición: Toda Persona tiene obligatoriamente un Contacto asociado
    private Contacto contacto; 

    public Persona(String rut, String nombre, Contacto contacto) {
        this.rut = rut;
        this.nombre = nombre;
        this.contacto = contacto;
    }

    // Getters y setters
    public String getRut() { return rut; }
    public void setRut(String rut) { this.rut = rut; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public Contacto getContacto() { return contacto; }
    public void setContacto(Contacto contacto) { this.contacto = contacto; }

    /**
     * Método polimórfico para mostrar el detalle base de la persona.
     */
    @Override
    public String toString() {
        return String.format("RUT: %s | Nombre: %s | Contacto: [%s]", rut, nombre, contacto);
    }
}

package model;

/**
 * Subclase que representa a un Guía turístico.
 * Hereda de Persona y añade atributos específicos a su rol.
 */
public class Guia extends Persona {
    // Atributo específico de la clase Guia
    private String idiomas;

    public Guia(String rut, String nombre, Contacto contacto, String idiomas) {
        // Llamada al constructor de la superclase (Persona)
        super(rut, nombre, contacto);
        this.idiomas = idiomas;
    }

    public String getIdiomas() { return idiomas; }
    public void setIdiomas(String idiomas) { this.idiomas = idiomas; }

    @Override
    public String toString() {
        return "[Guía] " + super.toString() + " | Idiomas: " + idiomas;
    }
}

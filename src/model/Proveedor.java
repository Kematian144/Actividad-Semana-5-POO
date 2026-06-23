package model;

/**
 * Subclase que representa a un Proveedor de servicios.
 * Hereda de Persona y especifica el tipo de servicio ofrecido.
 */
public class Proveedor extends Persona {
    private String tipoServicio;

    public Proveedor(String rut, String nombre, Contacto contacto, String tipoServicio) {
        super(rut, nombre, contacto);
        this.tipoServicio = tipoServicio;
    }

    public String getTipoServicio() { return tipoServicio; }
    public void setTipoServicio(String tipoServicio) { this.tipoServicio = tipoServicio; }

    @Override
    public String toString() {
        return "[Proveedor] " + super.toString() + " | Servicio: " + tipoServicio;
    }
}

package clinicalhouse.com.clinova.persona.domain.model;

public enum Sexo {
    MASCULINO("Masculino"),
    FEMENINO("Femenino"),
    INTERSEXUAL("Intersexual"),
    NO_BINARIO("No Binario"),
    PREFIERO_NO_DECIR("Prefiero no decirlo"),
    OTRO("Otro");

    private final String descripcion;

    Sexo(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }
}
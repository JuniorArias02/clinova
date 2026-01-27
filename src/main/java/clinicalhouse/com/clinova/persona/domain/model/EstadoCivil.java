package clinicalhouse.com.clinova.persona.domain.model;

public enum EstadoCivil {
    SOLTERO("Soltero/a"),
    CASADO("Casado/a"),
    UNION_LIBRE("Unión Libre"),
    DIVORCIADO("Divorciado/a"),
    VIUDO("Viudo/a"),
    OTRO("Otro");

    private final String descripcion;

    EstadoCivil(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }
}
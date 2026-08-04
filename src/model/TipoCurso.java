package model;

public enum TipoCurso {
    INDIVIDUAL("Clase Individual"),
    CURSO_PREPA("Curso a Prepa"),
    CURSO_PREPA_TOEFL("Curso Prepa + TOEFL"),
    CURSO_FACULTAD("Curso Facultad"),
    CURSO_FACULTAD_TOEFL("Curso Facultad + TOEFL"),
    TOEFL("TOEFL");

    private final String descripcion;

    TipoCurso(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }
}
package model;

import java.util.Arrays;
import java.util.List;


public enum NivelEscolar {
    PRIMARIA("Primaria", Arrays.asList(TipoCurso.INDIVIDUAL)),
    SECUNDARIA("Secundaria", Arrays.asList(TipoCurso.INDIVIDUAL, TipoCurso.CURSO_PREPA, TipoCurso.TOEFL)),
    PREPARATORIA("Preparatoria", Arrays.asList(TipoCurso.INDIVIDUAL, TipoCurso.CURSO_FACULTAD, TipoCurso.TOEFL)),
    FACULTAD("Facultad", Arrays.asList(TipoCurso.INDIVIDUAL, TipoCurso.TOEFL));

    private final String descripcion;
    NivelEscolar(String descripcion, List<TipoCurso> cursosPermitidos) {
        this.descripcion = descripcion;
    }
    public String getDescripcion() {
        return descripcion;
    }

    /**
     * Regresa la lista de cursos válidos según el nivel escolar seleccionado
     */
    public List<TipoCurso> getCursosPermitidos() {
        switch (this) {
            case PRIMARIA:
                return Arrays.asList(TipoCurso.INDIVIDUAL);

            case SECUNDARIA:
                return Arrays.asList(
                    TipoCurso.INDIVIDUAL, 
                    TipoCurso.CURSO_PREPA, 
                    TipoCurso.CURSO_PREPA_TOEFL,
                    TipoCurso.TOEFL
                );

            case PREPARATORIA:
                return Arrays.asList(
                    TipoCurso.INDIVIDUAL, 
                    TipoCurso.CURSO_FACULTAD, 
                    TipoCurso.CURSO_FACULTAD_TOEFL,
                    TipoCurso.TOEFL
                );

            case FACULTAD:
                return Arrays.asList(
                    TipoCurso.INDIVIDUAL, 
                    TipoCurso.TOEFL
                );

            default:
                return Arrays.asList();
        }
    }
}
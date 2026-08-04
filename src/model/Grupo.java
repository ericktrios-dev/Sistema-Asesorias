package model;

import java.util.ArrayList;
import java.util.List;


public class Grupo {

	private String idGrupo;
	private String nombreGrupo; // Ej: "Prepa Feb-Jun 2026"
	private TipoCurso tipoCurso;
	private List<Alumno> alumnosInscritos;
	
	public Grupo(String idGrupo, String nombreGrupo, TipoCurso tipoCurso) {
		
		if (tipoCurso != TipoCurso.CURSO_PREPA && 
	            tipoCurso != TipoCurso.CURSO_FACULTAD && 
	            tipoCurso != TipoCurso.TOEFL) {
	            throw new IllegalArgumentException(
	                "El tipo de curso debe ser 'Curso a Prepa', 'Curso Facultad' o 'TOEFL'."
	            );
	        }

	        this.idGrupo = idGrupo;
	        this.nombreGrupo = nombreGrupo;
	        this.tipoCurso = tipoCurso;
	        this.alumnosInscritos = new ArrayList<>();
	    }
	
	public String getIdGrupo() { return idGrupo; }
    public String getNombreGrupo() { return nombreGrupo; }
    public void setNombreGrupo(String nombreGrupo) { this.nombreGrupo = nombreGrupo; }

    public TipoCurso getTipoCurso() { return tipoCurso; }
    public void setTipoCurso(TipoCurso tipoCurso) { this.tipoCurso = tipoCurso; }

    public List<Alumno> getAlumnosInscritos() { return alumnosInscritos; }

    @Override
    public String toString() {
        return "ID: " + idGrupo + " | Grupo: " + nombreGrupo + " | Curso: " + tipoCurso.getDescripcion() +
               " | Alumnos inscritos: " + alumnosInscritos.size();
    }
}
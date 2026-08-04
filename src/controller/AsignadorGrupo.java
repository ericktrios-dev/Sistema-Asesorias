package controller;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import model.Alumno;
import model.Grupo;
import model.NivelEscolar;
import model.TipoCurso;

public class AsignadorGrupo {

    private static final String ARCHIVO_CONTROL = "control_grupos.csv";

    public boolean asignarAlumnoAGrupo(Alumno alumno, Grupo grupo) {
        NivelEscolar nivel = alumno.getNivelEscolar();
        TipoCurso cursoGrupo = grupo.getTipoCurso();

        // Validaciones por regla de negocio
        switch (cursoGrupo) {
            case CURSO_PREPA:
                if (nivel != NivelEscolar.SECUNDARIA) {
                    System.out.println("❌ Error: El alumno " + alumno.getNombre() + 
                        " (" + nivel.getDescripcion() + ") no aplica para 'Curso a Prepa'. Solo alumnos de Secundaria.");
                    return false;
                }
                break;

            case CURSO_FACULTAD:
                if (nivel != NivelEscolar.PREPARATORIA) {
                    System.out.println("❌ Error: El alumno " + alumno.getNombre() + 
                        " (" + nivel.getDescripcion() + ") no aplica para 'Curso a Facultad'. Solo alumnos de Preparatoria.");
                    return false;
                }
                break;

            case TOEFL:
                if (nivel == NivelEscolar.PRIMARIA) {
                    System.out.println("❌ Error: El alumno " + alumno.getNombre() + 
                        " (" + nivel.getDescripcion() + ") no aplica para 'Curso TOEFL'.");
                    return false;
                }
                break;

            default:
                return false;
        }

        grupo.getAlumnosInscritos().add(alumno);
        System.out.println("✅ " + alumno.getNombre() + " asignado correctamente al grupo: " + grupo.getNombreGrupo());

        guardarAsignacionEnArchivo(alumno, grupo);
        return true;
    }

    private void guardarAsignacionEnArchivo(Alumno alumno, Grupo grupo) {
        String fechaRegistro = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

        try (FileWriter fw = new FileWriter(ARCHIVO_CONTROL, true);
             BufferedWriter bw = new BufferedWriter(fw);
             PrintWriter out = new PrintWriter(bw)) {

            out.printf("%s,%s,%s,%s,%s,%s,%s,%s%n",
                grupo.getIdGrupo(),
                grupo.getNombreGrupo(),
                grupo.getTipoCurso().getDescripcion(),
                alumno.getIdAlumno(),
                alumno.getNombre(),
                alumno.getNivelEscolar().getDescripcion(),
                alumno.getEscuelaProcedencia(),
                fechaRegistro
            );

            System.out.println("💾 Registro guardado en " + ARCHIVO_CONTROL);

        } catch (IOException e) {
            System.err.println("❌ Error al escribir en el archivo: " + e.getMessage());
        }
    }
}


package view;

import controller.AsignadorGrupo;
import model.Alumno;
import model.Grupo;
import model.NivelEscolar;
import model.TipoCurso;

public class Main {
    public static void main(String[] args) {

        // 1. Crear Grupos con la nueva estructura (ID, Nombre, TipoCurso)
        Grupo gPrepa = new Grupo("GRP-001", "Prepa Feb-Jun 2026", TipoCurso.CURSO_PREPA);
        Grupo gFacultad = new Grupo("GRP-002", "Facultad Ago-Dic 2026", TipoCurso.CURSO_FACULTAD);
        var gToefl = new Grupo("GRP-003", "TOEFL Intensivo 2026", TipoCurso.TOEFL);

        // 2. Crear Alumno de prueba
        Alumno a1 = new Alumno("Carlos Gómez", "8112345678", "carlos@mail.com",
                NivelEscolar.SECUNDARIA, "Secundaria 11", TipoCurso.CURSO_PREPA,
                "Roberto Gómez", "8119998877", "roberto@mail.com");

        // 3. Instanciar el Asignador desde el paquete controller
        AsignadorGrupo asignador = new AsignadorGrupo();

        System.out.println("--- PRUEBA DE ASIGNACIÓN DE GRUPOS ---");
        
        // Asignación válida
        asignador.asignarAlumnoAGrupo(a1, gPrepa);

        // Asignación inválida por regla de negocio
        asignador.asignarAlumnoAGrupo(a1, gFacultad);
    }
}
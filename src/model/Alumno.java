package model;

public class Alumno {
	
	private static int contadorId = 1;
	
	// Atributos del Alumno
    private String idAlumno;
    private String nombre;
    private String telefono;
    private String correo;
    
    // Nivel Escolar, Escuela y Tipo de Curso
    private NivelEscolar nivelEscolar;
    private String escuelaProcedencia;
    private TipoCurso tipoCurso;

    // Atributos del Tutor
    private String nomTutor;
    private String telTutor;
    private String mailTutor;
		
	
	
	// Constructor completo con validación de curso por nivel escolar
    public Alumno(String nombre, String telefono, String correo, 
                  NivelEscolar nivelEscolar, String escuelaProcedencia, TipoCurso tipoCurso,
                  String nomTutor, String telTutor, String mailTutor) {

        // Validar que el tipoCurso sea permitido para el nivelEscolar elegido
        if (!nivelEscolar.getCursosPermitidos().contains(tipoCurso)) {
            throw new IllegalArgumentException(
                "El curso '" + tipoCurso.getDescripcion() + "' no está permitido para nivel " + nivelEscolar.getDescripcion()
            );
        }

        this.idAlumno = generarIdSecuencial();
        this.nombre = nombre;
        this.telefono = telefono;
        this.correo = correo;
        this.nivelEscolar = nivelEscolar;
        this.escuelaProcedencia = escuelaProcedencia;
        this.tipoCurso = tipoCurso;
        this.nomTutor = nomTutor;
        this.telTutor = telTutor;
        this.mailTutor = mailTutor;
    }
    
    
    // Generador automático de ID con prefijo (Ej: ALU-00001)
    private static synchronized String generarIdSecuencial() {
        String idFormateado = String.format("ALU-%05d", contadorId);
        contadorId++;
        return idFormateado;
    }
	
		// --- GETTERS Y SETTERS ---
	public String getIdAlumno() {   return idAlumno;     }
    public String getNombre() {     return nombre;           }
    	public void setNombre(String nombre) {         this.nombre = nombre;     }
    public String getTelefono() {         return telefono;     }
        public void setTelefono(String telefono) {         this.telefono = telefono;     }
    public String getCorreo() {         return correo;     }
    	public void setCorreo(String correo) {         this.correo = correo;     }
    public String getEscuelaProcedencia() {         return escuelaProcedencia;     }
    	public void setEscuelaProcedencia(String escuelaProcedencia) {        this.escuelaProcedencia = escuelaProcedencia;     }
    public String getNomTutor() {        return nomTutor;     }
    	public void setNomTutor(String nomTutor) {         this.nomTutor = nomTutor;     }
    public String getTelTutor() {         return telTutor;     }
    	public void setTelTutor(String telTutor) {         this.telTutor = telTutor;     }
    public String getMailTutor() {	        return mailTutor;	    }
    	public void setMailTutor(String mailTutor) {	        this.mailTutor = mailTutor;	    }
    	public void actualizarContacto(String telefono, String correo) {	
        this.telefono = telefono;
        this.correo = correo;
		}
	
    	@Override
        public String toString() {
            return "ID: " + idAlumno + " | Alumno: " + nombre + 
                   " | Nivel: " + nivelEscolar.getDescripcion() + " (" + escuelaProcedencia + ")" +
                   " | Curso: " + tipoCurso.getDescripcion() +
                   " | Tutor: " + nomTutor + " (" + telTutor + ")";
        }


		public NivelEscolar getNivelEscolar() {
			// TODO Auto-generated method stub
			return null;
		}
    }
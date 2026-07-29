
public class Alumno {
	
	private static int contadorId = 1;
	
	private String idAlumno;
	private String nombre;
	private int telefono;
	private String correo;
	
	public Alumno(String nombre, int telefono, String correo) 
	{
		this.idAlumno = generarIdSecuencial();
		this.nombre = nombre;
		this.telefono = telefono;
		this.correo = correo; 
	}
	
	private synchronized String generarIdSecuencial() {
        String idFormateado = String.format("%05d", contadorId);
        contadorId++;
        return idFormateado;
    }
	
	
	
	public String IdAlumno() { return idAlumno; }
	public String getNombre() { return nombre; }
	public int getTelefono() { return telefono; }
	public String getCorreo() { return correo;}
	
	public void actualizarContacto(int telefono, String correo) {
		this.telefono = telefono;
		this.correo = correo;
		}
	

}

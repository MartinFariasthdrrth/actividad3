package act3A;

public class Gente {
 
	String nombre;
	String apellidos;
	int edad;
	boolean casado;
	int numeroDocumentoIdentidad;

	public Gente() {
		
	}

	public Gente(String nombre, String apellidos, int edad, boolean casado, int numeroDocumentoIdentidad) {
	
		this.nombre = nombre;
		this.apellidos = apellidos;
		this.edad = edad;
		this.casado = casado;
		this.numeroDocumentoIdentidad = numeroDocumentoIdentidad;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellidos() {
		return apellidos;
	}

	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}

	public boolean isCasado() {
		return casado;
	}

	public void setCasado(boolean casado) {
		this.casado = casado;
	}

	public int getNumeroDocumentoIdentidad() {
		return numeroDocumentoIdentidad;
	}

	public void setNumeroDocumentoIdentidad(int numeroDocumentoIdentidad) {
		this.numeroDocumentoIdentidad = numeroDocumentoIdentidad;
	}

	
	public String toString() {
		return "Gente [nombre=" + nombre + ", apellidos=" + apellidos + ", edad=" + edad + ", casado=" + casado
				+ ", numeroDocumentoIdentidad=" + numeroDocumentoIdentidad + "]";
	}
	
	public void mostrar() {
		System.out.println(toString());
	}

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}

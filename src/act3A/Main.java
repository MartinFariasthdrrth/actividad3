package act3A;

public class Main {

	public static void main(String[] args) {
		
		Gente gente = new Gente("agustina","hidalgo",16, false, 49628599);
		
		System.out.println("probando el "+ gente.apellidos + ":");
		System.out.println("probando el "+ gente.nombre + ":");
		System.out.println("probando el "+ gente.edad + ":");
		System.out.println("probando el "+ gente.casado + ":");
		System.out.println("probando el "+ gente.numeroDocumentoIdentidad + ":");
		
		
		gente.setNombre("Rodrigo");
		gente.setApellidos("Farias");
		gente.setNumeroDocumentoIdentidad(49624716);
		
		
		
		System.out.println("DATOS MODIFICADOS");
		System.out.println("nombre: "+gente.getNombre());
		System.out.println("apellido: "+gente.getApellidos());
		System.out.println("DNI: "+ gente.getNumeroDocumentoIdentidad());
		
		
		
		
		
		
		
	}
	
}

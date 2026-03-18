package act3A;

public class Main {

	public static void main(String[] args) {
		
		Gente gente = new Gente("agustina","hidalgo",16, false, 49628599);
		
		System.out.println("probando el "+ gente.apellidos + ":");
		System.out.println("probando el "+ gente.nombre + ":");
		System.out.println("probando el "+ gente.edad + ":");
		System.out.println("probando el "+ gente.casado + ":");
		System.out.println("probando el "+ gente.numeroDocumentoIdentidad + ":");
		
		
		
		gente.setApellidos("Farias");
		gente.setNumeroDocumentoIdentidad(49624716);
		
		
		
		System.out.println("DATOS MODIFICADOS");
		
		gente.mostrar();
		
		System.out.println("apellido: "+gente.getApellidos());
		System.out.println("DNI: "+ gente.getNumeroDocumentoIdentidad());
		
		
		Gente gente2 = new Gente();
		gente2.setNombre("Rodrigo");
		gente2.setApellidos("Hidalgo");
		gente2.setEdad(15);
		gente2.setCasado(true);
		gente2.setNumeroDocumentoIdentidad(498545787);
		
		gente2.mostrar();
		
		
Gente gente3 = new Gente("miriam","santos",37, true, 49628598);
		
		System.out.println(gente3.apellidos);
		System.out.println(gente3.nombre  );
		System.out.println(gente3.edad  );
		System.out.println(gente3.casado  );
		System.out.println(gente3.numeroDocumentoIdentidad);
		
		
		
		gente3.mostrar();
	}
	
}

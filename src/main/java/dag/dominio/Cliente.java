package dag.dominio;
public class Cliente {
	//Atributos
	private String cedula;
	private String nombre;
	private String apellido;
	private String telefono;
	private String email;
	
	//Constructor
	public Cliente(String cedula,String nombre, String apellido, String telefono, String email){
		
		this.cedula = cedula;
		this.nombre = nombre;
		this.apellido = apellido;
		this.telefono = telefono;
		this.email = email;
		
		
	}
	
	// Método get
	
	public String getCedula(){
		return this.cedula;
	}
	
	public String getNombre(){
		return this.nombre;
	}
	
	public String getApellido(){
		return this.apellido;
	}
	
	public String getTelefono(){
		return this.telefono;
	}
	
	public String getEmail(){
		return this.email;
	}
	
}
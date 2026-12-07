package eJER1_Operacionesbasicasconficheros;

public class Usuario {

	private String nombre;
	private String mail;
	private String password;

	
	public Usuario(String nombre, String mail, String password) {
		   this.nombre = nombre;
		   this.mail = mail;
		   this.password = password;
	}			
	public String getNombre() {
		   return nombre;
	}
	public void setNombre (String nombre) {
				this.nombre = nombre;
	}			
	public String getMail() {
				return mail;
	}
	public void setMail (String mail) {
		        this.mail = mail;
	}
	public String getPassword() {
				return password;
	}
	public void setPassord (String password) {
				this.password = password;
    }			
	@Override 
	public String toString() {
				return ("Usuario [nombre=" + nombre + ", mail=" + mail + ", password=" + password + "]");
	}	
		
	
}


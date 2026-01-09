package Modelo;

public class Futbolista {
	private String dni;
	private String nombre;
	private String apellido;
	private double salario;
	private int idEquipo;
	public Futbolista() {
	}
	public Futbolista(String dni, String nombre, String apellido) {
		this.dni = dni;
		this.nombre = nombre;
		this.apellido = apellido;
	}
	
	public Futbolista(String dni, String nombre, String apellido, double salario) {
		this.dni = dni;
		this.nombre = nombre;
		this.apellido = apellido;
		this.salario = salario;
	}
	public Futbolista(String dni, String nombre, String apellido, double salario, int idEquipo) {
		this.dni = dni;
		this.nombre = nombre;
		this.apellido = apellido;
		this.salario = salario;
		this.idEquipo = idEquipo;
	}
	public String getDni() {
		return dni;
	}
	public void setDni(String dni) {
		this.dni = dni;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getApellido() {
		return apellido;
	}
	public void setApellido(String apellido) {
		this.apellido = apellido;
	}
	public double getSalario() {
		return salario;
	}
	public void setSalario(double salario) {
		this.salario = salario;
	}
	public int getIdEquipo() {
		return idEquipo;
	}
	public void setIdEquipo(int idEquipo) {
		this.idEquipo = idEquipo;
	}
	
	// Métodos legacy para compatibilidad con el código existente
	public String getNan() {
		return dni;
	}
	public void setNan(String nan) {
		this.dni = nan;
	}
	public String getIzena() {
		return nombre;
	}
	public void setIzena(String izena) {
		this.nombre = izena;
	}
	public String getAbizena() {
		return apellido;
	}
	public void setAbizena(String abizena) {
		this.apellido = abizena;
	}
	public double getSoldata() {
		return salario;
	}
	public void setSoldata(double soldata) {
		this.salario = soldata;
	}
	public int getIdTaldea() {
		return idEquipo;
	}
	public void setIdTaldea(int idTaldea) {
		this.idEquipo = idTaldea;
	}
	
	@Override
	public String toString() {
		return "Futbolista [dni=" + dni + ", nombre=" + nombre + ", apellido=" + apellido + ", salario=" + salario
				+ ", idEquipo=" + idEquipo + "]";
	}
	
	
}
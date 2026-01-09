package Modelo;

public class Taldea {
	private int idEquipo;
	private String nombre;
	private String ciudad;
	public Taldea() {
	}
	public Taldea(int idEquipo, String nombre, String ciudad) {
		this.idEquipo = idEquipo;
		this.nombre = nombre;
		this.ciudad = ciudad;
	}
	public int getIdEquipo() {
		return idEquipo;
	}
	public void setIdEquipo(int idEquipo) {
		this.idEquipo = idEquipo;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getCiudad() {
		return ciudad;
	}
	public void setCiudad(String ciudad) {
		this.ciudad = ciudad;
	}
	
	// Métodos legacy para compatibilidad con el código existente
	public int getIdTaldea() {
		return idEquipo;
	}
	public void setIdTaldea(int idTaldea) {
		this.idEquipo = idTaldea;
	}
	public String getIzena() {
		return nombre;
	}
	public void setIzena(String izena) {
		this.nombre = izena;
	}
	public String getHerria() {
		return ciudad;
	}
	public void setHerria(String herria) {
		this.ciudad = herria;
	}
	
	@Override
	public String toString() {
		return "Equipo [idEquipo=" + idEquipo + ", nombre=" + nombre + ", ciudad=" + ciudad + "]";
	}
	
}
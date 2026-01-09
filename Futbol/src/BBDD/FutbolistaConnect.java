package BBDD;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import Modelo.Futbolista;


public class FutbolistaConnect {
	private Connection conexion() {
		String url = "jdbc:mysql://localhost:3306/futbol";
        String username = "root";
        String password = "";
        Connection connection	 = null;
        try {
        	connection = DriverManager.getConnection(url, username, password);
            //System.out.println("Conectado a la base de datos");
            
        } catch (SQLException e) {
            System.out.println("Error al conectar " + e.getMessage());
        }
 
		return connection;
	}
	
	
	public Futbolista getFutbolistaDesdeID(String id) throws SQLException {
		Connection con = conexion();
		Statement st = con.createStatement();
		String consulta= "SELECT * FROM futbolistas WHERE dni='"+id+"';";
        ResultSet resultSet = (ResultSet) st.executeQuery(consulta);
        Futbolista fut=new Futbolista();
        while (resultSet.next()) {
            String nombre = resultSet.getString("nombre");
            String apellidos= resultSet.getString("apellido");
            Double salario = resultSet.getDouble("salario");
            int equipo= resultSet.getInt("idEquipo");
            fut = new Futbolista(id, nombre, apellidos, salario, equipo);
        }
		return fut;
	}
	
	
	public void crearFutbolista(Futbolista fut) throws SQLException {
		Connection con = conexion();
		Statement st = con.createStatement();
		String consulta= "INSERT INTO futbolistas "
				+ "(dni, nombre, apellido, salario, idEquipo) VALUES ('"+fut.getNan()+"', '"+fut.getIzena()+"', '"
				+ fut.getAbizena()+"', '"+fut.getSoldata()+"', '"+fut.getIdTaldea()+"');";
		boolean resultado=st.execute(consulta);
		/*if (resultado==true) {
			System.out.println("El futbolista se ha creado correctamente.");
		}else {
			System.out.println("El futbolista no se ha creado.");
		}*/
		con.close();
	}
	public void eliminarFutbolista(String DNIFut) throws SQLException {
		Connection con = conexion();
		Statement st = con.createStatement();
		String consulta= "DELETE FROM usuarios WHERE id='"+DNIFut+"'";
        
		st.execute(consulta);
		
		
	}
	public ArrayList<Futbolista> getFutbolistas() throws SQLException {
		Connection con = conexion();
		Statement st = con.createStatement();
		String consulta= "SELECT * FROM futbolistas;";
        ResultSet resultSet = (ResultSet) st.executeQuery(consulta);
		ArrayList<Futbolista> listaFutbolistas=new ArrayList<Futbolista>();
		try {
        while (resultSet.next()) {
        	Futbolista fut =new Futbolista(); 
            fut.setNan(resultSet.getString("dni"));
            fut.setIzena(resultSet.getString("nombre"));
            fut.setAbizena(resultSet.getString("apellido"));
            fut.setSoldata(resultSet.getInt("salario"));
            fut.setIdTaldea(resultSet.getInt("idEquipo"));
            listaFutbolistas.add(fut);
        }
        }
        catch (Exception e) {
        	System.err.println("Error en getFutbolistas");
        }
		return listaFutbolistas;
	}

}
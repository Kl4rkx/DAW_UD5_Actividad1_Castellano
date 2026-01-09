package BBDD;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import Modelo.Taldea;


public class TaldeaConnect {
	private static Connection conexion() {
		String url = "jdbc:mysql://localhost:3306/futbol";
        String username = "root";
        String password = "";
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, username, password);
            //System.out.println("Conectado a la base de datos");
            
        } catch (SQLException e) {
            System.out.println("Error al conectar" );
        }
        
		return connection;
	}
	
	public static ArrayList<Taldea> getEquipos() throws SQLException {
		Connection con = conexion();
		Statement st = con.createStatement();
		String consulta= "SELECT * FROM equipos;";
        ResultSet resultSet = (ResultSet) st.executeQuery(consulta);
		ArrayList<Taldea> listaEquipos=new ArrayList<Taldea>();
        
        try {
        while (resultSet.next()) {
        	Taldea equipo =new Taldea();
        	equipo.setIdTaldea(resultSet.getInt("idEquipo"));
            equipo.setIzena(resultSet.getString("nombre"));
            equipo.setHerria(resultSet.getString("ciudad"));
            
            listaEquipos.add(equipo);
            //System.out.println(listaFutbolistas.toString());
        }
        }
        catch (Exception e) {
        	System.err.println("Error en getEquipos");
        }
        
		return listaEquipos;
	}
	
	
	
	public static Taldea getEquipoDesdeID(int id) throws SQLException {
		Connection con = conexion();
		Statement st = con.createStatement();
		String consulta= "SELECT * FROM equipos WHERE idEquipo="+id+";";
        ResultSet resultSet = (ResultSet) st.executeQuery(consulta);
        Taldea equipo= new Taldea();
        while (resultSet.next()) {
            String nombre = resultSet.getString("nombre");
            int idEquipo= resultSet.getInt("idEquipo");
            String ciudad= resultSet.getString("ciudad");
            equipo = new Taldea(idEquipo, nombre, ciudad);
        }
		return equipo;
	}
	public static void crearEquipo(Taldea equipo) throws SQLException {
		Connection con = conexion();
		Statement st = con.createStatement();
		String consulta= "INSERT INTO equipos "
				+ "(idEquipo, nombre, ciudad) VALUES ('"+equipo.getIdTaldea()+"', '"+equipo.getIzena()+"', '"+
				equipo.getHerria()+"');";
        
		st.execute(consulta);
//			System.out.println(resultado);
		
		System.out.println("El equipo se ha creado correctamente!!");
		con.close();
	}
	public void eliminarFutbolista(String DNIFut) throws SQLException {
		Connection con = conexion();
		Statement st = con.createStatement();
		String consulta= "DELETE FROM futbolistas WHERE id='"+DNIFut+"'";
	        
			st.execute(consulta);
			
			
	}

}
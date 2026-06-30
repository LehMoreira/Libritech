package fase2.libritech.entities;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {
	 private static final String URL ="jdbc:mysql://localhost:3306/db_libritech" ;
	    
	   
	    public static Connection getConexao(String usuario, String senha) {
	        try {
	            return DriverManager.getConnection(URL, usuario, senha); 
	        } catch (SQLException e) {
	             System.err.println("Erro: " + e.getMessage());
	             return null;
	        } 
	    
	    }
	    
}
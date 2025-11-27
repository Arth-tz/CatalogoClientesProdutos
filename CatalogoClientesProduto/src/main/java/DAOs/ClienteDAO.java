package DAOs;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import model.DataBaseConnection;
import model.Cliente;

public class ClienteDAO {
	
	public void InserirDB(Cliente cliente) throws ClassNotFoundException {
		final String CommandInsert = "INSERT INTO clientes (nome, CPF, RG, email) VALUES (?, ?, ?, ?)";
		
		try {
			Connection connection = DataBaseConnection.OpenConnection("catalogo");
			PreparedStatement pstmt = connection.prepareStatement(CommandInsert);
			
			pstmt.setString(1, cliente.getNome());
			pstmt.setString(2, cliente.getCPF());
			pstmt.setString(3, cliente.getRG());
			pstmt.setString(4, cliente.getEmail());
			
			pstmt.executeUpdate();  

	        pstmt.close();
	        connection.close();
	        
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	public ArrayList<Cliente> Listar() throws ClassNotFoundException {
		ArrayList<Cliente> ListaClientes = new ArrayList<>();
		final String CommandSelect = "SELECT * FROM clientes";
		
		try {
			Connection connection = DataBaseConnection.OpenConnection("catalogo");
			PreparedStatement pstmt = connection.prepareStatement(CommandSelect);
			
			ResultSet resultSet = pstmt.executeQuery();
			
			while(resultSet.next()){
				Cliente cliAtu = new Cliente();
				cliAtu.setCodigo(resultSet.getInt("codigo"));
				cliAtu.setNome(resultSet.getString("nome"));
				cliAtu.setCPF(resultSet.getString("CPF"));
				cliAtu.setRG(resultSet.getString("RG"));
				cliAtu.setEmail(resultSet.getString("email"));
				
				ListaClientes.add(cliAtu);
				
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return ListaClientes;
	}
	
	public void UpdateDB(Cliente cliente) throws ClassNotFoundException {
		final String CommandUpdate = "UPDATE clientes SET nome=?, CPF=?, RG=?, email=? WHERE codigo = ?";
		
		try {
			Connection connection = DataBaseConnection.OpenConnection("catalogo");
			PreparedStatement pstmt = connection.prepareStatement(CommandUpdate);
			
			pstmt.setString(1, cliente.getNome());
			pstmt.setString(2, cliente.getCPF());
			pstmt.setString(3, cliente.getRG());
			pstmt.setString(4, cliente.getEmail());
			pstmt.setInt(5, cliente.getCodigo());
			
			pstmt.executeUpdate();  

	        pstmt.close();
	        connection.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	public boolean DeleteDBbyCode(int codigo) throws Exception {
		final String CommandUpdate = "DELETE FROM clientes WHERE codigo = ?";
		
		try {
			Connection connection = DataBaseConnection.OpenConnection("catalogo");
			PreparedStatement pstmt = connection.prepareStatement(CommandUpdate);
			
			pstmt.setInt(1, codigo);
			pstmt.executeUpdate();
			return true;
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			if (e.getMessage().contains("constraint") || e.getMessage().contains("foreign key")) {
            throw new Exception("Este produto não pode ser excluído pois está associado a vendas.");
			}
			throw e;		
		}
		
	}
	
	public Cliente SearchByCode(int codigo) throws ClassNotFoundException {

	    String CommandSelect = "SELECT * FROM clientes WHERE codigo=?";
	    
	    Cliente cli = null;
	    try {
	    	Connection conn = DataBaseConnection.OpenConnection("catalogo");
	        PreparedStatement pstmt = conn.prepareStatement(CommandSelect);
	        pstmt.setInt(1, codigo);

	        ResultSet rs = pstmt.executeQuery();

	        if (rs.next()) {
	            cli = new Cliente();
	            cli.setCodigo(rs.getInt("codigo"));
	            cli.setNome(rs.getString("nome"));
	            cli.setCPF(rs.getString("CPF"));
	            cli.setRG(rs.getString("RG"));
	            cli.setEmail(rs.getString("email"));
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return cli;
	}
}

package DAOs;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import model.DataBaseConnection;
import model.Produto;

public class ProdutoDAO {
	public void InserirDB(Produto produto) throws ClassNotFoundException{
		final String CommandInsert = "INSERT INTO produtos (nome, preco) VALUES (?, ?)";
		
		try {
			Connection connection = DataBaseConnection.OpenConnection("catalogo");
			PreparedStatement pstmt = connection.prepareStatement(CommandInsert);
			pstmt.setString(1, produto.getNome());
			pstmt.setDouble(2, produto.getPreco());
			
			pstmt.executeUpdate();  

	        pstmt.close();
	        connection.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	public ArrayList<Produto> Listar() throws ClassNotFoundException{
		ArrayList<Produto> ListaProdutos = new ArrayList<>();
		final String CommandSelect = "SELECT * FROM produtos";
		
		try {
			Connection connection = DataBaseConnection.OpenConnection("catalogo");
			PreparedStatement pstmt = connection.prepareStatement(CommandSelect);
			
			ResultSet resultSet = pstmt.executeQuery();
			
			while(resultSet.next()){
				Produto prodAtu = new Produto();
				prodAtu.setCodigo(resultSet.getInt("codigo"));
				prodAtu.setNome(resultSet.getString("nome"));
				prodAtu.setPreco(resultSet.getDouble("preco"));
	
				ListaProdutos.add(prodAtu);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return ListaProdutos;
	}
	
	public void UpdateDB(Produto produto) throws ClassNotFoundException {
		final String CommandUpdate = "UPDATE produtos SET nome=?, preco=?WHERE codigo = ?";
		
		try {
			Connection connection = DataBaseConnection.OpenConnection("catalogo");
			PreparedStatement pstmt = connection.prepareStatement(CommandUpdate);
			
			pstmt.setString(1, produto.getNome());
			pstmt.setDouble(2, produto.getPreco());
			pstmt.setInt(3, produto.getCodigo());
			
			pstmt.executeUpdate();  

	        pstmt.close();
	        connection.close();
	        
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	public boolean DeleteDBbyCode(int codigo) throws Exception{
		final String CommandUpdate = "DELETE FROM produtos WHERE codigo = ?";
		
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
	
	public void DeleteDBbyName(String nome) throws ClassNotFoundException{
		final String CommandUpdate = "DELETE FROM produtos WHERE nome = ?";
		
		try {
			Connection connection = DataBaseConnection.OpenConnection("catalogo");
			PreparedStatement pstmt = connection.prepareStatement(CommandUpdate);
			
			pstmt.setString(1, nome);
			pstmt.executeUpdate();
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	public Produto SearchByCode(int codigo) throws ClassNotFoundException {

	    String CommandSelect = "SELECT * FROM produtos WHERE codigo=?";
	    
	    Produto prod = null;
	    try {
	    	Connection conn = DataBaseConnection.OpenConnection("catalogo");
	        PreparedStatement pstmt = conn.prepareStatement(CommandSelect);
	        pstmt.setInt(1, codigo);

	        ResultSet rs = pstmt.executeQuery();

	        if (rs.next()) {
	            prod = new Produto();
	            prod.setCodigo(rs.getInt("codigo"));
	            prod.setNome(rs.getString("nome"));
	            prod.setPreco(rs.getDouble("preco"));
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return prod;
	}
}

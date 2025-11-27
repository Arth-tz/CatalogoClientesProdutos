package DAOs;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;


import model.*;

public class VendaDAO {
	 public int inserirVendaDB(Venda venda) throws ClassNotFoundException {
	        final String CommandInsert = "INSERT INTO venda (idCliente, dataVenda) VALUES (?, ?)";

	        try {
	            Connection conn = DataBaseConnection.OpenConnection("catalogo");
	            PreparedStatement stmt = conn.prepareStatement(CommandInsert, 1);
	            stmt.setInt(1, venda.getIdCliente());
	            stmt.setDate(2, venda.getDataVenda());

	            stmt.executeUpdate();

	            ResultSet rs = stmt.getGeneratedKeys();
	            if (rs.next()) {
	                return rs.getInt(1);
	            }

	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	        return -1; 
	    }

	    public Venda SearchById(int idVenda) throws ClassNotFoundException {
	        final String CommandSelect = "SELECT * FROM venda WHERE idVenda = ?";
	        Venda venda = null;

	        try {
	            Connection conn = DataBaseConnection.OpenConnection("catalogo");
	            PreparedStatement stmt = conn.prepareStatement(CommandSelect);
	            stmt.setInt(1, idVenda);

	            ResultSet rs = stmt.executeQuery();

	            if (rs.next()) {
	                venda = new Venda();
	                venda.setIdVenda(rs.getInt("idVenda"));
	                venda.setIdCliente(rs.getInt("idCliente"));
	                venda.setDataVenda(rs.getDate("dataVenda"));
	            }

	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	        return venda;
	    }

	    public ArrayList<Venda> listarTodas() throws ClassNotFoundException {
	        ArrayList<Venda> lista = new ArrayList<>();
	        final String CommandSelect = "SELECT * FROM venda";

	        try {
	            Connection conn = DataBaseConnection.OpenConnection("catalogo");
	            PreparedStatement stmt = conn.prepareStatement(CommandSelect);

	            ResultSet rs = stmt.executeQuery();

	            while (rs.next()) {
	                Venda venda = new Venda();
	                venda.setIdVenda(rs.getInt("idVenda"));
	                venda.setIdCliente(rs.getInt("idCliente"));
	                venda.setDataVenda(rs.getDate("dataVenda"));
	                lista.add(venda);
	            }

	        } catch (SQLException e) {
	            e.printStackTrace();
	        }

	        return lista;
	    }

	    public void excluirVenda(int idVenda) throws ClassNotFoundException {
	        final String CommandDelete = "DELETE FROM venda WHERE idVenda = ?";

	        try {
	            Connection conn = DataBaseConnection.OpenConnection("catalogo");
	            PreparedStatement stmt = conn.prepareStatement(CommandDelete);
	            stmt.setInt(1, idVenda);
	            stmt.executeUpdate();

	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }
}

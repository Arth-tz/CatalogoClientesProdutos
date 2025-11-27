package DAOs;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;

import model.DataBaseConnection;

public class DashboardDAO {
	public double getTotalVendas() throws ClassNotFoundException {
		final String query = "SELECT SUM(i.preco * i.quantidade) as total_vendas FROM item_venda i";
		double total =  0;
		
		try {
			Connection conn = DataBaseConnection.OpenConnection("catalogo");
			PreparedStatement stmt = conn.prepareStatement(query);
			ResultSet rs = stmt.executeQuery();
			
			if(rs.next()) {
				total = rs.getDouble("total_vendas");
			}
		} catch(SQLException e) {
			e.printStackTrace();
		}
		
		return total;
	}
	
	public int getQuantidadeVendas() throws ClassNotFoundException {
        final String query = "SELECT COUNT(*) as qtd_vendas FROM venda";
        int quantidade = 0;

        try {
            Connection conn = DataBaseConnection.OpenConnection("catalogo");
            PreparedStatement stmt = conn.prepareStatement(query);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                quantidade = rs.getInt("qtd_vendas");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return quantidade;
    }

    public double getTicketMedio() throws ClassNotFoundException {
        final String query = 
            "SELECT AVG(total) as ticket_medio FROM (" +
            "    SELECT SUM(i.preco * i.quantidade) as total " +
            "    FROM venda v " +
            "    JOIN item_venda i ON v.idVenda = i.idVenda " +
            "    GROUP BY v.idVenda" +
            ") as vendas";
        double ticketMedio = 0;

        try {
            Connection conn = DataBaseConnection.OpenConnection("catalogo");
            PreparedStatement stmt = conn.prepareStatement(query);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                ticketMedio = rs.getDouble("ticket_medio");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return ticketMedio;
    }

    public double getMaiorVenda() throws ClassNotFoundException {
        final String query = 
            "SELECT MAX(total) as maior_venda FROM (" +
            "    SELECT SUM(i.preco * i.quantidade) as total " +
            "    FROM venda v " +
            "    JOIN item_venda i ON v.idVenda = i.idVenda " +
            "    GROUP BY v.idVenda" +
            ") as vendas";
        double maiorVenda = 0;

        try {
            Connection conn = DataBaseConnection.OpenConnection("catalogo");
            PreparedStatement stmt = conn.prepareStatement(query);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                maiorVenda = rs.getDouble("maior_venda");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return maiorVenda;
    }

    public double getMenorVenda() throws ClassNotFoundException {
        final String query = 
            "SELECT MIN(total) as menor_venda FROM (" +
            "    SELECT SUM(i.preco * i.quantidade) as total " +
            "    FROM venda v " +
            "    JOIN item_venda i ON v.idVenda = i.idVenda " +
            "    GROUP BY v.idVenda" +
            ") as vendas";
        double menorVenda = 0;

        try {
            Connection conn = DataBaseConnection.OpenConnection("catalogo");
            PreparedStatement stmt = conn.prepareStatement(query);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                menorVenda = rs.getDouble("menor_venda");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return menorVenda;
    }

    public ArrayList<HashMap<String, Object>> getTopClientes() throws ClassNotFoundException {
        final String query = 
            "SELECT c.nome, SUM(i.preco * i.quantidade) as total_gasto " +
            "FROM clientes c " +
            "JOIN venda v ON c.codigo = v.idCliente " +
            "JOIN item_venda i ON v.idVenda = i.idVenda " +
            "GROUP BY c.codigo, c.nome " +
            "ORDER BY total_gasto DESC " +
            "LIMIT 5";
        
        ArrayList<HashMap<String, Object>> topClientes = new ArrayList<>();

        try {
            Connection conn = DataBaseConnection.OpenConnection("catalogo");
            PreparedStatement stmt = conn.prepareStatement(query);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                HashMap<String, Object> cliente = new HashMap<>();
                cliente.put("nome", rs.getString("nome"));
                cliente.put("total", rs.getDouble("total_gasto"));
                topClientes.add(cliente);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return topClientes;
    }

    public ArrayList<HashMap<String, Object>> getTopProdutos() throws ClassNotFoundException {
        final String query = 
            "SELECT p.nome, SUM(i.quantidade) as qtd_vendida " +
            "FROM produtos p " +
            "JOIN item_venda i ON p.codigo = i.idProduto " +
            "GROUP BY p.codigo, p.nome " +
            "ORDER BY qtd_vendida DESC " +
            "LIMIT 5";
        
        ArrayList<HashMap<String, Object>> topProdutos = new ArrayList<>();

        try {
            Connection conn = DataBaseConnection.OpenConnection("catalogo");
            PreparedStatement stmt = conn.prepareStatement(query);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                HashMap<String, Object> produto = new HashMap<>();
                produto.put("nome", rs.getString("nome"));
                produto.put("quantidade", rs.getInt("qtd_vendida"));
                topProdutos.add(produto);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return topProdutos;
    }

    public double getPrecoMedioProdutos() throws ClassNotFoundException {
        final String query = "SELECT AVG(preco) as preco_medio FROM produtos";
        double precoMedio = 0;

        try {
            Connection conn = DataBaseConnection.OpenConnection("catalogo");
            PreparedStatement stmt = conn.prepareStatement(query);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                precoMedio = rs.getDouble("preco_medio");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return precoMedio;
    }

    public int getTotalProdutos() throws ClassNotFoundException {
        final String query = "SELECT COUNT(*) as total FROM produtos";
        int total = 0;

        try {
            Connection conn = DataBaseConnection.OpenConnection("catalogo");
            PreparedStatement stmt = conn.prepareStatement(query);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                total = rs.getInt("total");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return total;
    }

    public int getTotalClientes() throws ClassNotFoundException {
        final String query = "SELECT COUNT(*) as total FROM clientes";
        int total = 0;

        try {
            Connection conn = DataBaseConnection.OpenConnection("catalogo");
            PreparedStatement stmt = conn.prepareStatement(query);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                total = rs.getInt("total");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return total;
    }
}


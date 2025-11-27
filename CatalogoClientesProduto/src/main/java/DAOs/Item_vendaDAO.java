package DAOs;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import model.DataBaseConnection;
import model.Item_venda;

public class Item_vendaDAO {
	
    public void inserirItem(Item_venda item) throws ClassNotFoundException {
        final String CommandInsert = "INSERT INTO item_venda (idVenda, idProduto, preco, quantidade) VALUES (?, ?, ?, ?)";

        try {
            Connection conn = DataBaseConnection.OpenConnection("catalogo");
            PreparedStatement stmt = conn.prepareStatement(CommandInsert);

            stmt.setInt(1, item.getIdVenda());
            stmt.setInt(2, item.getIdProduto());
            stmt.setDouble(3, item.getPreco());
            stmt.setInt(4, item.getQtd());

            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public ArrayList<Item_venda> listarItensPorVenda(int idVenda) throws ClassNotFoundException {
        ArrayList<Item_venda> lista = new ArrayList<>();
        final String CommandSelect = "SELECT * FROM item_venda WHERE idVenda = ?";

        try {
            Connection conn = DataBaseConnection.OpenConnection("catalogo");
            PreparedStatement stmt = conn.prepareStatement(CommandSelect);
            stmt.setInt(1, idVenda);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Item_venda item = new Item_venda();
                item.setIdVenda(rs.getInt("idVenda"));
                item.setIdProduto(rs.getInt("idProduto"));
                item.setPreco(rs.getDouble("preco"));
                item.setQtd(rs.getInt("quantidade"));

                lista.add(item);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    public void deletarItensPorVenda(int idVenda) throws ClassNotFoundException {
        final String CommandDelete = "DELETE FROM item_venda WHERE idVenda = ?";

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

package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;

import DAOs.VendaDAO;
import DAOs.ClienteDAO;
import DAOs.Item_vendaDAO;
import model.Venda;
import model.Cliente;
import model.Item_venda;

@WebServlet("/ListarVendasServlet")
public class ListarVendasServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        try {
            VendaDAO vendaDAO = new VendaDAO();
            ClienteDAO clienteDAO = new ClienteDAO();
            Item_vendaDAO itemDAO = new Item_vendaDAO();
            
            ArrayList<Venda> vendas = vendaDAO.listarTodas();
            
            for (Venda venda : vendas) {
                Cliente cliente = clienteDAO.SearchByCode(venda.getIdCliente());
                venda.setCliente(cliente);
                
                ArrayList<Item_venda> itens = itemDAO.listarItensPorVenda(venda.getIdVenda());
                venda.setItens(itens);
            }
            
            request.setAttribute("vendas", vendas);
            request.getRequestDispatcher("/pages/ListaVendas.jsp").forward(request, response);
            
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Erro ao listar vendas");
        }
    }
}
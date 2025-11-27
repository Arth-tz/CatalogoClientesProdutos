package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Cliente;
import model.Item_venda;
import model.Venda;

import java.io.BufferedReader;
import java.io.IOException;
import java.sql.Date;
import java.time.LocalDate;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

import DAOs.ClienteDAO;
import DAOs.Item_vendaDAO;
import DAOs.VendaDAO;

/**
 * Servlet implementation class AlteraVendaServlet
 */
@WebServlet("/AlteraVendaServlet")
public class AlteraVendaServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public AlteraVendaServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        try {
            int idVenda = Integer.parseInt(request.getParameter("idVenda"));
            
            VendaDAO vendaDAO = new VendaDAO();
            ClienteDAO clienteDAO = new ClienteDAO();
            Item_vendaDAO itemDAO = new Item_vendaDAO();
            
            Venda venda = vendaDAO.SearchById(idVenda);
            Cliente cliente = clienteDAO.SearchByCode(venda.getIdCliente());
            venda.setCliente(cliente);
            venda.setItens(itemDAO.listarItensPorVenda(idVenda));
            
            request.setAttribute("venda", venda);
            request.getRequestDispatcher("/pages/AlteraVenda.jsp").forward(request, response);
            
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Erro ao buscar venda");
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("application/json; charset=UTF-8");
        
        try {
            BufferedReader reader = request.getReader();
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                sb.append(line);
            }
            
            Gson gson = new Gson();
            JsonObject jsonObject = gson.fromJson(sb.toString(), JsonObject.class);
            
            int idVenda = jsonObject.get("idVenda").getAsInt();
            int idCliente = jsonObject.get("idCliente").getAsInt();
            JsonArray produtos = jsonObject.getAsJsonArray("produtos");
            
            Venda venda = new Venda();
            venda.setIdVenda(idVenda);
            venda.setIdCliente(idCliente);
            venda.setDataVenda(Date.valueOf(LocalDate.now()));
            
            Item_vendaDAO itemDAO = new Item_vendaDAO();
            itemDAO.deletarItensPorVenda(idVenda);
            
            for (int i = 0; i < produtos.size(); i++) {
                JsonObject prod = produtos.get(i).getAsJsonObject();
                
                Item_venda item = new Item_venda();
                item.setIdVenda(idVenda);
                item.setIdProduto(prod.get("idProduto").getAsInt());
                item.setPreco(prod.get("preco").getAsDouble());
                item.setQtd(prod.get("quantidade").getAsInt());
                
                itemDAO.inserirItem(item);
            }
            
            response.getWriter().write("{\"sucesso\": true, \"idVenda\": " + idVenda + "}");
            
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().write("{\"sucesso\": false, \"mensagem\": \"" + e.getMessage() + "\"}");
        }
    }

}

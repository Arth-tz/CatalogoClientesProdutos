package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;

import DAOs.ProdutoDAO;
import model.Produto;

@WebServlet("/ListaProdParaVendaServlet")
public class ListaProdParaVendaServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
    	 try {
             ProdutoDAO dao = new ProdutoDAO();
             ArrayList<Produto> produtos = dao.Listar(); 

             StringBuilder json = new StringBuilder();
             json.append("[");

             for (int i = 0; i < produtos.size(); i++) {
                 Produto p = produtos.get(i);

                 json.append("{")
                     .append("\"codigo\":").append(p.getCodigo()).append(",")
                     .append("\"nome\":\"").append(p.getNome()).append("\",")
                     .append("\"preco\":").append(p.getPreco())
                     .append("}");

                 if (i < produtos.size() - 1) {
                     json.append(",");
                 }
             }

             json.append("]");

             response.setContentType("application/json; charset=UTF-8");
             response.getWriter().write(json.toString());

         } catch (Exception e) {
             e.printStackTrace();
             response.sendError(500, "Erro ao buscar produtos.");
         }
     }
}
package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Produto;

import java.io.IOException;

import DAOs.ProdutoDAO;

/**
 * Servlet implementation class BuscarProdutoServlet
 */
@WebServlet("/BuscarProdutoServlet")
public class BuscarProdutoServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public BuscarProdutoServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int codigo = Integer.parseInt(request.getParameter("codigo"));

        ProdutoDAO produtoDAO = new ProdutoDAO();
        Produto produto= null;

        
        try {
			produto = produtoDAO.SearchByCode(codigo);
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
      

        response.setContentType("application/json; charset=UTF-8");

        if (produto == null) {
            response.getWriter().write("{\"erro\": true}");
            return;
        }

        String json = String.format(
            "{\"nome\":\"%s\", \"preco\":\"%s\"}",
            produto.getNome(), produto.getPreco()
        );

        response.getWriter().write(json);
    }
}

package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Produto;

import java.io.IOException;
import java.util.ArrayList;

import DAOs.ProdutoDAO;

/**
 * Servlet implementation class ListarProdutosServlet
 */
@WebServlet("/ListarProdutosServlet")
public class ListarProdutosServlet extends HttpServlet {
	
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ListarProdutosServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		ProdutoDAO produto = new ProdutoDAO();
	
		ArrayList<Produto> ListaProdutos = null;
		try {
			ListaProdutos = produto.Listar();
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		request.setAttribute("ListaProdutos", ListaProdutos);

        request.getRequestDispatcher("/pages/ListaProdutos.jsp").forward(request, response);
	
	}	
}

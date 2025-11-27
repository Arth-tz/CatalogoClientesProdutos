package controller;

import DAOs.ProdutoDAO;
import model.Produto;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

/**
 * Servlet implementation class AlteraProdutoServlet
 */
@WebServlet("/AlteraProdutoServlet")
public class AlteraProdutoServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public AlteraProdutoServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		 int codigo = Integer.parseInt(request.getParameter("codigo"));
		 
		 ProdutoDAO produtoDAO = new ProdutoDAO();
		 Produto produto = null;
		 
		 try {
			produto = produtoDAO.SearchByCode(codigo);
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		 
		 request.setAttribute("produto", produto);
		 request.getRequestDispatcher("/pages/AlteraProduto.jsp").forward(request, response);
	}
}

package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import DAOs.ProdutoDAO;

/**
 * Servlet implementation class ExcluirProdutoServlet
 */
@WebServlet("/ExcluirProdutoServlet")
public class ExcluirProdutoServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ExcluirProdutoServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		ProdutoDAO produtoDAO = new ProdutoDAO();
		final int codigo = Integer.parseInt(request.getParameter("codigo"));
		int sucess = 1;
		
		try {
		    boolean ok = produtoDAO.DeleteDBbyCode(codigo);

		} catch (Exception e) {
		    request.setAttribute("erro", e.getMessage());
		    sucess = 0;
		}
		response.sendRedirect(request.getContextPath() + "/ListarProdutosServlet?sucesso="+sucess);
		
	}


}

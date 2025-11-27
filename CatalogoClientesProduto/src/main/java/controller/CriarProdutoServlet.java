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
 * Servlet implementation class CriarProdutoServlet
 */
@WebServlet("/CriarProdutoServlet")
public class CriarProdutoServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
    /**
     * @see HttpServlet#HttpServlet()
     */
    public CriarProdutoServlet() {
        super();
        // TODO Auto-generated constructor stub
    }
    
	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {		
		// TODO Auto-generated method stub		
		ProdutoDAO produtoDAO = new ProdutoDAO();
		Produto produto = new Produto();
				
		produto.setNome(request.getParameter("Nome"));
		produto.setPreco(Double.parseDouble(request.getParameter("Preco")));
	
		try {
			produtoDAO.InserirDB(produto);
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		response.sendRedirect(request.getContextPath() + "/ListarProdutosServlet?from=FormCriaProduto");
	}

}

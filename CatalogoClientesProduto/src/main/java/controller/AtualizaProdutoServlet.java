package controller;

import model.Produto;
import DAOs.ProdutoDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

/**
 * Servlet implementation class AtualizaProdutoServlet
 */
@WebServlet("/AtualizaProdutoServlet")
public class AtualizaProdutoServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    
    /**
     * @see HttpServlet#HttpServlet()
     */
    public AtualizaProdutoServlet() {
        super();
        // TODO Auto-generated constructor stub
    }
    
    /**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		ProdutoDAO produtoDAO = new ProdutoDAO();
		int codigo = Integer.parseInt(request.getParameter("codigo"));
		
		String nome = request.getParameter("nome");
		String precoStr = request.getParameter("preco");

		String origNome = request.getParameter("origNome");
		String origPrecoStr = request.getParameter("origPreco");

		if (nome == null || nome.trim().isEmpty()) {
		    nome = origNome;
		}

		double preco;

		if (precoStr == null || precoStr.trim().isEmpty()) {
		    preco = Double.parseDouble(origPrecoStr);
		} else {
		    preco = Double.parseDouble(precoStr);
		}
		
        Produto produto = new Produto(codigo, nome, preco);
        try {
			produtoDAO.UpdateDB(produto);
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
        
        response.sendRedirect(request.getContextPath() + "/ListarProdutosServlet?from=AlteraProduto");

    }

}

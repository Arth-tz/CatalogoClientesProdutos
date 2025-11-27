package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import DAOs.VendaDAO;

/**
 * Servlet implementation class ExcluirVendaServlet
 */
@WebServlet("/ExcluirVendaServlet")
public class ExcluirVendaServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ExcluirVendaServlet() {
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
            vendaDAO.excluirVenda(idVenda);
            
            response.sendRedirect("ListarVendasServlet");
            
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Erro ao excluir venda");
        } 
    }
}



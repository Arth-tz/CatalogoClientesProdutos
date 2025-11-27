package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;

import DAOs.DashboardDAO;

/**
 * Servlet implementation class DashboardServlet
 */
@WebServlet("/DashboardServlet")
public class DashboardServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public DashboardServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		try {
            DashboardDAO dao = new DashboardDAO();
            
            double totalVendas = dao.getTotalVendas();
            int qtdVendas = dao.getQuantidadeVendas();
            double ticketMedio = dao.getTicketMedio();
            double maiorVenda = dao.getMaiorVenda();
            double menorVenda = dao.getMenorVenda();
            
            ArrayList<HashMap<String, Object>> topClientes = dao.getTopClientes();
            ArrayList<HashMap<String, Object>> topProdutos = dao.getTopProdutos();
            
            double precoMedioProdutos = dao.getPrecoMedioProdutos();
            int totalProdutos = dao.getTotalProdutos();
            int totalClientes = dao.getTotalClientes();
            
            request.setAttribute("totalVendas", totalVendas);
            request.setAttribute("qtdVendas", qtdVendas);
            request.setAttribute("ticketMedio", ticketMedio);
            request.setAttribute("maiorVenda", maiorVenda);
            request.setAttribute("menorVenda", menorVenda);
            request.setAttribute("topClientes", topClientes);
            request.setAttribute("topProdutos", topProdutos);
            request.setAttribute("precoMedioProdutos", precoMedioProdutos);
            request.setAttribute("totalProdutos", totalProdutos);
            request.setAttribute("totalClientes", totalClientes);
            
            request.getRequestDispatcher("/pages/Dashboard.jsp").forward(request, response);
            
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Erro ao carregar dashboard");
        }
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}

package controller;

import model.Cliente;
import DAOs.ClienteDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet implementation class AlteraUsuarioServlet
 */
@WebServlet("/AlteraUsuarioServlet")
public class AlteraUsuarioServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public AlteraUsuarioServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		 int codigo = Integer.parseInt(request.getParameter("codigo"));
		 
		 ClienteDAO clienteDAO = new ClienteDAO();
		 Cliente cliente = null;
		 
		 try {
			cliente = clienteDAO.SearchByCode(codigo);
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		 
		 request.setAttribute("cliente", cliente);
		 request.getRequestDispatcher("/pages/AlteraCliente.jsp").forward(request, response);
	}
}

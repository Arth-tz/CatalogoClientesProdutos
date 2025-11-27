package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import DAOs.ClienteDAO;
/**
 * Servlet implementation class ExcluirUsuarioServlet
 */
@WebServlet("/ExcluirUsuarioServlet")
public class ExcluirUsuarioServlet extends HttpServlet {
	
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ExcluirUsuarioServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		ClienteDAO clienteDAO = new ClienteDAO();
		final int codigo = Integer.parseInt(request.getParameter("codigo")); 
		int sucess = 1;
		
        try {
		    boolean ok = clienteDAO.DeleteDBbyCode(codigo);

		} catch (Exception e) {
		    request.setAttribute("erro", e.getMessage());
		    sucess = 0;
		}
        response.sendRedirect(request.getContextPath() + "/ListarUsuariosServlet?sucesso="+sucess);
	}

}

package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import model.Cliente;
import DAOs.ClienteDAO;
/**
 * Servlet implementation class CriarUsuario
 */
@WebServlet("/CriarUsuarioServlet")
public class CriarUsuarioServlet extends HttpServlet {
	
	
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public CriarUsuarioServlet() {
        super();
        // TODO Auto-generated constructor stub
    }
    
	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {		
		// TODO Auto-generated method stub		
		ClienteDAO clienteDAO = new ClienteDAO();
		Cliente cliente = new Cliente();
				
		cliente.setNome(request.getParameter("Nome"));
		cliente.setCPF(request.getParameter("CPF"));
		cliente.setRG(request.getParameter("RG"));
		cliente.setEmail(request.getParameter("Email"));
	
		try {
			clienteDAO.InserirDB(cliente);
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		response.sendRedirect(request.getContextPath() + "/ListarUsuariosServlet");
	}

}

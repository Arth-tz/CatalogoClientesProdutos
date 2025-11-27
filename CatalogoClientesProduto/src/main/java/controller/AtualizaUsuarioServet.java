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
 * Servlet implementation class AtualizaUsuarioServet
 */
@WebServlet("/AtualizaUsuarioServet")
public class AtualizaUsuarioServet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	ClienteDAO clienteDAO = new ClienteDAO();
    /**
     * @see HttpServlet#HttpServlet()
     */
    public AtualizaUsuarioServet() {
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
		int codigo = Integer.parseInt(request.getParameter("codigo"));
			
        String nome = request.getParameter("nome");
        String cpf = request.getParameter("CPF");
        String rg = request.getParameter("RG");
        String email = request.getParameter("email");

        String origNome = request.getParameter("origNome");
        String origCpf = request.getParameter("origCpf");
        String origRg = request.getParameter("origRg");
        String origEmail = request.getParameter("origEmail");

        if (nome == null || nome.trim().isEmpty()) {
            nome = origNome;
        }
        if (cpf == null || cpf.trim().isEmpty()) {
            cpf = origCpf;
        }
        if (rg == null || rg.trim().isEmpty()) {
            rg = origRg;
        }
        if (email == null || email.trim().isEmpty()) {
            email = origEmail;
        }

        Cliente cliente = new Cliente(codigo, nome, cpf, rg, email);

        try {
			clienteDAO.UpdateDB(cliente);
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
        
        response.sendRedirect(request.getContextPath() + "/ListarUsuariosServlet?from=AlteraCliente");
    }
}

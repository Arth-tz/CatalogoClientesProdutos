package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Cliente;

import java.io.IOException;

import DAOs.ClienteDAO;

/**
 * Servlet implementation class BuscarClienteServlet
 */
@WebServlet("/BuscarClienteServlet")
public class BuscarClienteServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public BuscarClienteServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int codigo = Integer.parseInt(request.getParameter("codigo"));

        ClienteDAO clienteDAO = new ClienteDAO();
        Cliente cliente = null;

        
        try {
			cliente = clienteDAO.SearchByCode(codigo);
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
      

        response.setContentType("application/json; charset=UTF-8");

        if (cliente == null) {
            response.getWriter().write("{\"erro\": true}");
            return;
        }

        String json = String.format(
            "{\"nome\":\"%s\", \"email\":\"%s\", \"cpf\":\"%s\", \"rg\":\"%s\"}",
            cliente.getNome(), cliente.getEmail(), cliente.getCPF(), cliente.getRG()
        );

        response.getWriter().write(json);
    }

}

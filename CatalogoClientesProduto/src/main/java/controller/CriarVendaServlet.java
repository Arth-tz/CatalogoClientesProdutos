package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.BufferedReader;
import java.io.IOException;
import java.sql.Date;
import java.time.LocalDate;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

import DAOs.VendaDAO;
import DAOs.Item_vendaDAO;
import model.Venda;
import model.Item_venda;

@WebServlet("/CriarVendaServlet")
public class CriarVendaServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("application/json; charset=UTF-8");
        
        try {
            BufferedReader reader = request.getReader();
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                sb.append(line);
            }
            
            String jsonRecebido = sb.toString();
            
            Gson gson = new Gson();
            JsonObject jsonObject = gson.fromJson(jsonRecebido, JsonObject.class);
            
            int idCliente = jsonObject.get("idCliente").getAsInt();
            JsonArray produtos = jsonObject.getAsJsonArray("produtos");
            
            Venda venda = new Venda();
            venda.setIdCliente(idCliente);
            venda.setDataVenda(Date.valueOf(LocalDate.now()));
            
            VendaDAO vendaDAO = new VendaDAO();
            int idVenda = vendaDAO.inserirVendaDB(venda);
            
            if (idVenda == -1) {
                response.getWriter().write("{\"sucesso\": false, \"mensagem\": \"Erro ao criar venda\"}");
                return;
            }
            Item_vendaDAO itemDAO = new Item_vendaDAO();
            for (int i = 0; i < produtos.size(); i++) {
                JsonObject prod = produtos.get(i).getAsJsonObject();
                
                Item_venda item = new Item_venda();
                item.setIdVenda(idVenda);
                item.setIdProduto(prod.get("idProduto").getAsInt());
                item.setPreco(prod.get("preco").getAsDouble());
                item.setQtd(prod.get("quantidade").getAsInt());
                
                itemDAO.inserirItem(item);
            }
            response.getWriter().write("{\"sucesso\": true, \"idVenda\": " + idVenda + "}");
            
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().write("{\"sucesso\": false, \"mensagem\": \"" + e.getMessage() + "\"}");
        }
    }
}
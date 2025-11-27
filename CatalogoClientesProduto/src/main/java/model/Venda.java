package model;

import java.sql.Date;
import java.util.ArrayList;

public class Venda {
	
	private int idVenda;
	private int idCliente;
	private Date dataVenda;
	
	private Cliente cliente;
	private ArrayList<Item_venda> itens;
	
	public Venda()
	{
		itens = new ArrayList<>();
	}
	
	public Venda(int idVenda, int idCliente, Date dataVenda)
	{
		this.idVenda = idVenda;
		this.idCliente = idCliente;
		this.dataVenda = dataVenda;
		this.itens = new ArrayList<>();
	}
	
	public void setIdVenda(int idVenda){this.idVenda = idVenda;}
	public void setIdCliente(int idCliente){this.idCliente = idCliente;}
	public void setDataVenda(Date dataVenda){this.dataVenda = dataVenda;}
	public void setItens(ArrayList<Item_venda> itens) {this.itens = itens;}
	public void setCliente(Cliente cliente) { this.cliente = cliente; }

	public int getIdVenda(){return idVenda;}
	public int getIdCliente(){return idCliente;}
	public Date getDataVenda(){return dataVenda;}
	public ArrayList<Item_venda> getItens(){return itens;}
	public Cliente getCliente() { return cliente; }
}

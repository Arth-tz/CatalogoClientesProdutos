package model;

public class Item_venda {
	private int idVenda;
    private int idProduto;
    private double preco;
    private int quantidade;

    private Produto produto;

    public Item_venda() {}

    public Item_venda(int idVenda, int idProduto, double preco, int quantidade) {
        this.idVenda = idVenda;
        this.idProduto = idProduto;
        this.preco = preco;
        this.quantidade = quantidade;
    }
    
    //setters
    public void setIdVenda(int idVenda){this.idVenda = idVenda;}
	public void setIdProduto(int idProduto){this.idProduto = idProduto;}
	public void setPreco(double preco){this.preco = preco;}
	public void setQtd(int quantidade) {this.quantidade = quantidade;}
	public void setProd(Produto produto) {this.produto = produto;}
	
	//getters
	public int getIdVenda(){return idVenda;}
	public int getIdProduto(){return idProduto;}
	public double getPreco(){return preco;}
	public int getQtd(){return quantidade;}
	public Produto getProd() {return produto;}
}


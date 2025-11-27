package model;

public class Cliente {
	
	private int codigo;
	private String nome, CPF, RG, email;
	
	public Cliente() {}
	
	public Cliente(int codigo, String nome, String CPF, String RG, String email)
	{
		this.codigo = codigo;
		this.nome  = nome;
		this.CPF   = CPF;
		this.RG    = RG;
		this.email = email;
	}
	
	public int getCodigo() {return codigo;}
	
	public String getNome() {return nome;}
	
	public String getCPF() {return CPF;}
	
	public String getRG() {return RG;}
	
	public String getEmail() {return email;}
	
	public void setCodigo(int codigo) {this.codigo = codigo;}
	
	public void setNome(String nome) {this.nome = nome;}
	
	public void setCPF(String CPF) {this.CPF = CPF;}
	
	public void setRG(String RG) {this.RG = RG;}
	
	public void setEmail(String email) {this.email = email;}
	
	
}

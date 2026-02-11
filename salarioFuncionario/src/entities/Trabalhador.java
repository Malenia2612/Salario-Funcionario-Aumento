package entities;

public class Trabalhador {

	private int iD;
	private String nome;
	private double salario;
	
	public Trabalhador( int iD, String nome, double salario) {		
		this.iD = iD;
		this.nome = nome;
		this.salario = salario;
	}
	public int getiD() {
		return iD;
	}
	public void setiD(int iD) {
		this.iD = iD;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public double getSalario() {
		return salario;
	}
	public void setSalario(double salario) {
		this.salario = salario;
	}
	
	@Override
	public String toString() {
		return "Trabalhador [id= " + iD + ", Nome= " + nome + ", Salario= " + String.format("%.2f",salario) + "]";
	}
	
	
	
	
	
}

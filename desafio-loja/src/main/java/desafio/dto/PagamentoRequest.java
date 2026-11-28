package desafio.dto;

public class PagamentoRequest {
	
	private Long idProduto;
	private String nome;
	private String email;
	private String metodo;
	
	public void setMetodo(String metodo) {
		this.metodo = metodo;
	}
	public String getMetodo() {
		return metodo;
	}
	public Long getIdProduto() {
		return idProduto;
	}
	public void setIdProduto(Long idProduto) {
		this.idProduto = idProduto;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	@Override
	public String toString() {
		return "PagamentoRequest [idProduto=" + idProduto + ", nome=" + nome + ", email=" + email + ", metodo=" + metodo
				+ "]";
	}
	
	

}

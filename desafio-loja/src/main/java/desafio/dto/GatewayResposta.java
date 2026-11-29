package desafio.dto;

public class GatewayResposta {
	private String idTransacao;
	private String status;
	private String mensagem;
	public String getIdTransacao() {
		return idTransacao;
	}
	public void setIdTransacao(String idTransacao) {
		this.idTransacao = idTransacao;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getMensagem() {
		return mensagem;
	}
	public void setMensagem(String mensagem) {
		this.mensagem = mensagem;
	}
	public GatewayResposta(String idTransacao, String status, String mensagem) {
		super();
		this.idTransacao = idTransacao;
		this.status = status;
		this.mensagem = mensagem;
	}
	public GatewayResposta() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "GatewayResposta [idTransacao=" + idTransacao + ", status=" + status + ", mensagem=" + mensagem + "]";
	}
	
	

}

package desafio.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.PrePersist;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

@Entity
@Table(name = "pagamento")
@SequenceGenerator(name = "seq_pagamento", sequenceName = "seq_pagamento", initialValue = 1, allocationSize = 1)
public class Pagamento implements Serializable {

	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_pagamento")
	private Long id;

	private String nomeCliente;
	private String emailCliente;
	private BigDecimal valor;
	private String metodo;
	private String status;
	private String idGateware;
	private String mensagem;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "produto_id", nullable = false)
	private Produto produto;

	

	private LocalDateTime dataCriacao;

	@PrePersist
	public void prePersist() {
		dataCriacao = LocalDateTime.now();
	}
	

	public String getIdGateware() {
		return idGateware;
	}


	public void setIdGateware(String idGateware) {
		this.idGateware = idGateware;
	}


	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNomeCliente() {
		return nomeCliente;
	}

	public void setNomeCliente(String nomeCliente) {
		this.nomeCliente = nomeCliente;
	}

	public String getEmailCliente() {
		return emailCliente;
	}

	public void setEmailCliente(String emailCliente) {
		this.emailCliente = emailCliente;
	}

	public BigDecimal getValor() {
		return valor;
	}

	public void setValor(BigDecimal valor) {
		this.valor = valor;
	}

	public String getMetodo() {
		return metodo;
	}

	public void setMetodo(String metodo) {
		this.metodo = metodo;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Produto getProduto() {
		return produto;
	}

	public void setProduto(Produto produto) {
		this.produto = produto;
	}

	

	public LocalDateTime getDataCriacao() {
		return dataCriacao;
	}

	public void setDataCriacao(LocalDateTime dataCriacao) {
		this.dataCriacao = dataCriacao;
	}
	

	public String getMensagem() {
		return mensagem;
	}


	public void setMensagem(String mensagem) {
		this.mensagem = mensagem;
	}


	@Override
	public String toString() {
		return "Pagamento [id=" + id + ", nomeCliente=" + nomeCliente + ", emailCliente=" + emailCliente + ", valor="
				+ valor + ", metodo=" + metodo + ", status=" + status + ", idGateware=" + idGateware + ", mensagem="
				+ mensagem + ", produto=" + produto + ", dataCriacao=" + dataCriacao + "]";
	}


	


	

	
	

}

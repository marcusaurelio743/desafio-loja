package desafio.gateway;

import java.util.UUID;
import java.util.logging.Logger;

import org.springframework.stereotype.Service;

import desafio.dto.GatewayResposta;
import desafio.model.Pagamento;
@Service
public class GatewayPagamentoSimulado {
	 private Logger logger = Logger.getLogger(GatewayPagamentoSimulado.class.getName());
	 
	 public GatewayResposta processarPagamento(Pagamento pagamento) {
		 logger.info("simulando o pagamento");
		 
		 String idTransacao = UUID.randomUUID().toString();
		 
		 String status = "APROVADO";
		 String mensagem= "Pagamento Aprovado no Ambiente simulado!!";
		 
		 logger.info("id da operacao: "+idTransacao);
		 logger.info("Status: "+status);
		 
		 return new GatewayResposta(idTransacao, status, mensagem);
	 }

}

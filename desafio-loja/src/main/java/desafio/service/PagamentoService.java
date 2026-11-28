package desafio.service;

import java.util.logging.Logger;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import desafio.dto.PagamentoRequest;
import desafio.model.Pagamento;
import desafio.model.Produto;
import desafio.repository.PagamentoRepository;
import desafio.repository.ProdutoRepository;

@Service
public class PagamentoService {
	@Autowired
    private ProdutoRepository produtoRepository;
	@Autowired
	private PagamentoRepository pagamentoRepository;

    private Logger logger =
            Logger.getLogger(PagamentoService.class.getName());
    
    public Produto buscarProdutoParaCompra(Long produtoId) {

        logger.info("Buscando produto para compra: " + produtoId);

        return produtoRepository.findById(produtoId)
                .orElseThrow(() ->
                    new RuntimeException("Produto não encontrado")
                );
    }
    
    public Pagamento criarPagamento(PagamentoRequest pagamentoRequest) {
    	
    	Produto produto = buscarProdutoParaCompra(pagamentoRequest.getIdProduto());
    	
    	Pagamento pagamento = new Pagamento();
    	pagamento.setEmailCliente(pagamentoRequest.getEmail());
    	pagamento.setNomeCliente(pagamentoRequest.getNome());
    	pagamento.setProduto(produto);
    	pagamento.setMetodo(pagamentoRequest.getMetodo());
    	pagamento.setValor(produto.getPreco());
    	
    	//status inicial
    	pagamento.setStatus("PENDENTE");
    	
    	//salva no banco de dados
    	logger.info("salvando o pagamento: "+pagamento);
    	return pagamentoRepository.save(pagamento);
    }

}

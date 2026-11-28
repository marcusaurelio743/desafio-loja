package desafio.Controller;

import java.util.logging.Logger;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import desafio.dto.PagamentoRequest;
import desafio.model.Pagamento;
import desafio.model.Produto;
import desafio.service.PagamentoService;

@RestController
@RequestMapping("/pagamento")
@CrossOrigin(origins = "*")
public class PagamentoController {
	
	 @Autowired
	    private PagamentoService pagamentoService;
	 private Logger logger =
	            Logger.getLogger(PagamentoController.class.getName());

	    @GetMapping("/produto/{id}")
	    public ResponseEntity<Produto> buscarProduto(
	            @PathVariable Long id) {

	        Produto produto =
	                pagamentoService.buscarProdutoParaCompra(id);

	        return ResponseEntity.ok().body(produto);
	    }
	    
	    @PostMapping
	    public ResponseEntity<Pagamento> criarPagamento(@RequestBody PagamentoRequest pagamento){
	    	logger.info("pagamento sendo salvo: "+pagamento);
	    	Pagamento pagamentoCriado = pagamentoService.criarPagamento(pagamento);
	    	return ResponseEntity.status(HttpStatus.CREATED).body(pagamentoCriado);
	    }
	    

}

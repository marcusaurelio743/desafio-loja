package desafio.Controller;

import java.util.List;
import java.util.logging.Logger;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import desafio.model.Produto;
import desafio.service.ProdutoService;

@RestController
@RequestMapping("/produto")
@CrossOrigin(origins = "*")
public class ProdutoController {
	@Autowired
	private ProdutoService produtoService;
	
	private Logger logger = Logger.getLogger(ProdutoController.class.getName());
	
	@GetMapping
	public ResponseEntity<List<Produto>> buscartodos(){
		logger.info("chamando o produtoService");
		List<Produto> produtos = produtoService.listarProdutos();
		
		return ResponseEntity.ok().body(produtos);	
	}

}

package desafio.service;

import java.util.List;
import java.util.logging.Logger;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import desafio.model.Produto;
import desafio.repository.ProdutoRepository;

@Service
public class ProdutoService {
	@Autowired
	private ProdutoRepository produtoRepository;
	private Logger logger = Logger.getLogger(ProdutoService.class.getName());
	
	public List<Produto> listarProdutos(){
		logger.info("buscando os produtos");
		return produtoRepository.findAll();
	}
}

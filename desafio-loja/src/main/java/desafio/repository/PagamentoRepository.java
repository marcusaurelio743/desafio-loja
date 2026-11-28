package desafio.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import desafio.model.Pagamento;

public interface PagamentoRepository extends JpaRepository<Pagamento, Long> {

}

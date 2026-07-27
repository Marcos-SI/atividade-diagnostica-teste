package br.ufac.adt_api.produto;

import java.util.List;
import java.time.LocalDate;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {

    List<Produto> findByQuantidadeEstoqueLessThanEqual(Integer quantidade);

    List<Produto> findByDataValidadeBetween(LocalDate dataInicial, LocalDate dataFinal);

    @Query("""
            SELECT p FROM Produto p
            WHERE :termoBusca IS NULL
            OR p.nome LIKE %:termoBusca%
     
            """)
    List<Produto> consultar(String termoBusca);
}

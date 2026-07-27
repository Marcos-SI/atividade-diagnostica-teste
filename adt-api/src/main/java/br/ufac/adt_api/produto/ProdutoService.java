package br.ufac.adt_api.produto;


import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class ProdutoService {

    private static final int LIMITE_ESTOQUE_CRITICO = 20;
    private static final int DIAS_PARA_PROXIMO_VENCIMENTO = 30;

    private final ProdutoRepository repo;

    public ProdutoService(ProdutoRepository repo) {
        this.repo = repo;
    }

    public List<Produto> consultar(String termoBusca) {
        if (termoBusca == null || termoBusca.isEmpty()) {
            return repo.findAll();
        }
        return repo.consultar(termoBusca);
    }

    public List<Produto> consultarEstoqueCritico() {
        return repo.findByQuantidadeEstoqueLessThanEqual(LIMITE_ESTOQUE_CRITICO);
    }

    public boolean isEstoqueCritico(Produto produto) {
        return produto != null
                && produto.getQuantidadeEstoque() != null
                && produto.getQuantidadeEstoque() <= LIMITE_ESTOQUE_CRITICO;
    }

    public List<Produto> consultarProximosDoVencimento() {
        LocalDate hoje = LocalDate.now();
        return repo.findByDataValidadeBetween(
                hoje,
                hoje.plusDays(DIAS_PARA_PROXIMO_VENCIMENTO));
    }

    public Produto consultar(Long id) {
        if (id == null) {
            return null;
        }
        return repo.findById(id).orElse(null);
    }
    public Produto salvar(Produto objeto) {
        if (objeto == null) {
            throw new IllegalArgumentException("O produto não pode ser nulo.");
        }

        validar(objeto);
        return repo.save(objeto);
    }

    private void validar(Produto produto) {
        if (produto.getNome() == null || produto.getNome().isBlank()) {
            throw new IllegalArgumentException("O nome do produto não pode ser nulo ou vazio.");
        }

        if (produto.getQuantidadeEstoque() == null || produto.getQuantidadeEstoque() < 0) {
            throw new IllegalArgumentException("A quantidade em estoque deve ser igual ou superior a zero.");
        }

        if (produto.getDataValidade() == null || produto.getDataValidade().isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("A data de validade não pode estar no passado.");
        }
    }

    public void remover(Long id) {
        if (id == null) {
            return;
        }
        repo.deleteById(id);
    }
}

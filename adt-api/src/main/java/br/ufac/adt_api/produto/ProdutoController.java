package br.ufac.adt_api.produto;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping({"/produtos", "/api/produtos"})
public class ProdutoController {
    private final ProdutoService servico;

    public ProdutoController(ProdutoService servico) {
        this.servico = servico;
    }

    @GetMapping("/consultar")
    public ResponseEntity<List<Produto>> consultar(@RequestParam(required = false) String termoBusca) {
        var registros = servico.consultar(termoBusca);
        return ResponseEntity.status(HttpStatus.OK).body(registros);
    }

    @GetMapping("/estoque-critico")
    public ResponseEntity<List<Produto>> consultarEstoqueCritico() {
        var registros = servico.consultarEstoqueCritico();
        return ResponseEntity.status(HttpStatus.OK).body(registros);
    }

    @GetMapping("/proximos-do-vencimento")
    public ResponseEntity<List<Produto>> consultarProximosDoVencimento() {
        var registros = servico.consultarProximosDoVencimento();
        return ResponseEntity.status(HttpStatus.OK).body(registros);
    }

    @GetMapping("/consultar/{id}")
    public ResponseEntity<Produto> consultar(@PathVariable Long id) {
        var registro = servico.consultar(id);
        if (registro == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.status(HttpStatus.OK).body(registro);
    }

    @PostMapping({"", "/inserir"})
    public ResponseEntity<Produto> inserir(@RequestBody Produto objeto) {
        var registro = servico.salvar(objeto);
        return ResponseEntity.status(HttpStatus.CREATED).body(registro);
    }

    @PutMapping("/atualizar")
    public ResponseEntity<Void> atualizar(@RequestBody Produto objeto) {
        servico.salvar(objeto);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @DeleteMapping("/remover/{id}")
    public ResponseEntity<Void> remover(@PathVariable Long id) {
        servico.remover(id);
        return ResponseEntity.status(HttpStatus.OK).build();
    }
}

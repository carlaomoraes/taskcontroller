package br.com.taskcontroller.Service;

import br.com.taskcontroller.Modelo.Permissao;
import br.com.taskcontroller.Record.Permissao.PermissaoComboDTO;
import br.com.taskcontroller.Record.Permissao.PermissaoListagemDTO;
import br.com.taskcontroller.Record.Permissao.PermissaoPapelDTO;
import br.com.taskcontroller.Respository.PermissaoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Service
public class PermissaoService {

    @Autowired
    private PermissaoRepository repository;

    public Permissao salvar(Permissao Permissao) {
         return repository.save(Permissao);
    }

    public List<PermissaoListagemDTO> listar() {

        return repository.listarPermissao();
    }

    public Permissao atualizar(Permissao Permissao) {

        return repository.save(Permissao);
    }

    public void excluir(Long idPermissao) {
        repository.deleteById(idPermissao);
    }

    public Permissao buscarPorId(Long idPermissao) {
        return repository.findById(idPermissao).orElseThrow(() -> new RuntimeException("Permissao não encontrado"));
    }
    public List<PermissaoComboDTO> mostrarComboPermissao() {

        return repository.mostrarComboPermissao();
    }
    public List<PermissaoPapelDTO> mostrarPermissaoPapel(Long idPapel) {

        return repository.mostrarPermissaoPapel(idPapel);
    }

}
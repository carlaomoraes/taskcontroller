package br.com.taskcontroller.Service;

import br.com.taskcontroller.Respository.PerfilRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PerfilService {

    @Autowired
    private PerfilRepository repository;

    public PerfilAcesso salvar(PerfilAcesso PerfilAcesso) {
         return repository.save(PerfilAcesso);
    }

    public List<PerfilAcesso> listar() {

        return repository.findAll();
    }

    public PerfilAcesso atualizar(PerfilAcesso PerfilAcesso) {

        return repository.save(PerfilAcesso);
    }

    public void excluir(Long idPerfilAcesso) {
        repository.deleteById(idPerfilAcesso);
    }

    public PerfilAcesso buscarPorId(Long idPerfilAcesso) {
        return repository.findById(idPerfilAcesso).orElseThrow(() -> new RuntimeException("PerfilAcesso não encontrado"));
    }

}
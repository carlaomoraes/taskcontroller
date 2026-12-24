package br.com.taskcontroller.Service;

import br.com.taskcontroller.Modelo.PerfilAcesso;
import br.com.taskcontroller.Record.Perfil.PerfilComboDTO;
import br.com.taskcontroller.Record.Perfil.PerfilListagemDTO;
import br.com.taskcontroller.Respository.PerfilAcessoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PerfilAcessoService {

    @Autowired
    private PerfilAcessoRepository repository;

    public PerfilAcesso salvar(PerfilAcesso Perfil) {
         return repository.save(Perfil);
    }

    public List<PerfilAcesso> listar() {

        return repository.findAll();
    }

    public PerfilAcesso atualizar(PerfilAcesso perfilAcesso) {

        return repository.save(perfilAcesso);
    }

    public void excluir(Long idPerfil) {
        repository.deleteById(idPerfil);
    }

    public PerfilAcesso buscarPorId(Long idPerfil) {
        return repository.findById(idPerfil).orElseThrow(() -> new RuntimeException("Perfil não encontrado"));
    }

    public List<PerfilComboDTO> montaComboPerfil() {
        return repository.montaComboPerfil();
    }

    public PerfilListagemDTO buscaPorIDDTO(Long idPerfil) {
        return repository.buscaPorIDDTO(idPerfil);
    }
}
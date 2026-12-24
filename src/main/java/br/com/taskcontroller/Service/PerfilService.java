package br.com.taskcontroller.Service;

import br.com.taskcontroller.Modelo.Perfil;
import br.com.taskcontroller.Record.Perfil.PerfilComboDTO;
import br.com.taskcontroller.Record.Perfil.PerfilListagemDTO;
import br.com.taskcontroller.Respository.PerfilRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PerfilService {

    @Autowired
    private PerfilRepository repository;

    public Perfil salvar(Perfil Perfil) {
         return repository.save(Perfil);
    }

    public List<Perfil> listar() {

        return repository.findAll();
    }

    public Perfil atualizar(Perfil Perfil) {

        return repository.save(Perfil);
    }

    public void excluir(Long idPerfil) {
        repository.deleteById(idPerfil);
    }

    public Perfil buscarPorId(Long idPerfil) {
        return repository.findById(idPerfil).orElseThrow(() -> new RuntimeException("Perfil não encontrado"));
    }
    public List<PerfilComboDTO> mostrarComboPerfil() {
        return repository.mostrarComboPerfil();
    }
}
package br.com.taskcontroller.Service;

import br.com.taskcontroller.Modelo.StatusTransicao;
import br.com.taskcontroller.Modelo.StatusTransicaoPapel;
import br.com.taskcontroller.Respository.StatusTransicaoPapelRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StatusTransicaoPapelService {

    private final StatusTransicaoPapelRepository repository;

    public StatusTransicaoPapelService(
            StatusTransicaoPapelRepository repository) {
        this.repository = repository;
    }

    public List<StatusTransicaoPapel> listarPapeis(
            Long idTransicao) {

        return repository.listarPapeis(idTransicao);
    }

    public boolean possuiPermissao(
            StatusTransicao transicao, Long idPapel) {

        if (!transicao.isRestringir_papel()) {
            return true;
        }

        if (idPapel == null) {
            return false;
        }

        return repository.possuiPermissao(
                transicao.getIdtransicao(),
                idPapel
        );
    }
}

package br.com.taskcontroller.Service;


import br.com.taskcontroller.Excecoes.BusinessRuleException;
import br.com.taskcontroller.Excecoes.ResourceNotFoundException;
import br.com.taskcontroller.Modelo.Papel;
import br.com.taskcontroller.Modelo.StatusEntidades;
import br.com.taskcontroller.Modelo.StatusTransicao;
import br.com.taskcontroller.Modelo.StatusTransicaoPapel;
import br.com.taskcontroller.Record.Status.StatusTransicaoListagemDTO;
import br.com.taskcontroller.Respository.PapelRepository;
import br.com.taskcontroller.Respository.StatusEntidadesRepository;
import br.com.taskcontroller.Respository.StatusTransicaoPapelRepository;
import br.com.taskcontroller.Respository.StatusTransicaoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class StatusTransicaoService {

    @Autowired
    private StatusTransicaoRepository repository;

    @Autowired
    private PapelRepository papelRepository;

    @Autowired
    private StatusTransicaoPapelRepository statusTransicaoPapelRepository;

    @Transactional
    public StatusTransicao salvar(StatusTransicao statusTransicao,
                                  Long idpapel) {
        // Validar a restrição
        if (statusTransicao.isRestringir_papel() && idpapel == null) {
            throw new IllegalArgumentException("Selecione um papel.");
        }

        // Salvar na primeira tabela
        Optional<StatusTransicao> existente = repository.buscarTransicao(
                statusTransicao.getStatusOrigem().getIdstatus(),
                statusTransicao.getStatusDestino().getIdstatus()
        );

        if (existente.isPresent()) {
            StatusTransicao transicao = existente.get();
            transicao.setRestringir_papel(statusTransicao.isRestringir_papel()
            );

            statusTransicao = repository.save(transicao);
        } else {
            statusTransicao = repository.save(statusTransicao);
        }

        // Verificar se existe restrição por papel
        if (statusTransicao.isRestringir_papel()) {

            Papel papel = papelRepository.findById(idpapel)
                    .orElseThrow(() ->
                            new ResourceNotFoundException("Papel não encontrado"));

            // Verificar se o vínculo já existe
            if (! statusTransicaoPapelRepository.possuiPermissao(
                    statusTransicao.getIdtransicao(), idpapel)) {

                StatusTransicaoPapel vinculo = new StatusTransicaoPapel();

                vinculo.setStatus_transicao(statusTransicao);
                vinculo.setPapel(papel);

                // Salvar na segunda tabela
                statusTransicaoPapelRepository.save(vinculo);
            }
        } else {
            statusTransicaoPapelRepository.removerPapeis(statusTransicao.getIdtransicao());
        }

        return statusTransicao;
    }

    public StatusTransicao atualizar(StatusTransicao statusTransicao) {
        return repository.save(statusTransicao);
    }

    @Transactional
    public void excluir(Long idStatusTransicao) {

        // Excluir os vínculos com os papéis
        statusTransicaoPapelRepository.removerPapeis(idStatusTransicao);

        // Excluir a transição
        repository.deleteById(idStatusTransicao);
    }

    public StatusTransicao buscarPorId(Long idStatusTransicao) {
        return repository.findById(idStatusTransicao).orElseThrow(() -> new RuntimeException("Status Transição não encontrado"));
    }

    @Transactional(readOnly = true)
    public List<StatusTransicaoListagemDTO> listarWorkFlow(Long idTipoEntidade) {

        return repository.listarWorkflow(idTipoEntidade)
                .stream()
                .map(st -> {

                    List<String> papeis = st.restringir_papel()
                            ? statusTransicaoPapelRepository.listarNomePapeis(st.idTransicao())
                            : List.of();

                    return new StatusTransicaoListagemDTO(
                            st.idTransicao(),
                            st.idStatusOrigem(),
                            st.statusOrigem(),
                            st.corOrigem(),
                            st.ordemOrigem(),
                            st.idStatusDestino(),
                            st.statusDestino(),
                            st.corDestino(),
                            st.ordemDestino(),
                            st.restringir_papel(),
                            papeis
                    );
                })
                .toList();
    }

    public void validarTransicao(StatusEntidades origem,
                                 StatusEntidades destino) {

        boolean permitida = repository.existsByStatusOrigemIdstatusAndStatusDestinoIdstatus(
                                origem.getIdstatus(),
                                destino.getIdstatus()
                        );

        if (!permitida) {
            throw new BusinessRuleException(
                    "Transição de status não permitida: "
                            + origem.getDescstatus()
                            + " → "
                            + destino.getDescstatus()
            );
        }
    }

}
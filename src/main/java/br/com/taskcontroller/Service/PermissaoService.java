package br.com.taskcontroller.Service;

import br.com.taskcontroller.Modelo.Papel;
import br.com.taskcontroller.Modelo.Papel_Permissao;
import br.com.taskcontroller.Modelo.Permissao;
import br.com.taskcontroller.Record.Permissao.PapelPermissaoRequestDTO;
import br.com.taskcontroller.Record.Permissao.PermissaoComboDTO;
import br.com.taskcontroller.Record.Permissao.PermissaoListagemDTO;
import br.com.taskcontroller.Record.Permissao.PermissaoPapelDTO;
import br.com.taskcontroller.Respository.PapelPermissaoRepository;
import br.com.taskcontroller.Respository.PermissaoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PermissaoService {

    @Autowired
    private PermissaoRepository repository;

    @Autowired
    private PapelPermissaoRepository papelPermissaoRepository;

    @Autowired
    private PapelService papelService;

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
    public List<PermissaoListagemDTO> listarDisponiveis(Long idPapel){
        return papelPermissaoRepository.listarDisponiveis(idPapel);
    }
    public List<PermissaoListagemDTO> listarVinculadas(Long idPapel){
        return papelPermissaoRepository.listarVinculadas(idPapel);
    }

    @Transactional
    public int removerPermissoes(PapelPermissaoRequestDTO dto) {

        if (dto.permissoes() == null || dto.permissoes().isEmpty()) {
            return -1;
        }

        return repository.removerPermissoes(
                dto.idpapel(),
                dto.permissoes()
        );
    }

    @Transactional
    public int adicionarPermissoes(PapelPermissaoRequestDTO dto) {

        if (dto.permissoes() == null || dto.permissoes().isEmpty()) {
            return -1;
        }

        Papel papel = papelService.buscarPorId(dto.idpapel());

        List<Papel_Permissao> vinculos = new ArrayList<>();

        for (Long idPermissao : dto.permissoes()) {

            Permissao permissao = buscarPorId(idPermissao);

            Papel_Permissao vinculo = new Papel_Permissao();

            vinculo.setPapel(papel);
            vinculo.setPermissao(permissao);

            vinculos.add(vinculo);
        }

        return papelPermissaoRepository.saveAll(vinculos).size();
    }
}
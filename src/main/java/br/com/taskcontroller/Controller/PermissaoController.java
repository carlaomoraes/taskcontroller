package br.com.taskcontroller.Controller;

import br.com.taskcontroller.Excecoes.ResourceNotFoundException;
import br.com.taskcontroller.Modelo.*;
import br.com.taskcontroller.Mapper.PermissaoMapper;
import br.com.taskcontroller.Record.Permissao.PapelPermissaoRequestDTO;
import br.com.taskcontroller.Record.Permissao.PermissaoListagemDTO;
import br.com.taskcontroller.Record.Permissao.PermissaoPapelDTO;
import br.com.taskcontroller.Respository.ModuloRepository;
import br.com.taskcontroller.Service.PermissaoService;
import br.com.taskcontroller.Respository.PermissaoRepository;
import br.com.taskcontroller.DTO.Permissao.PermissaoRequestDTO;
import br.com.taskcontroller.Record.Permissao.PermissaoComboDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/permissao")
public class PermissaoController {

    @Autowired
    private PermissaoService service;
    @Autowired
    private PermissaoRepository permissaoRepository;
    @Autowired
    private ModuloRepository moduloRepository;

    // BUSCAR POR ID
    @GetMapping("/{idPermissao}")
    public ResponseEntity<?> buscarPorId(@PathVariable Long idPermissao) {
        try {
            Permissao permissao = service.buscarPorId(idPermissao);
            return ResponseEntity.ok().body(permissao);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Permissão não encontrada!");
        }
    }
    // SALVAR
    @PostMapping("/salvar")
    public ResponseEntity<?> salvar(@RequestBody PermissaoRequestDTO dto) {
        Modulo modulo = moduloRepository.findById(dto.getIdmodulo())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Módulo não encontrado !"));
        Permissao permissao;
        if (dto.getIdpermissao() == null) {
            permissao = PermissaoMapper.toEntity(dto);
        } else {
            permissao = service.buscarPorId(dto.getIdpermissao());
        }
        permissao.setDesc_permissao(dto.getDesc_permissao());
        permissao.setCodigo_permissao(dto.getCodigo_permissao());
        permissao.setModulo(modulo);
        permissao.setAtivo(dto.isAtivo());
        return ResponseEntity.ok(service.salvar(permissao));
    }

    // LISTAR
    @GetMapping("/listar")
    public List<PermissaoListagemDTO> listar() {
        return service.listar();
    }

    // EXCLUIR
    @DeleteMapping("/excluir/{idPermissao}")
    public ResponseEntity<String> excluir(@PathVariable Long idPermissao) {
        service.excluir(idPermissao);
        return ResponseEntity.ok().body("Permissão excluída com sucesso");
    }

    // LISTAR
    @GetMapping("/montacomboPermissao")
    public List<PermissaoComboDTO> mostrarComboPermissao() {
        return service.mostrarComboPermissao();
    }

    //Buscar permissões concedidas
    @GetMapping("/papel_permissao/{idPapel}")
    public List<PermissaoPapelDTO> mostrarPermissaoPapel(@PathVariable Long idPapel) {
        return service.mostrarPermissaoPapel(idPapel);
    }

    //Salvar associações
    @PostMapping("/papel_permissao/salvar")
    public ResponseEntity<?> salvar_papel(@RequestBody PermissaoRequestDTO dto) {
        return ResponseEntity.ok().build();
    }

    //Buscar permissões disponíveis
    @GetMapping("/listar_disponiveis/{idPapel}")
    public List<PermissaoListagemDTO> listarDisponiveis(@PathVariable Long idPapel){
        return service.listarDisponiveis(idPapel);
    }

    //Buscar permissões vinculadas
    @GetMapping("/listar_vinculadas/{idPapel}")
    public List<PermissaoListagemDTO> listarVinculadas(@PathVariable Long idPapel){
        return service.listarVinculadas(idPapel);
    }

    // ADICIONAR PERMISSÕES SELECIONADAS
    @PostMapping("/adicionar")
    public ResponseEntity<?> adicionarPermissao(
            @RequestBody PapelPermissaoRequestDTO dto) {

        int quantidade = service.adicionarPermissoes(dto);

        if (quantidade == -1) {
            return ResponseEntity.badRequest().body("Nenhuma permissão selecionada.");
        }

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(quantidade);
    }

    // REMOVER PERMISSÕES SELECIONADAS
    @DeleteMapping("/remover")
    public ResponseEntity<?> removerPermissao(
            @RequestBody PapelPermissaoRequestDTO dto) {

        int quantidade = service.removerPermissoes(dto);

        if (quantidade == -1) {
            return ResponseEntity.badRequest().body("Nenhuma permissão selecionada.");
        }

        return ResponseEntity.ok(quantidade);
    }
}

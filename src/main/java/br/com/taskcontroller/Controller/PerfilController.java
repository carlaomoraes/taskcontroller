package br.com.taskcontroller.Controller;


import br.com.taskcontroller.DTO.PerfilAcesso.PerfilRequestDTO;
import br.com.taskcontroller.Mapper.PerfilMapper;
import br.com.taskcontroller.Modelo.PerfilAcesso;
import br.com.taskcontroller.Record.Perfil.PerfilComboDTO;
import br.com.taskcontroller.Record.Perfil.PerfilListagemDTO;
import br.com.taskcontroller.Respository.PerfilAcessoRepository;
import br.com.taskcontroller.Service.PerfilAcessoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/perfil")
public class PerfilController {

    @Autowired
    private PerfilAcessoService service;
    @Autowired
    private PerfilAcessoRepository perfilAcessoRepository;

    // BUSCAR POR ID
    @GetMapping("/{idPerfil}")
    public ResponseEntity<?> buscarPorId(@PathVariable Long idPerfil) {
        try {
            PerfilAcesso perfil = service.buscarPorId(idPerfil);
            return ResponseEntity.ok().body(perfil);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Perfil não encontrado");
        }
    }

    // BUSCAR POR ID
    @GetMapping("/DTO/{idPerfil}")
    public PerfilListagemDTO buscarID(@PathVariable Long idPerfil) {
        return service.buscaPorIDDTO(idPerfil);
    }

    // SALVAR
    @PostMapping("/salvar")
    public ResponseEntity<?> salvar(@RequestBody PerfilRequestDTO dto) {
        PerfilAcesso perfil = PerfilMapper.toEntity(dto);
        return ResponseEntity.ok().body(service.salvar(perfil));
    }

    // LISTAR
    @GetMapping("/listar")
    public List<PerfilAcesso> listar() {
        return service.listar();
    }

    // EXCLUIR
    @DeleteMapping("/excluir/{idPerfil}")
    public ResponseEntity<String> excluir(@PathVariable Long idPerfil) {
        service.excluir(idPerfil);
        return ResponseEntity.ok().body("Perfil excluído com sucesso");
    }

    // LISTAR
    @GetMapping("/montacomboPerfil")
    public List<PerfilComboDTO> mostrarComboPerfil() {
        return service.montaComboPerfil();
    }

}
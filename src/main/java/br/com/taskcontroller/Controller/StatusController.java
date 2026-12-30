package br.com.taskcontroller.Controller;

import br.com.taskcontroller.DTO.Status.StatusEntidadesRequestDTO;
import br.com.taskcontroller.DTO.Status.StatusTransicaoRequestDTO;
import br.com.taskcontroller.Mapper.StatusEntidadesMapper;
import br.com.taskcontroller.Mapper.StatusTransicaoMapper;
import br.com.taskcontroller.Modelo.*;
import br.com.taskcontroller.Record.Status.StatusDTO;
import br.com.taskcontroller.Record.Status.StatusEntidadesListagemDTO;
import br.com.taskcontroller.Record.Status.StatusTransicaoDTO;
import br.com.taskcontroller.Record.Status.TipoEntidadeDTO;
import br.com.taskcontroller.Service.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/status_entidades")
@RequiredArgsConstructor
public class StatusController {

    private final StatusService service;
    private final TipoEntidadeService tipoEntidadeService;
    private final StatusTransicaoService statusTransicaoService;
    private final StatusEntidadesService statusEntidadesService;
    private final UsuarioService usuarioService;

    // SALVAR
    @PostMapping("/salvar")
    public ResponseEntity<?> salvar(@RequestBody StatusEntidadesRequestDTO dto) {
        StatusEntidades status;
        if(dto.getIdstatus() == null){
            status = StatusEntidadesMapper.toEntity(dto);
        }
        else {
            status = statusEntidadesService.buscarPorId(dto.getIdstatus());
            TipoEntidade tipo = tipoEntidadeService.buscarPorId(dto.getIdtipoentidade());
            status.setTipoentidade(tipo);
            status.setDescstatus(dto.getDescstatus());
            status.setOrdem(dto.getOrdem());
            status.setCor(dto.getCor());
            status.setInicial(dto.isInicial());
            status.setFinalizado(dto.isFinalizado());
            status.setCancelado(dto.isCancelado());
            status.setAtivo(dto.isAtivo());
        }
        return ResponseEntity.ok(service.salvar(status));
    }
    // SALVAR
    @PostMapping("/salvartransicao")
    public ResponseEntity<?> salvarTransicao(@RequestBody StatusTransicaoRequestDTO dto) {
        StatusTransicao status = StatusTransicaoMapper.toEntity(dto);
        return ResponseEntity.ok(statusTransicaoService.salvar(status, dto.getIdpapel()));
    }

    @GetMapping("/{idStatusAtual}/proximo/{idTipoEntidade}")
    public ResponseEntity<?> buscarProximoStatus(
            @PathVariable("idStatusAtual") Long idStatusAtual,
            @PathVariable("idTipoEntidade") Long idTipoEntidade,
            HttpServletRequest request) {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("login") == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Usuário não autenticado.");
        }

        String login = (String) session.getAttribute("login");

        Usuario usuario = usuarioService.buscarPorLogin(login);

        Long idPapel = usuario.getPapel().getIdpapel();

        return ResponseEntity.ok(
                service.buscarProximosStatus(
                        idStatusAtual,
                        idTipoEntidade,
                        idPapel
                )
        );
    }
    @GetMapping("/DTO/montaComboTipoEntidades")
    public List<TipoEntidadeDTO> montaComboTipoEntidade() {

        return tipoEntidadeService.montaComboTipoEntidade();
    }

    @GetMapping("/DTO/{idStatus}")
    public StatusEntidadesListagemDTO buscarPorLinha(@PathVariable Long idStatus) {
        return tipoEntidadeService.buscarPorLinha(idStatus);
    }

    @GetMapping("/listar/{idTipoEntidade}")
    public List<StatusEntidadesListagemDTO> listar(@PathVariable Long idTipoEntidade) {
        return tipoEntidadeService.listar(idTipoEntidade);
    }
    // Retorna a proxima ordem baseado no Empreendimento e na Entidade
    @GetMapping("/proximaordem/{idTipoEntidade}")
    public int proximaOrdem(@PathVariable Long idTipoEntidade) {
        return tipoEntidadeService.proximaOrdem(idTipoEntidade);
    }

    @GetMapping("/listatransicao")
    public List<TipoEntidadeDTO> montaComboOrigem(@RequestParam("idTipoEntidade") Long idTipoEntidade) {
        return statusEntidadesService.montaComboOrigem(idTipoEntidade);
    }

    @GetMapping("/disponiveis-transicao")
    List<StatusDTO> mostraDisponiveis(@RequestParam("idTipoEntidade") Long idTipoEntidade,
                                      @RequestParam("idStatusOrigem") Long idStatusOrigem) {
        return statusEntidadesService.mostraStatusDisponiveis(idTipoEntidade, idStatusOrigem);
    }

    @GetMapping("/acharOrigem")
    Long achaOrigem(@RequestParam("idTipoEntidade") Long idTipoEntidade) {
        return statusEntidadesService.achaOrigem(idTipoEntidade);
    }
}
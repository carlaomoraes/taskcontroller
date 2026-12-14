package br.com.taskcontroller.Controller;

import br.com.taskcontroller.DTO.Relatorios.*;
import org.springframework.http.MediaType;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import br.com.taskcontroller.Service.RelatoriosService;
import br.com.taskcontroller.Record.Sprint.SprintListagemDTO;
import org.springframework.beans.factory.annotation.Autowired;
import br.com.taskcontroller.Service.RelatorioSprintPDFService;
import br.com.taskcontroller.Record.Relatorios.RelatorioSprintDTO;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/relatorios")
public class RelatoriosController {

    @Autowired
    private RelatoriosService service;

    @Autowired
    private RelatorioSprintPDFService relatorioSprintPDFService;



    @GetMapping("/sprints/empreendimento")
    public ResponseEntity<List<RelatorioSprintDTO>> listarSprintsPorEmpreendimento(
            @RequestParam Long idEmpreendimento) {
        return ResponseEntity.ok(service.relatorioSprintPorEmpreendimento(idEmpreendimento));
    }
    @GetMapping("/sprints/id")
    public ResponseEntity<List<RelatorioSprintDTO>> listarSprintsPorSprint(
            @RequestParam List<Long> idSprint) {
        return ResponseEntity.ok(service.relatorioSprintPorID(idSprint));
    }

    @GetMapping("/sprints/periodo")
    public ResponseEntity<List<RelatorioSprintDTO>> listarSprintsPorPeriodo(
            @RequestParam LocalDate data_inicial,
            @RequestParam LocalDate data_final) {
        return ResponseEntity.ok(service.relatorioSprintPorPeriodo(data_inicial, data_final));
    }

    // LISTAR TODAS AS SPRINTS
    @GetMapping("/listar/DTO/Sprints")
    public List<SprintListagemDTO> listarSrints() {
        return service.listarSprints();
    }

    @GetMapping(
            value = "/sprints/periodo/pdf",
            produces = MediaType.APPLICATION_PDF_VALUE
    )
    public ResponseEntity<byte[]> gerarPDFPorPeriodo(
            @RequestParam LocalDate data_inicio,
            @RequestParam LocalDate data_fim) {

        List<RelatorioSprintDTO> sprints =
                service.relatorioSprintPorPeriodo(data_inicio, data_fim);

        byte[] pdf = relatorioSprintPDFService.gerarPDF_Sprint(sprints);

        return ResponseEntity.ok()
                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        "inline; filename=relatorio_sprints.pdf"
                )
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdf);
    }
    @GetMapping(
            value = "/sprints/id/pdf",
            produces = MediaType.APPLICATION_PDF_VALUE
    )
    public ResponseEntity<byte[]> gerarPDFPorID(
            @RequestParam("idSprint") List<Long> idSprint) {

        List<RelatorioSprintDTO> sprints =
                service.relatorioSprintPorID(idSprint);

        byte[] pdf = relatorioSprintPDFService.gerarPDF_Sprint(sprints);

        return ResponseEntity.ok()
                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        "inline; filename=relatorio_sprints.pdf"
                )
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdf);
    }
    //-----------
    @GetMapping("/detalhado/id")
    public ResponseEntity<List<RelatorioHorasTarefaDTO>> relatorioHorasDetalhado(
            @RequestParam List<Long> idSprint) {
        return ResponseEntity.ok(service.gerarRelatorioHorasDetalhado(idSprint));
    }

    @GetMapping("/consolidado/id")
    public ResponseEntity<RelatorioTotalHorasDTO> relatorioHorasConsolidado(
            @RequestParam List<Long> idSprint) {
        return ResponseEntity.ok(service.gerarRelatorioHorasConsolidado(idSprint));
    }
    @GetMapping("/consolidado/empreendimento")
    public ResponseEntity<List<RelatorioEmpreendimentoDTO>>relatorioPorEmpreendimento(@RequestParam(required = false) Long idEmpreendimento) {
        return ResponseEntity.ok(service.gerarRelatorioPorEmpreendimento(idEmpreendimento));
    }
    @GetMapping("/detalhado/empreendimento")
    public ResponseEntity<List<RelatorioEmpreendimentoDetalhadoDTO>>gerarRelatorioPorEmpreendimentoDetalhado(@RequestParam(required = false) Long idEmpreendimento) {
        return ResponseEntity.ok(service.gerarRelatorioPorEmpreendimentoDetalhado(idEmpreendimento));
    }

    @GetMapping(value = "/consolidado/empreendimento/pdf",produces = MediaType.APPLICATION_PDF_VALUE)
    public ResponseEntity<byte[]> gerarPDFConsolidado(@RequestParam(required = false) Long idEmpreendimento) {

        List<RelatorioEmpreendimentoDTO> empreendimento =
                service.gerarRelatorioPorEmpreendimento(idEmpreendimento);

        byte[] pdf = relatorioSprintPDFService.gerarPDF_Empreendimento(empreendimento, null);

        return ResponseEntity.ok()
                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        "inline; filename=relatorio_empreendimento_consolidado.pdf"
                )
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdf);
    }
    @GetMapping(value = "/detalhado/empreendimento/pdf",produces = MediaType.APPLICATION_PDF_VALUE)
    public ResponseEntity<byte[]> gerarPDFDetalhado(@RequestParam(required = false) Long idEmpreendimento) {

        List<RelatorioEmpreendimentoDetalhadoDTO> empreendimento =
                service.gerarRelatorioPorEmpreendimentoDetalhado(idEmpreendimento);

        byte[] pdf = relatorioSprintPDFService.gerarPDF_Empreendimento(null, empreendimento);

        return ResponseEntity.ok()
                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        "inline; filename=relatorio_empreendimento_detalhado.pdf"
                )
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdf);
    }
    @GetMapping("/custo/consolidado/empreendimento")
    public List<RelatorioCustoSprintDTO> gerarRelatorioCustoPorEmpreendimento(@RequestParam(required = false) Long idEmpreendimento) {;
        return service.gerarRelatorioCustoPorEmpreendimento(idEmpreendimento);
    }
    @GetMapping("/custo/detalhado/empreendimento")
    public List<RelatorioEmpreendimentoCustoDetalhadoDTO> gerarRelatorioCustoPorEmpreendimentoDetalhado(@RequestParam(required = false) Long idEmpreendimento) {;
        return service.gerarRelatorioCustoPorEmpreendimentoDetalhado(idEmpreendimento);
    }
    @GetMapping(value = "/custo/consolidado/empreendimento/pdf",produces = MediaType.APPLICATION_PDF_VALUE)
    public ResponseEntity<byte[]> gerarPDFConsolidadoCusto(@RequestParam(required = false) Long idEmpreendimento) {

        List<RelatorioCustoSprintDTO> empreendimento =
                service.gerarRelatorioCustoPorEmpreendimento(idEmpreendimento);

        byte[] pdf = relatorioSprintPDFService.gerarPDF_Empreendimento_Custos(empreendimento, null);

        return ResponseEntity.ok()
                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        "inline; filename=relatorio_empreendimento_consolidado_custo.pdf"
                )
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdf);
    }
    @GetMapping(value = "/custo/detalhado/empreendimento/pdf",produces = MediaType.APPLICATION_PDF_VALUE)
    public ResponseEntity<byte[]> gerarPDFDetalhadoCusto(@RequestParam(required = false) Long idEmpreendimento) {

        List<RelatorioEmpreendimentoCustoDetalhadoDTO> empreendimento =
                service.gerarRelatorioCustoPorEmpreendimentoDetalhado(idEmpreendimento);

        byte[] pdf = relatorioSprintPDFService.gerarPDF_Empreendimento_Custos(null, empreendimento);

        return ResponseEntity.ok()
                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        "inline; filename=relatorio_empreendimento_detalhado.pdf"
                )
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdf);
    }

}
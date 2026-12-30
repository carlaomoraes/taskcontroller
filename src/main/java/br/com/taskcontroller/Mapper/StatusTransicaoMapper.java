package br.com.taskcontroller.Mapper;

import br.com.taskcontroller.DTO.Status.StatusTransicaoRequestDTO;
import br.com.taskcontroller.DTO.Status.StatusTransicaoResponseDTO;
import br.com.taskcontroller.Modelo.StatusEntidades;
import br.com.taskcontroller.Modelo.StatusTransicao;

public class StatusTransicaoMapper {

    public static StatusTransicao toEntity(StatusTransicaoRequestDTO dto) {
        StatusTransicao s = new StatusTransicao();
        s.setIdtransicao(dto.getIdtransicao());
        StatusEntidades origem = new StatusEntidades();
        origem.setIdstatus(dto.getStatusOrigem());
        s.setStatusOrigem(origem);
        StatusEntidades destino = new StatusEntidades();
        destino.setIdstatus(dto.getStatusDestino());
        s.setStatusDestino(destino);
        s.setRestringir_papel(dto.isRestringir_papel());
        return s;
    }

    public static StatusTransicaoResponseDTO toDTO(StatusTransicao s) {
        StatusTransicaoResponseDTO dto = new StatusTransicaoResponseDTO();
        dto.setIdtransicao(s.getIdtransicao());
        dto.setStatusDestino(s.getStatusDestino().getIdstatus());
        dto.setStatusOrigem(s.getStatusOrigem().getIdstatus());
        dto.setRestringir_papel(s.isRestringir_papel());
        return dto;
    }
}

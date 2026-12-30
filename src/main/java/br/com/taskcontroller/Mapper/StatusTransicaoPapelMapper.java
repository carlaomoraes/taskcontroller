package br.com.taskcontroller.Mapper;


import br.com.taskcontroller.Modelo.StatusTransicaoPapel;
import br.com.taskcontroller.DTO.Status.StatusTransicaoPapelRequestDTO;
import br.com.taskcontroller.DTO.Status.StatusTransicaoPapelResponseDTO;

public class StatusTransicaoPapelMapper {

    public static StatusTransicaoPapel toEntity(StatusTransicaoPapelRequestDTO dto) {
        StatusTransicaoPapel s = new StatusTransicaoPapel();
        s.setPapel(dto.getPapel());
        s.setIdstatus_transicao_papel(dto.getIdstatus_transicao_papel());
        s.setStatus_transicao(dto.getStatus_transicao());
        return s;
    }

    public static StatusTransicaoPapelResponseDTO toDTO(StatusTransicaoPapel s) {
        StatusTransicaoPapelResponseDTO dto = new StatusTransicaoPapelResponseDTO();
        dto.setPapel(s.getPapel());
        dto.setIdstatus_transicao_papel(s.getIdstatus_transicao_papel());
        dto.setStatus_transicao(s.getStatus_transicao());

        return  dto;
    }
}

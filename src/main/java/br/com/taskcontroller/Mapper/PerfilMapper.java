package br.com.taskcontroller.Mapper;

import br.com.taskcontroller.DTO.PerfilAcesso.PerfilRequestDTO;
import br.com.taskcontroller.DTO.PerfilAcesso.PerfilResponseDTO;
import br.com.taskcontroller.Modelo.PerfilAcesso;

public class PerfilMapper {

    public static PerfilAcesso toEntity(PerfilRequestDTO dto) {
        PerfilAcesso p = new PerfilAcesso();
        p.setIdperfil_acesso(dto.getIdperfil_acesso());
        p.setDesc_perfil_acesso(dto.getDesc_perfil_acesso());
        p.setAtivo(dto.isAtivo());
        p.setAtivo(dto.isAtivo());
        return p;
    }

    public static PerfilResponseDTO toDTO(PerfilAcesso p) {
        PerfilResponseDTO dto = new PerfilResponseDTO();
        dto.setIdperfil_acesso(p.getIdperfil_acesso());
        dto.setDesc_perfil_acesso(p.getDesc_perfil_acesso());
        dto.setAtivo(p.isAtivo());
        return dto;
    }
}

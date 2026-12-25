package br.com.taskcontroller.Mapper;

import br.com.taskcontroller.DTO.Permissao.PermissaoRequestDTO;
import br.com.taskcontroller.DTO.Permissao.PermissaoResponseDTO;
import br.com.taskcontroller.Modelo.Permissao;

public class PermissaoMapper {

    public static Permissao toEntity(PermissaoRequestDTO dto) {
        Permissao p = new Permissao();
        p.setIdpermissao(dto.getIdpermissao());
        p.setCodigo_permissao(dto.getCodigo_permissao());
        p.setDesc_permissao(dto.getDesc_permissao());
        p.setModulo(dto.getModulo());
        p.setAtivo(dto.isAtivo());

        return p;
    }

    public static PermissaoResponseDTO toDTO(Permissao p) {
        PermissaoResponseDTO dto = new PermissaoResponseDTO();
        dto.setIdpermissao(p.getIdpermissao());
        dto.setCodigo_permissao(p.getCodigo_permissao());
        dto.setDesc_permissao(p.getDesc_permissao());
        dto.setModulo(p.getModulo());
        dto.setAtivo(p.isAtivo());

        return dto;
    }
}

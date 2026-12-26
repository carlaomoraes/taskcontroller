package br.com.taskcontroller.Mapper;

import br.com.taskcontroller.DTO.Permissao.PermissaoRequestDTO;
import br.com.taskcontroller.DTO.Permissao.PermissaoResponseDTO;
import br.com.taskcontroller.Modelo.Modulo;
import br.com.taskcontroller.Modelo.Permissao;
import br.com.taskcontroller.Record.Modulo.ModuloDTO;
import br.com.taskcontroller.Respository.ModuloRepository;
import br.com.taskcontroller.Respository.PermissaoRepository;

import java.util.Optional;

public class PermissaoMapper {

    public static ModuloRepository moduloRepository;

    public static Permissao toEntity(PermissaoRequestDTO dto) {
        Modulo modulo = new  Modulo();
        modulo.setIdmodulo(dto.getIdmodulo());
        Permissao p = new Permissao();
        p.setIdpermissao(dto.getIdpermissao());
        p.setCodigo_permissao(dto.getCodigo_permissao());
        p.setDesc_permissao(dto.getDesc_permissao());
        p.setModulo(modulo);
        p.setAtivo(dto.isAtivo());

        return p;
    }

    public static PermissaoResponseDTO toDTO(Permissao p) {
        PermissaoResponseDTO dto = new PermissaoResponseDTO();
        Modulo modulo = new  Modulo();
        modulo.setIdmodulo(p.getModulo().getIdmodulo());
        dto.setIdpermissao(p.getIdpermissao());
        dto.setCodigo_permissao(p.getCodigo_permissao());
        dto.setDesc_permissao(p.getDesc_permissao());
        dto.setModulo(modulo);
        dto.setAtivo(p.isAtivo());

        return dto;
    }
}

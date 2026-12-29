package br.com.taskcontroller.Mapper;


import br.com.taskcontroller.DTO.Papel.PapelRequestDTO;
import br.com.taskcontroller.DTO.Papel.PapelResponseDTO;
import br.com.taskcontroller.Modelo.Papel;
import br.com.taskcontroller.Modelo.Perfil;

public class PapelMapper {

    public static Papel toEntity(PapelRequestDTO dto) {
        Papel p = new Papel();
        Perfil perfil = new Perfil();

        perfil.setIdperfil_acesso(dto.getIdperfil_acesso());
        p.setIdpapel(dto.getIdpapel());
        p.setDescpapel(dto.getDescpapel());
        p.setValorhora(dto.getValorhora());
        p.setTipopapel(dto.getTipopapel());
        p.setAtivo(dto.isAtivo());
        p.setPerfil(perfil);
        p.setSuperadmin(dto.isSuperadmim());

        return p;
    }

    public static PapelResponseDTO toDTO(Papel p) {
        PapelResponseDTO dto = new PapelResponseDTO();

        dto.setIdpapel(p.getIdpapel());
        dto.setDescpapel(p.getDescpapel());
        dto.setValorhora(p.getValorhora());
        dto.setTipopapel(p.getTipopapel());
        dto.setAtivo(p.isAtivo());
        dto.setIdperfil_acesso(p.getPerfil().getIdperfil_acesso());
        dto.setSuperadmim(p.isSuperadmin());
        return dto;
    }
}

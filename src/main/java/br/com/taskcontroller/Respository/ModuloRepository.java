package br.com.taskcontroller.Respository;

import br.com.taskcontroller.Modelo.Modulo;
import br.com.taskcontroller.Record.COMBO.ModuloComboDTO;
import br.com.taskcontroller.Record.Modulo.ModuloDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ModuloRepository extends JpaRepository<Modulo, Long> {

    @Query("""
    SELECT distinct new br.com.taskcontroller.Record.COMBO.ModuloComboDTO(
        m.idmodulo,
        m.descmodulo,
        m.ordem
    )
    from Modulo m
    WHERE m.ativo = true
 ORDER BY m.ordem
""")
    List<ModuloComboDTO> montaComboModulo();

    @Query("""
    SELECT distinct new br.com.taskcontroller.Record.Modulo.ModuloDTO(
        idmodulo,
        descmodulo,
        codigo,
        ordem,
        ativo)
    from Modulo
    ORDER BY descmodulo
""")
    List<ModuloDTO> listaModulo();
}

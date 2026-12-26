package br.com.taskcontroller.Service;

import br.com.taskcontroller.Record.COMBO.ModuloComboDTO;
import br.com.taskcontroller.Record.Modulo.ModuloDTO;
import br.com.taskcontroller.Respository.ModuloRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ModuloService {
    @Autowired
    private ModuloRepository repository;

    public List<ModuloDTO> listar() {
        return repository.listaModulo();
    }

    public List<ModuloComboDTO> montaCombo() {
        return repository.montaComboModulo();
    }

}
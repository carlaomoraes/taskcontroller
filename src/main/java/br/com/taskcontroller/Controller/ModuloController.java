package br.com.taskcontroller.Controller;

import br.com.taskcontroller.Service.ModuloService;
import br.com.taskcontroller.Record.Modulo.ModuloDTO;
import br.com.taskcontroller.Record.COMBO.ModuloComboDTO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/modulo")
public class ModuloController {

    @Autowired
    private ModuloService service;

    // LISTAR
    @GetMapping("/listar")
    public List<ModuloDTO> listar() {
        return service.listar();
    }

    // LISTAR
    @GetMapping("/montacombo")
    public List<ModuloComboDTO> montacombo() {
        return service.montaCombo();

    }
}
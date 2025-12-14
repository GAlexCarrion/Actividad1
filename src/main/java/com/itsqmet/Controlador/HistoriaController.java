package com.itsqmet.Controlador;

import com.itsqmet.Model.HistoriaClinica;
import com.itsqmet.Service.HistoriaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@Controller
public class HistoriaController {
    @Autowired
    private HistoriaService historiaService;
    @GetMapping("/")
    public String home() {
        return "index"; // Página de inicio
    }

    @GetMapping("/formulario")
    public String mostrarFormulario(Model model) {
        model.addAttribute("historia", new HistoriaClinica());
        return "pages/libroForm"; // Tu archivo de formulario
    }

    @PostMapping("/guardar")
    public String guardarFormulario(@Valid HistoriaClinica historia, BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "pages/libroForm"; // Regresa al formulario si hay errores
        }
        historiaService.guardarHistoria(historia);
        model.addAttribute("paciente", historia);
        return "pages/exito"; // Página de confirmación
    }

    @GetMapping("/registroPacientes")
    public String verRegistro(Model model) {
        // 1. Obtener la lista de pacientes del servicio
        List<HistoriaClinica> pacientes = historiaService.obtenerTodos();

        // 2. Enviar la lista a la vista
        model.addAttribute("pacientes", pacientes);

        // 3. Devolver el nombre de la nueva plantilla
        return "pages/registroPacientes";
    }
}
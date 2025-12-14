package com.itsqmet.Service;

import com.itsqmet.Model.HistoriaClinica;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class HistoriaService {

    // Lista estática para simular el almacenamiento en una base de datos
    private static List<HistoriaClinica> registroPacientes = new ArrayList<>();

    // Método para guardar una nueva historia clínica
    public void guardarHistoria(HistoriaClinica historia) {
        registroPacientes.add(historia);
    }

    // Método para obtener el registro completo de pacientes
    public List<HistoriaClinica> obtenerTodos() {
        return registroPacientes;
    }

    // (Opcional: puedes añadir más métodos, como buscar por cédula, eliminar, etc.)
}
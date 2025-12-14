package com.itsqmet.Model;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class HistoriaClinica {

    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    @NotBlank(message = "El apellido es obligatorio")
    private String apellido;

    @Min(value = 0, message = "Edad no válida")
    @Max(value = 120, message = "Edad no válida")
    private Integer edad;

    @NotBlank(message = "Seleccione el género")
    private String genero;

    @Email(message = "Correo no válido")
    private String email;

    @Size(min = 10, max = 10, message = "La cédula debe tener 10 dígitos")
    private String cedula;

    @NotBlank(message = "Tipo de sangre requerido")
    private String tipoSangre;

    @Positive(message = "El peso debe ser mayor a 0")
    private Double peso;

    @Positive(message = "La talla debe ser mayor a 0")
    private Double talla;

    @NotBlank(message = "Indique si tiene alergias")
    private String alergias;

    @NotBlank(message = "Motivo de consulta obligatorio")
    private String motivoConsulta;

    private String antecedentesFamiliares;

    @NotBlank(message = "Indique la presión arterial")
    private String presionArterial;

    private boolean fumador;

    @NotBlank(message = "El teléfono es obligatorio")
    @Size(min = 7, message = "El teléfono debe tener al menos 7 dígitos")
    private String telefono;

    @NotBlank(message = "Indique su seguro médico")
    private String seguroMedico;
}

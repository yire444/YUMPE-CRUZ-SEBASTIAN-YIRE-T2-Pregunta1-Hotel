package com.cibertec;

import java.time.LocalDate;

public class ReservaService {

    private final ReservaRepository reservaRepo;

    public ReservaService(ReservaRepository reservaRepo) {
        this.reservaRepo = reservaRepo;
    }

    public String registrarReserva(String numeroHabitacion, String nombreCliente, LocalDate fechaReserva) {
        if (numeroHabitacion == null || numeroHabitacion.isBlank() ||
                nombreCliente == null || nombreCliente.isBlank() ||
                fechaReserva == null) {
            return "Debe ingresar los datos requeridos";
        }
        if (!numeroHabitacion.matches("^[123]\\d{2}$")) {
            return "Ingrese una habitación valida";
        }

        String soloLetras = nombreCliente.replaceAll("\\s+", "");
        if (soloLetras.length() < 4 || !soloLetras.matches("^[a-zA-ZáéíóúÁÉÍÓÚñÑ]+$")) {
            return "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres";
        }

        if (!fechaReserva.isAfter(LocalDate.now())) {
            return "Debe ingresar una fecha valida";
        }

        reservaRepo.guardarReserva(numeroHabitacion, nombreCliente, fechaReserva);
        return "El registro ha sido exitoso";
    }
}

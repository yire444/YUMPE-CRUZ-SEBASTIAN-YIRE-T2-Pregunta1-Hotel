package com.cibertec;

import java.time.LocalDate;

public interface ReservaRepository {

    void guardarReserva(String numeroHabitacion, String nombreCliente, LocalDate fechaReserva);

}

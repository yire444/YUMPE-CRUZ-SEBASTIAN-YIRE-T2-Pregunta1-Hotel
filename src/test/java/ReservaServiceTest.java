import com.cibertec.ReservaRepository;
import com.cibertec.ReservaService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;

@ExtendWith(MockitoExtension.class)
public class ReservaServiceTest {

    @Mock
    private ReservaRepository reservaRepository;

    @InjectMocks
    private ReservaService reservaService;

    @Test
    void test1_cuandoHayCamposEnBlanco_debeRetornarMensajeError() {
        String resultado = reservaService.registrarReserva("", "Juan Perez", LocalDate.now().plusDays(1));

        assertEquals("Debe ingresar los datos requeridos", resultado);
        verifyNoInteractions(reservaRepository);
    }

    @Test
    void test2_cuandoHabitacionEsInvalida_debeRetornarMensajeError() {
        String resultado = reservaService.registrarReserva("405", "Juan Perez", LocalDate.now().plusDays(1));

        assertEquals("Ingrese una habitación valida", resultado);
        verifyNoInteractions(reservaRepository);
    }

    @Test
    void test3_cuandoNombreClienteEsInvalido_debeRetornarMensajeError() {
        String resultado = reservaService.registrarReserva("101", "Ana", LocalDate.now().plusDays(1));

        assertEquals("Recuerde que el nombre del cliente debe contener al menos cuatro caracteres", resultado);
        verifyNoInteractions(reservaRepository);
    }

    @Test
    void test4_cuandoFechaReservaNoEsMayorALaActual_debeRetornarMensajeError() {
        String resultado = reservaService.registrarReserva("101", "Juan Perez", LocalDate.now());

        assertEquals("Debe ingresar una fecha valida", resultado);
        verifyNoInteractions(reservaRepository);
    }

    @Test
    void test5_cuandoDatosSonValidos_debeRegistrarYRetornarMensajeExito() {
        LocalDate fechaValida = LocalDate.now().plusDays(2);
        String resultado = reservaService.registrarReserva("205", "Carlos Mendoza", fechaValida);

        assertEquals("El registro ha sido exitoso", resultado);
        verify(reservaRepository).guardarReserva("205", "Carlos Mendoza", fechaValida);
    }
}

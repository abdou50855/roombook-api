package ma.insea.roombook;

import static org.junit.jupiter.api.Assertions.assertThrows;
import java.time.LocalDateTime;
import org.junit.jupiter.api.Test;

class ReservationTest {

    @Test
    void refuseUneFinAvantLeDebut() {
        Salle salle = new Salle("Salle 1", 10);
        LocalDateTime debut = LocalDateTime.of(2026, 12, 14, 9, 0);
        LocalDateTime fin = debut.minusHours(1); // Fin avant le début !

        assertThrows(IllegalArgumentException.class, 
            () -> new Reservation(salle, "Amine", debut, fin, 5));
    }
}
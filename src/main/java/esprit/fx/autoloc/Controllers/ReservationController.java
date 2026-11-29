package esprit.fx.autoloc.Controllers;

import esprit.fx.autoloc.DTOs.ReservationResponseDto;
import esprit.fx.autoloc.Services.IReservationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reservations")
@RequiredArgsConstructor
public class ReservationController {

    private final IReservationService reservationService;

    /**
     * GET /api/reservations
     * Consulter toutes les réservations.
     */
    @GetMapping
    public ResponseEntity<List<ReservationResponseDto>> findAll() {
        return ResponseEntity.ok(reservationService.findAll());
    }

    /**
     * GET /api/reservations/client/{idClient}
     * Consulter les réservations d'un client.
     */
    @GetMapping("/client/{idClient}")
    public ResponseEntity<List<ReservationResponseDto>> findByClient(@PathVariable Long idClient) {
        return ResponseEntity.ok(reservationService.findByClient(idClient));
    }
}

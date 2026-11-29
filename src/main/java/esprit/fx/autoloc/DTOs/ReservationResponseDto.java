package esprit.fx.autoloc.DTOs;

import esprit.fx.autoloc.Entities.StatutReservation;
import lombok.Data;

import java.time.LocalDate;

@Data
public class ReservationResponseDto {
    private Long idReservation;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private StatutReservation statut;
    // Client info
    private String clientNom;
    private String clientPrenom;
    // Vehicule info
    private String vehiculeMarque;
    private String vehiculeModele;
    private String vehiculeImmatriculation;
}

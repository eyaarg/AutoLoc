package esprit.fx.autoloc.Services;

import esprit.fx.autoloc.DTOs.ReservationResponseDto;
import esprit.fx.autoloc.Entities.Reservation;
import java.util.List;

public interface IReservationService {
    Reservation create(Reservation reservation);
    Reservation findById(Long id);
    List<ReservationResponseDto> findAll();
    List<ReservationResponseDto> findByClient(Long idClient);
    Reservation update(Long id, Reservation reservation);
    void deleteById(Long id);
}
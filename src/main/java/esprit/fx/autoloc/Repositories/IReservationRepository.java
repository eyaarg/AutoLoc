package esprit.fx.autoloc.Repositories;

import esprit.fx.autoloc.Entities.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IReservationRepository extends JpaRepository<Reservation, Long> {
    List<Reservation> findByClientIdClient(Long idClient);
}

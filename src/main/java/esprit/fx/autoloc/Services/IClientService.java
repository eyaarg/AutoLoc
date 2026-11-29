package esprit.fx.autoloc.Services;

import esprit.fx.autoloc.DTOs.ClientRequestDto;
import esprit.fx.autoloc.DTOs.ClientResponseDto;
import esprit.fx.autoloc.Entities.Client;
import java.util.List;

public interface IClientService {
    ClientResponseDto create(ClientRequestDto dto);
    ClientResponseDto findById(Long id);
    List<Client> findAll();
    Client update(Long id, Client client);
    void deleteById(Long id);
}
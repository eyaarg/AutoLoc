package esprit.fx.autoloc.Mappers;

import esprit.fx.autoloc.DTOs.ClientRequestDto;
import esprit.fx.autoloc.DTOs.ClientResponseDto;
import esprit.fx.autoloc.Entities.Client;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ClientMapper {

    /** DTO → Entity (only the fields present in the DTO are mapped) */
    Client toEntity(ClientRequestDto dto);

    /** Entity → Response DTO */
    ClientResponseDto toResponseDto(Client client);
}

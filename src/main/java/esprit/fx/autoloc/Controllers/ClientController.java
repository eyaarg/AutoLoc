package esprit.fx.autoloc.Controllers;

import esprit.fx.autoloc.DTOs.ClientRequestDto;
import esprit.fx.autoloc.DTOs.ClientResponseDto;
import esprit.fx.autoloc.Services.IClientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/clients")
@RequiredArgsConstructor
public class ClientController {

    private final IClientService clientService;

    /**
     * POST /api/clients
     * Ajouter un nouveau client.
     */
    @PostMapping
    public ResponseEntity<ClientResponseDto> create(@Valid @RequestBody ClientRequestDto dto) {
        ClientResponseDto response = clientService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * GET /api/clients/{id}
     * Consulter un client par son identifiant.
     */
    @GetMapping("/{id}")
    public ResponseEntity<ClientResponseDto> findById(@PathVariable Long id) {
        return ResponseEntity.ok(clientService.findById(id));
    }
}

package com.todoapp.resource;

import com.todoapp.DTO.request.UserResquestDTO;
import com.todoapp.DTO.response.UserResponseDTO;
import com.todoapp.service.UserServico;
import com.todoapp.entities.User;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserResource {
    private final UserServico servico;

    public UserResource(UserServico servico) {
        this.servico = servico;
    }

    @GetMapping()
    public ResponseEntity<UserResponseDTO> findById(Authentication authentication) {

        User user = servico.encontrarPorId(Long.parseLong(authentication.getName()));
        UserResponseDTO dto = servico.enviandoDTO(user);

        return ResponseEntity.ok().body(dto);
    }

    @PostMapping
    public ResponseEntity<UserResponseDTO> salvar(@Valid @RequestBody UserResquestDTO dto) {
        User user = new User();

        servico.recebendoDTO(dto, user);
        servico.salvar(user);
        UserResponseDTO retorno = servico.enviandoDTO(user);

        return ResponseEntity.noContent().build();
    }

    @PutMapping()
    public ResponseEntity<UserResponseDTO> update(Authentication authentication, @Valid @RequestBody UserResquestDTO dto) {

        User user = servico.encontrarPorId(Long.parseLong(authentication.getName()));
        servico.recebendoDTO(dto, user);
        servico.salvar(user);
        UserResponseDTO retorno = servico.enviandoDTO(user);

        return ResponseEntity.ok().body(retorno);
    }

    @DeleteMapping()
    public ResponseEntity<Void> deleteById(Authentication authentication) {
        servico.deletar(Long.parseLong(authentication.getName()));
        return ResponseEntity.noContent().build();
    }
}

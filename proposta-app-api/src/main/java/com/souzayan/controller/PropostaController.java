package com.souzayan.controller;

import com.souzayan.DTO.PropostaRequestDTO;
import com.souzayan.DTO.PropostaResponseDTO;
import com.souzayan.service.PropostaService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/proposta")
public class PropostaController {

    private PropostaService propostaService;

    @PostMapping()
    public ResponseEntity<PropostaResponseDTO> criarProposta(@RequestBody PropostaRequestDTO requestDTO) {
        PropostaResponseDTO response = propostaService.CriarProposta(requestDTO);

        return ResponseEntity.created(ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(response.getId())
                .toUri()).body(response);
    }

    @GetMapping()
    public ResponseEntity<List<PropostaResponseDTO>> findAll() {
        return ResponseEntity.ok(propostaService.findAll());
    }
}

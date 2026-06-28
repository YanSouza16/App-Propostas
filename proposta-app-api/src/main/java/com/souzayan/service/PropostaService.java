package com.souzayan.service;

import com.souzayan.DTO.PropostaRequestDTO;
import com.souzayan.DTO.PropostaResponseDTO;
import com.souzayan.entity.Proposta;
import com.souzayan.mapper.PropostaMapper;
import com.souzayan.repository.PropostaRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Iterator;
import java.util.List;

@AllArgsConstructor
@Service
public class PropostaService {

    private PropostaRepository propostaRepository;

    public List<PropostaResponseDTO> findAll() {
      //  Iterable<Proposta> lista = propostaRepository.findAll();
        List <PropostaResponseDTO> proposta = PropostaMapper.INSTANCE.convertListEntityToListDto(propostaRepository.findAll() );
        return proposta;
    }

    public PropostaResponseDTO CriarProposta(PropostaRequestDTO propostaRequestDTO) {

        Proposta proposta = PropostaMapper.INSTANCE.convertDtoToProposta(propostaRequestDTO);
        propostaRepository.save(proposta);
        return PropostaMapper.INSTANCE.convertEntityToDTO(proposta);
    }
}

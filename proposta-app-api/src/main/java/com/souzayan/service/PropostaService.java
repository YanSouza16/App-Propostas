package com.souzayan.service;

import com.souzayan.DTO.PropostaRequestDTO;
import com.souzayan.DTO.PropostaResponseDTO;
import com.souzayan.entity.Proposta;
import com.souzayan.mapper.PropostaMapper;
import com.souzayan.repository.PropostaRepository;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Iterator;
import java.util.List;

@Service
public class PropostaService {


    private String exchange;

    private PropostaRepository propostaRepository;

    private NotificationService notificationService;

    public PropostaService(@Value("${rabbitmq.propostapendente.exchange}") String exchange, PropostaRepository propostaRepository, NotificationService notificationService) {
        this.exchange = exchange;
        this.propostaRepository = propostaRepository;
        this.notificationService = notificationService;
    }

    public List<PropostaResponseDTO> findAll() {
        //  Iterable<Proposta> lista = propostaRepository.findAll();
        List<PropostaResponseDTO> proposta = PropostaMapper.INSTANCE.convertListEntityToListDto(propostaRepository.findAll());
        return proposta;
    }

    public PropostaResponseDTO CriarProposta(PropostaRequestDTO propostaRequestDTO) {

        Proposta proposta = PropostaMapper.INSTANCE.convertDtoToProposta(propostaRequestDTO);
        propostaRepository.save(proposta);
        PropostaResponseDTO response = PropostaMapper.INSTANCE.convertEntityToDTO(proposta);
        notificarRabbitMq(proposta);
        return response;
    }

    public void notificarRabbitMq(Proposta proposta) {
    try{
        notificationService.notificar(proposta, exchange);
    }catch(RuntimeException ex){
      proposta.setIntegrada(false);
      propostaRepository.save(proposta);
        }

    }
}

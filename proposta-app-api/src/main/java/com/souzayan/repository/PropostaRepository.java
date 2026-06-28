package com.souzayan.repository;

import com.souzayan.entity.Proposta;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PropostaRepository extends CrudRepository <Proposta, Long > {


}

package br.com.escola.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import br.com.escola.domain.Aula;

@Repository
public interface AulaRepository extends CrudRepository<Aula, Long>{

}


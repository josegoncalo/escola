package br.com.escola.repository;

import java.util.List;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import br.com.escola.domain.Curso;
import br.com.escola.enums.Modalidade;

@Repository 
public interface CursoRepository extends CrudRepository<Curso, Long>{
    List<Curso> findByModalidade(Modalidade modalidade);


}


package br.com.escola.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.escola.domain.Aula;
import br.com.escola.repository.AulaRepository;

@Service
public class AulaService {
	@Autowired
	private AulaRepository aulaRepository;
	
	public Aula save(Aula aula) {
		return aulaRepository.save(aula);
	}	
	public List<Aula> findAll(){
		return (List<Aula>) aulaRepository.findAll();
	}	
	public Optional<Aula> findById(Long id) {
		return aulaRepository.findById(id);
	}	
	public Aula update(Aula aula) {
		return aulaRepository.save(aula);
	}	
	public void deleteById(Long id) {
		aulaRepository.deleteById(id);		
	}
}


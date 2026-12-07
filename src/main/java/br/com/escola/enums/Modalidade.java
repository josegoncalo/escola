package br.com.escola.enums;

public enum Modalidade {
	PRESENCIAL("Presencial"),EAD("Ensino a Distância"),HIBRIDO("Híbrido");
	
	private String descricao;
	Modalidade(String descricao){
		this.descricao = descricao;
	}

	public String getDescricao() {
		return descricao;
	}
}



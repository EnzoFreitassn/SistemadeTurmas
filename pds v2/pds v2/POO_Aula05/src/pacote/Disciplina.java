package pacote;

public class Disciplina {

	String nome;
	String codigo;
	int cargaHoraria;
	Disciplina[] preRequisitos;

	public Disciplina(String nome, String codigo, int cargaHoraria, Disciplina[] preRequisitos) {
		this.nome = nome;
		this.codigo = codigo;
		this.cargaHoraria = cargaHoraria;
		this.preRequisitos = preRequisitos;
	}


	public String getNome() { return nome; }
	public String getCodigo() { return codigo; }
	public int getCargaHoraria() { return cargaHoraria; }
	public Disciplina[] getPreRequisitos() { return preRequisitos; }

	@Override
	public String toString() {
		return (codigo != null && !codigo.isEmpty())
				? String.format("%s (%s)", nome, codigo)
				: nome;
	}
}
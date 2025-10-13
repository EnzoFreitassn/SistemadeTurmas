package pacote;

public class Curso {

	String nome;
	int codigo;
	Disciplina[] disciplinas;


	public Curso(String nome, Disciplina[] disciplinas) {
		this.nome = nome;
		this.disciplinas = disciplinas;
	}

	public Curso(String nome, int codigo, Disciplina[] disciplinas) {
		this.nome = nome;
		this.codigo = codigo;
		this.disciplinas = disciplinas;
	}

	public String getNome() { return nome; }
	public int getCodigo() { return codigo; }
	public Disciplina[] getDisciplinas() { return disciplinas; }

	@Override
	public String toString() {
		int qtd = (disciplinas != null ? disciplinas.length : 0);
		return (codigo != 0)
				? String.format("%s (cód. %d) — %d disciplinas", nome, codigo, qtd)
				: String.format("%s — %d disciplinas", nome, qtd);
	}
}
package pacote;

public class Aluno {

	int matricula;
	String nome;
	String cpf;
	Curso curso;

	public Aluno(int matricula, String nome, String cpf, Curso curso) {
		this.matricula = matricula;
		this.nome = nome;
		this.cpf = cpf;
		this.curso = curso;
	}

	
	public int getMatricula() { return matricula; }
	public String getNome() { return nome; }
	public String getCpf() { return cpf; }
	public Curso getCurso() { return curso; }
	public void setCurso(Curso curso) { this.curso = curso; }

	@Override
	public String toString() {
		String cursoNome = (curso != null ? curso.getNome() : "—");
		return String.format("%s (matrícula: %d) | Curso: %s", nome, matricula, cursoNome);
	}
}
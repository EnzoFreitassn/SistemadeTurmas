package pacote;

public class Turma {

	int codigoTurma;
	Disciplina disciplina;
	int capacidade;
	int qtdMatriculados;
	String horario;
	int ano;
	int semestre;

	public Turma(int codigoTurma, Disciplina disciplina, int capacidade,
				 String horario, int ano, int semestre) {
		this.codigoTurma = codigoTurma;
		this.disciplina = disciplina;
		this.capacidade = capacidade;
		this.horario = horario;
		this.ano = ano;
		this.semestre = semestre;
		this.qtdMatriculados = 0;
	}

	public int getCodigoTurma() { return codigoTurma; }
	public Disciplina getDisciplina() { return disciplina; }
	public int getCapacidade() { return capacidade; }
	public int getQtdMatriculados() { return qtdMatriculados; }
	public String getHorario() { return horario; }
	public int getAno() { return ano; }
	public int getSemestre() { return semestre; }
	public void setQtdMatriculados(int v) { this.qtdMatriculados = v; }

	@Override
	public String toString() {
		String nomeDisc = (disciplina != null ? disciplina.getNome() : "—");
		return String.format("Turma %d | Disciplina: %s | Vagas: %d/%d | Horário: %s | %d.%d",
				codigoTurma, nomeDisc, qtdMatriculados, capacidade, horario, ano, semestre);
	}
}
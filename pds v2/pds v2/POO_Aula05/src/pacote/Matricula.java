package pacote;

public class Matricula {

	Aluno aluno;
	Turma turma;
	boolean consolidado;
	double media;
	double frequencia;

	public Matricula(Aluno aluno, Turma turma) {
		this.aluno = aluno;
		this.turma = turma;
		this.consolidado = false;
		this.media = 0.0;
		this.frequencia = 0.0;
	}

	public void consolidarMatricula(double media, double frequencia) {
		this.media = media;
		this.frequencia = frequencia;
		this.consolidado = true;
	}

	public boolean aprovado() {
		return (this.consolidado && this.media >= 7.0 && this.frequencia >= 75.0);
	}


	public Aluno getAluno() { return aluno; }
	public Turma getTurma() { return turma; }
	public boolean isConsolidado() { return consolidado; }
	public double getMedia() { return media; }
	public double getFrequencia() { return frequencia; }

	@Override
	public String toString() {
		String nomeAluno = (aluno != null ? aluno.getNome() : "—");
		String nomeDisc = (turma != null && turma.getDisciplina() != null
				? turma.getDisciplina().getNome() : "—");
		return String.format("Aluno: %s | Disciplina: %s | Média: %.1f | Freq: %.1f%% %s",
				nomeAluno, nomeDisc, media, frequencia, (aprovado() ? "(Aprovado)" : ""));
	}
}
package pacote;

import java.util.Scanner;

public class Principal {

	static Aluno[] alunos;
	static Disciplina[] disciplinas;
	static Turma[] turmas;
	static Curso[] cursos;
	static Matricula[] matriculas;

	public static void carregarDadosIniciais() {
		
		Disciplina d1 = new Disciplina("Cálculo 1", "MAT140", 90, null);
		Disciplina d2 = new Disciplina("Programação 1", "CIC100", 90, null);
		Disciplina d3 = new Disciplina("Estrutura de Dados", "CIC101", 90, new Disciplina[]{d2}); // Pré-requisito: Programação 1
		Disciplina d4 = new Disciplina("Física 1", "FIS123", 60, null);
		disciplinas = new Disciplina[]{d1, d2, d3, d4};

		
		Curso c1 = new Curso("Ciência da Computação", 1, new Disciplina[]{d1, d2, d3});
		Curso c2 = new Curso("Engenharia Civil", 2, new Disciplina[]{d1, d4});
		cursos = new Curso[]{c1, c2};

		
		Aluno a1 = new Aluno(202401, "João Silva", "111.111.111-11", c1);
		Aluno a2 = new Aluno(202402, "Maria Souza", "222.222.222-22", c1);
		Aluno a3 = new Aluno(202403, "Pedro Costa", "333.333.333-33", c2);
		alunos = new Aluno[]{a1, a2, a3};

		
		Turma t1 = new Turma(101, d1, 40, "Seg/Qua 08:00-10:00", 2024, 1);
		Turma t2 = new Turma(102, d2, 35, "Ter/Qui 10:00-12:00", 2024, 1);
		Turma t3 = new Turma(103, d3, 35, "Ter/Qui 14:00-16:00", 2024, 1);
		Turma t4 = new Turma(104, d4, 50, "Sex 08:00-12:00", 2024, 1);
		turmas = new Turma[]{t1, t2, t3, t4};

		
		Matricula m1 = new Matricula(a2, t2);
		m1.consolidarMatricula(8.5, 90.0); 
		matriculas = new Matricula[]{m1};
		t2.setQtdMatriculados(1); 
	}


	public static Matricula realizaMatricula(Aluno aluno, Turma turma) {
		boolean flag = false;

		for (int i = 0; i < aluno.curso.disciplinas.length; i++) {
			if (turma.disciplina.equals(aluno.curso.disciplinas[i])) {
				flag = true;
				break;
			}
		}
		if (!flag) {
			System.out.println("[ERRO] A disciplina não pertence ao curso do aluno!");
			return null;
		}

		
		if (turma.capacidade == turma.qtdMatriculados) {
			System.out.println("[ERRO] A turma está lotada!");
			return null;
		}

		
		if (matriculas != null) {
			for (Matricula m : matriculas) {
				if (m != null && m.getAluno().equals(aluno) && m.getTurma().equals(turma)) {
					System.out.println("[ERRO] O aluno já está matriculado nesta turma.");
					return null;
				}
			}
		}

		
		if (turma.disciplina.preRequisitos != null) {
			for (Disciplina disciplina : turma.disciplina.preRequisitos) {
				flag = false;

				if (matriculas != null) {
					for (Matricula m : matriculas) {
						if (m != null
								&& m.aluno.equals(aluno)
								&& m.turma != null
								&& m.turma.disciplina != null
								&& m.turma.disciplina.equals(disciplina)
								&& m.aprovado()) {
							flag = true;
							break;
						}
					}
				}

				if (!flag) {
					System.out.println("[ERRO] O aluno não cursou o pré-requisito: " + disciplina.nome);
					return null;
				}
			}
		}

		System.out.println("A matricula foi concluida!");
		turma.qtdMatriculados++;
		return new Matricula(aluno, turma);
	}


	public static void main(String[] args) {
		
		alunos = new Aluno[0];
		turmas = new Turma[0];
		disciplinas = new Disciplina[0];
		cursos = new Curso[0];
		matriculas = new Matricula[0];

		
		carregarDadosIniciais();
		System.out.println("[AVISO] Dados de exemplo carregados.");
	

		Scanner sc = new Scanner(System.in);

		while (true) {
			System.out.println("\n=== Sistema de Matrículas ===");
			System.out.println("1) Listar alunos");
			System.out.println("2) Listar turmas (todas)");
			System.out.println("3) Realizar matrícula");
			System.out.println("4) Cadastrar novo aluno");
			System.out.println("5) Listar turmas por curso");
			System.out.println("0) Sair");
			System.out.print("Escolha: ");

			String op = sc.nextLine().trim();

			if ("0".equals(op)) {
				System.out.println("Encerrando...");
				break;
			}

			switch (op) {
				case "1": {
					listarAlunos();
					break;
				}
				case "2": {
					listarTurmas();
					break;
				}
				case "3": {
					if (alunos.length == 0 || turmas.length == 0) {
						System.out.println("[ERRO] Carregue os dados (alunos e turmas) antes.");
						break;
					}
					listarAlunos();
					System.out.print("Índice do aluno: ");
					int idxAluno = lerIntSeguro(sc);
					if (idxAluno < 0 || idxAluno >= alunos.length) {
						System.out.println("[ERRO] Índice de aluno inválido!");
						break;
					}

					listarTurmas();
					System.out.print("Índice da turma: ");
					int idxTurma = lerIntSeguro(sc);
					if (idxTurma < 0 || idxTurma >= turmas.length) {
						System.out.println("[ERRO] Índice de turma inválido!");
						break;
					}

					Matricula novaMatricula = realizaMatricula(alunos[idxAluno], turmas[idxTurma]);
					if (novaMatricula != null) {
						matriculas = appendMatricula(matriculas, novaMatricula);
					}
					break;
				}
				case "4": {
					if (cursos == null || cursos.length == 0) {
						System.out.println("[ERRO] Nenhum curso cadastrado.");
						break;
					}
					System.out.print("Matrícula (número): ");
					int matricula = lerIntSeguro(sc);

					System.out.print("Nome: ");
					String nome = sc.nextLine().trim();

					System.out.print("CPF: ");
					String cpf = sc.nextLine().trim();

					listarCursos();
					System.out.print("Índice do curso: ");
					int idxCurso = lerIntSeguro(sc);
					if (idxCurso < 0 || idxCurso >= cursos.length) {
						System.out.println("[ERRO] Índice de curso inválido!");
						break;
					}
					Curso cursoSel = cursos[idxCurso];

					Aluno novo = new Aluno(matricula, nome, cpf, cursoSel);
					alunos = appendAluno(alunos, novo);
					System.out.printf("Aluno %s cadastrado no curso %s!%n", nome, cursoSel.nome);
					break;
				}
				case "5": {
					if (cursos == null || cursos.length == 0) {
						System.out.println("[ERRO] Nenhum curso cadastrado.");
						break;
					}
					listarCursos();
					System.out.print("Índice do curso: ");
					int idxCurso = lerIntSeguro(sc);
					if (idxCurso < 0 || idxCurso >= cursos.length) {
						System.out.println("[ERRO] Índice de curso inválido!");
						break;
					}
					listarTurmasDeCurso(cursos[idxCurso]);
					break;
				}
				default:
					System.out.println("[ERRO] Opção inválida.");
			}
		}

		sc.close();
	}


	static void listarAlunos() {
		System.out.println("\n-- Alunos --");
		if (alunos == null || alunos.length == 0) {
			System.out.println("(vazio)");
			return;
		}
		for (int i = 0; i < alunos.length; i++) {
			String cursoNome = (alunos[i].curso != null ? alunos[i].curso.nome : "—");
			System.out.printf("%d) %s (matrícula: %d) | curso: %s%n",
					i, alunos[i].nome, alunos[i].matricula, cursoNome);
		}
	}

	static void listarTurmas() {
		System.out.println("\n-- Turmas --");
		if (turmas == null || turmas.length == 0) {
			System.out.println("(vazio)");
			return;
		}
		for (int i = 0; i < turmas.length; i++) {
			String discNome = (turmas[i].disciplina != null ? turmas[i].disciplina.nome : "—");
			String horario = (turmas[i].horario != null ? turmas[i].horario : "—");
			System.out.printf("%d) Turma %d | Disciplina: %s | Vagas: %d/%d | Horário: %s | %d.%d%n",
					i,
					turmas[i].codigoTurma,
					discNome,
					turmas[i].qtdMatriculados,
					turmas[i].capacidade,
					horario,
					turmas[i].ano,
					turmas[i].semestre);
		}
	}

	static void listarCursos() {
		System.out.println("\n-- Cursos --");
		if (cursos == null || cursos.length == 0) {
			System.out.println("(vazio)");
			return;
		}
		for (int i = 0; i < cursos.length; i++) {
			int qtdDisc = (cursos[i].disciplinas != null ? cursos[i].disciplinas.length : 0);
			System.out.printf("%d) %s | %d disciplinas%n", i, cursos[i].nome, qtdDisc);
		}
	}

	static void listarTurmasDeCurso(Curso curso) {
		System.out.printf("%n-- Turmas do curso: %s --%n", curso.nome);
		if (turmas == null || turmas.length == 0) {
			System.out.println("(vazio)");
			return;
		}
		int count = 0;
		for (int i = 0; i < turmas.length; i++) {
			Disciplina d = turmas[i].disciplina;
			if (d != null && pertenceAoCurso(d, curso)) {
				count++;
				String discNome = d.nome != null ? d.nome : "—";
				String horario = turmas[i].horario != null ? turmas[i].horario : "—";
				System.out.printf("%d) Turma %d | Disciplina: %s | Vagas: %d/%d | Horário: %s | %d.%d%n",
						i,
						turmas[i].codigoTurma,
						discNome,
						turmas[i].qtdMatriculados,
						turmas[i].capacidade,
						horario,
						turmas[i].ano,
						turmas[i].semestre);
			}
		}
		if (count == 0) System.out.println("(nenhuma turma para este curso)");
	}

	static boolean pertenceAoCurso(Disciplina d, Curso curso) {
		if (curso == null || curso.disciplinas == null) return false;
		for (Disciplina dd : curso.disciplinas) {
			if (d.equals(dd)) return true;
		}
		return false;
	}

	static Aluno[] appendAluno(Aluno[] base, Aluno novo) {
		if (base == null) return new Aluno[]{ novo };
		Aluno[] r = new Aluno[base.length + 1];
		System.arraycopy(base, 0, r, 0, base.length);
		r[base.length] = novo;
		return r;
	}

	static Matricula[] appendMatricula(Matricula[] base, Matricula nova) {
		if (base == null) return new Matricula[]{ nova };
		Matricula[] r = new Matricula[base.length + 1];
		System.arraycopy(base, 0, r, 0, base.length);
		r[base.length] = nova;
		return r;
	}


	static int lerIntSeguro(Scanner sc) {
		while (true) {
			String s = sc.nextLine().trim();
			try {
				return Integer.parseInt(s);
			} catch (NumberFormatException e) {
				System.out.print("Digite um número válido: ");
			}
		}
	}
}
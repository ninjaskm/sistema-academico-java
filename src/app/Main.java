package app;

import pessoas.Professor;
import pessoas.Aluno;
import academico.*;
import matricula.Matricula;
import excecoes.*;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args)throws TempoEstudadoInsuficienteException {
    	List<pessoas.Pessoa> pessoas = new ArrayList<>();


    	
        Professor professor1 = new Professor("Carlos", "35", "Programação","Carlos1@email.com","1234");


        
        Curso curso1 = professor1.criarCurso("POO");
        


        Aula a1 = professor1.criarAula("Abstração",1800);
        curso1.adicionarAula(a1);
        Aula a2 = professor1.criarAula("Polimorfismo");
        curso1.adicionarAula(a2);
        

        
        Aluno aluno1 = new Aluno("Marcos", "20" ,"Marcos3000@email.com");
        


        Matricula matricula1 = curso1.matricularAluno(aluno1);
        aluno1.adicionarMatricula(matricula1);
        

        
        System.out.println("--- Professor ---");
        System.out.println("Nome: " + professor1.getNome());
        System.out.println("Matéria: " + professor1.getMateria());
        
        System.out.println("Curso criado: " + curso1.getNomeCurso());
        System.out.println("Aulas do curso: " + curso1.getAulas());
        System.out.println("Matriculas: " + curso1.getMatriculas());
      
        System.out.println("\n--- Cursos ---");
        System.out.println("Nome: " + curso1.getNomeCurso());
        System.out.println("Total de aulas: " + curso1.getAulas().size());
        
        System.out.println("\n--- tentativa de concluir aula ---");
        try {
            matricula1.concluirAula(a1, 1800); 
        } catch (TempoEstudadoInsuficienteException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        try {
            matricula1.concluirAula(a2, 2400); 
        } catch (TempoEstudadoInsuficienteException e) {
            System.out.println("Erro: " + e.getMessage());
        }
        

        System.out.println("\n--- Progresso do Curso ---");
        matricula1.exibirProgresso();
        
        pessoas.add(aluno1);
        pessoas.add(professor1);
        System.out.println("\n--- lista de pessoas ---");
        for (pessoas.Pessoa pessoa : pessoas) {
            pessoa.exibirDados();
            
    }
        System.out.println("\n--- Login ---");
        

        if (professor1.autenticar("1234")) {
            System.out.println("Login efetuado!");
        } else {
            System.out.println("Senha incorreta!");
        }
}
    
}

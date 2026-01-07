package main;

import entity.Bootcamp;
import entity.Curso;
import entity.Dev;
import entity.Mentoria;

import java.time.LocalDate;

public class Main {

    public static void main(String [] args) {

        Curso curso = new Curso();

        curso.setTitulo("Curso de Java");
        curso.setDescricao("Um curso de Java");
        curso.setCargaHoraria(8);


        Mentoria mentoria = new Mentoria();

        mentoria.setTitulo("Mentoria de Java POO");
        mentoria.setDescricao("Uma mentoria de Java POO");
        mentoria.setData(LocalDate.now());
        mentoria.calcularXp();

        Bootcamp bootcamp = new Bootcamp();

        bootcamp.setNome("Bootcamp Java");
        bootcamp.setDescricao("Um Bootcamp de Java");
        bootcamp.getConteudos().add(curso);
        bootcamp.getConteudos().add(mentoria);

        Dev dev = new Dev();

        dev.setNome("Dev1");
        dev.inscreverBootcamp(bootcamp);
        System.out.println("Conteudos inscritos: \n" + dev.getConteudosInscritos());

        dev.progredir();
        dev.progredir();
        System.out.println("Conteudos inscritos: \n" + dev.getConteudosInscritos());
        System.out.println("Conteudos concluídos: \n" + dev.getConteudosConcluidos());
        System.out.println("XP: " + dev.calcularXp());
    }
}
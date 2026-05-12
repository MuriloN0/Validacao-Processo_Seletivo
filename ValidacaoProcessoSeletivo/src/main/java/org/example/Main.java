package org.example;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        String [] candidatos = {"FELIPE", "MARCIA", "JULIA"};
        for (String candidato: candidatos){
            entrandoEmContato(candidato);
        }
    }

    static void entrandoEmContato(String candidato){
        int tentativasRealizadas = 1;
        boolean continuarTentando = true;
        boolean atendeu = false;
        do {
            atendeu = atender();
            continuarTentando = !atendeu;
            if(continuarTentando){
                tentativasRealizadas++;
            } else  {
                System.out.println("Contato realizado com sucesso!");
            }
        } while (continuarTentando  && tentativasRealizadas < 3);
        if(atendeu){
            System.out.println("Conseguimos contatato com " + candidato + "NA" + tentativasRealizadas + "tentativas");
        } else {
            System.out.println("Não conseguimos contato com" + candidato + "Numero de tentativas" + tentativasRealizadas + "realizadas");
        }
    }

    static boolean atender(){
        return new Random().nextInt(3)==1;
    }

    static void selecaoCandidato(){
        String []  candidatos = {"FELIPE", "MARCIA", "JULIA", "PAULO"};
        int candidatosSelecionados = 0;
        int candidatoAtual = 0;
        double salarioAtual = 2000.0;

        while ( candidatosSelecionados < 5 && candidatoAtual < candidatos.length){
            String candidato = candidatos[candidatosSelecionados];
            double salarioPretendido = valorPretendido();
            System.out.println("O candidato" + candidato + "solicitou o salario pretendido no valor de" + salarioPretendido );
            if (salarioAtual >= salarioPretendido){
                System.out.println("O candidato" + candidato + "foi selecionado");
                candidatosSelecionados++;
            }
            candidatoAtual++;
        }

    }

    static double valorPretendido(){
        return ThreadLocalRandom.current().nextDouble(1800, 2200);
    }


    static void impromirSelecionado(){
        String [] candidatos = {"FELIPE", "MARCIA", "JULIA"};
        System.out.println("Imprimir lista de candidatos sleecionados");

//        for (int i = 0; i < candidatos.length; i++){
//            System.out.println("O candidato" + (i+1) + "é o" + candidatos[i]);
//        }

        for (String candidato : candidatos){
            System.out.println("Candidato selecionado foi" + candidato);
        }
    }

    public static void analisarCandidato(double salarioPretendido){
        double salarioBase = 2000.0;
        if (salarioPretendido > salarioBase){
            System.out.println("Ligar para candidato");
        } else if (salarioPretendido == salarioBase){
            System.out.println("Ligar para candidato com contra proposta");
        } else  {
            System.out.println("Aguardando resultados dos demais candidatos");
        }
    }
}
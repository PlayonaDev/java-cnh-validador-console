package br.gov.cnh.validator;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        /*
           Contexto básico sem levar em consideração a estrutura real - Validator - USA
         * TODO: Validador de Habilitação;
         * TODO: Se tem 18+ + Aprovado: Prova Prática e Teórica;
         * TODO: Se é ou não emancipado, SIM apto a realizar provas;
         * */
        System.out.println("Bem-vindo ao CNHValidador: GOV.BR:");
        var scanner = new Scanner(System.in);

        System.out.println("Informe seu nome:");
        var name = scanner.next();

        System.out.println("Informe sua idade:");
        var age = scanner.nextInt();

        System.out.println("Informe você é emacipado:(S/N)");
        var isEmancipated = scanner.next().equalsIgnoreCase("s");

        System.out.println("Aprovado prática:(S/N)");
        var isApproved = scanner.next().equalsIgnoreCase("s");

        boolean isAdult = age >= 18;
        boolean isEligible = (age >= 18 || isEmancipated) && isApproved;

        if(isAdult && isApproved) {
            System.out.printf("%s parabéns pela sua conquista, %s", name, age);
        } else if(isEligible) {
            System.out.printf("%s parabéns você está apto! <3\n\nAtendeu a todos os critérios:\nIdade:%s;\nEmacipado:%s;\nAprovado:%s;", name, age, true, true);
        } else {
            System.out.printf("%s você não atende aos seguintes critérios:\n\nIdade: %s \nEmancipado:%s \nAprovado:%s\n\nTente novamente futuramente.", name, age, isEmancipated, isApproved);
        }
        // var testApproved = (age >= 18 && isApproved) ? "Parabéns você foi aprovado" : "Você não está apto";
    }
}
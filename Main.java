package br.com.fiap.main;
import br.com.fiap.bean.Funcionario;
import br.com.fiap.bean.Garcom;
import br.com.fiap.bean.Gerente;

import javax.swing.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Main {
    public static void main(String[] args) {
        String nome, auxiliar, escolha = "sim";
        float valorHoraTrabalho, gorjeta, bonus;
        LocalDate dataNascimento;
        int opcao;

        while(escolha.equalsIgnoreCase("sim")){
            try {
                auxiliar = JOptionPane.showInputDialog("Qual tipo de funcionário?\n" + "1 - Funcionário\n" + "2 - Garçom\n" + "3 - Gerente");
                opcao = Integer.parseInt(auxiliar);
                switch (opcao) {
                    case 1:
                        Funcionario funcionario = new Funcionario();
                        nome = JOptionPane.showInputDialog("Digite o nome do funcionário:");
                        funcionario.setNome(nome);
                        auxiliar = JOptionPane.showInputDialog("Digite a data de nascimento (dd/MM/yyyy):");
                        dataNascimento = LocalDate.parse(auxiliar, DateTimeFormatter.ofPattern("dd/MM/yyyy"));
                        funcionario.setDataNascimento(dataNascimento);
                        auxiliar = JOptionPane.showInputDialog("Digite o valor por hora:");
                        valorHoraTrabalho = Float.parseFloat(auxiliar);
                        funcionario.setValorHoraTrabalho(valorHoraTrabalho);
                        JOptionPane.showMessageDialog(null, "Nome: " + funcionario.getNome() +
                                "\nData de Nascimento: " + funcionario.getDataNascimento() +
                                "\nIdade: " + funcionario.calcularIdade() +
                                "\nSalário: " + funcionario.calcularSalario());
                        break;
                    case 2:
                        Garcom garcom = new Garcom();
                        nome = JOptionPane.showInputDialog("Digite o nome do funcionário:");
                        garcom.setNome(nome);
                        auxiliar = JOptionPane.showInputDialog("Digite a data de nascimento (dd/MM/yyyy):");
                        dataNascimento = LocalDate.parse(auxiliar, DateTimeFormatter.ofPattern("dd/MM/yyyy"));
                        garcom.setDataNascimento(dataNascimento);
                        auxiliar = JOptionPane.showInputDialog("Digite o valor por hora:");
                        garcom.setValorHoraTrabalho(Float.parseFloat(auxiliar));
                        auxiliar = JOptionPane.showInputDialog("Digite o valor da gorjeta:");
                        garcom.setGorjeta(Float.parseFloat(auxiliar));
                        JOptionPane.showMessageDialog(null, "Nome: " + garcom.getNome() +
                                "\nData de Nascimento: " + garcom.getDataNascimento() +
                                "\nIdade: " + garcom.calcularIdade() +
                                "\nSalário: " + garcom.calcularSalario());
                        break;
                    case 3:
                        Gerente gerente = new Gerente();
                        nome = JOptionPane.showInputDialog("Digite o nome do funcionário:");
                        gerente.setNome(nome);
                        auxiliar = JOptionPane.showInputDialog("Digite a data de nascimento (dd/MM/yyyy):");
                        dataNascimento = LocalDate.parse(auxiliar, DateTimeFormatter.ofPattern("dd/MM/yyyy"));
                        gerente.setDataNascimento(dataNascimento);
                        auxiliar = JOptionPane.showInputDialog("Digite o valor por hora:");
                        gerente.setValorHoraTrabalho(Float.parseFloat(auxiliar));
                        auxiliar = JOptionPane.showInputDialog("Digite o valor do bônus:");
                        gerente.setBonus(Float.parseFloat(auxiliar));
                        JOptionPane.showMessageDialog(null, "Nome: " + gerente.getNome() +
                                "\nData de Nascimento: " + gerente.getDataNascimento() +
                                "\nIdade: " + gerente.calcularIdade() +
                                "\nSalário: " + gerente.calcularSalario());
                        break;
                    default:
                        throw new Exception("Escolha incorreta");
                }
                escolha = JOptionPane.showInputDialog("Deseja continuar?");
            }catch (Exception e){
                JOptionPane.showMessageDialog(null, e.getMessage());
            }
        }
        JOptionPane.showMessageDialog(null, "Fim de programa. Volte sempre!");
    }
}
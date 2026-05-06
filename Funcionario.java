package br.com.fiap.bean;

import javax.swing.*;
import java.time.LocalDate;
import java.time.Period;

public class Funcionario {
    private String nome;
    private LocalDate dataNascimento;
    private float valorHoraTrabalho;

    public Funcionario(){}

    public Funcionario(String nome, LocalDate dataNascimento, float valorHoraTrabalho){
        this.nome = nome;
        this.dataNascimento = dataNascimento;
        this.valorHoraTrabalho = valorHoraTrabalho;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(LocalDate dataNascimento) {
        LocalDate minima = LocalDate.of(1900, 1, 1);
        LocalDate hoje = LocalDate.now();
        if (dataNascimento.isBefore(minima) || dataNascimento.isAfter(hoje)) {
            JOptionPane.showMessageDialog(null, "A data deve estar entre 01/01/1900 e hoje.");
        } else {
            this.dataNascimento = dataNascimento;
        }
    }

    public float getValorHoraTrabalho() {
        return valorHoraTrabalho;
    }

    public void setValorHoraTrabalho(float valorHoraTrabalho) {
        this.valorHoraTrabalho = valorHoraTrabalho;
    }

    public float calcularSalario(){
        return ((valorHoraTrabalho * 40) * 4);
    }

    public int calcularIdade(){
        return Period.between(dataNascimento, LocalDate.now()).getYears();
    }
}

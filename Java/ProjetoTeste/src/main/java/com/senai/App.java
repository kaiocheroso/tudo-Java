package com.senai;
import com.google.gson.Gson;

public class App {
    static void main(String[] args) {
        Pessoa p1 = new Pessoa ("Maria", 18);
        Gson gson = new Gson();
        String json = gson.toJson(p1);
        System.out.println(json);
    }
    static class Pessoa{
        String nome;
        int idade;

        public Pessoa(String nome, int idade){
            this.nome = nome;
            this.idade = idade;
        }
    }
}

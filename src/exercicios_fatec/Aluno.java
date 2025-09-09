/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package exercicios_fatec;

/**
 *
 * @author 2830482411047
 */
public class Aluno {
    public String nome;
    public int idade;
    public String curso;
    public Aluno(String nome, int idade, String curso){
        this.nome = nome;
        this.idade = idade;
        this.curso = curso;
    }

 public Object[] obterDados() {
        return new Object[] {nome, idade,curso};
    }
 
  
}
    


package org.example.atividadeavaliativajavafx;

public class Usuario {
    private String nome, email, IMC;

    public Usuario(String nome, String email, double IMC){
        this.nome = nome;
        this.email = email;
        if(IMC < 18.5){
            this.IMC = String.format("%.1f", IMC) + " (Magreza)";

        }else{
            if(IMC < 25){
                this.IMC = String.format("%.1f", IMC) + " (Normal)";

            }else{
                if(IMC < 30){
                    this.IMC = String.format("%.1f", IMC) + " (Sobrepeso)";

                }else{
                    this.IMC = String.format("%.1f", IMC) + " (Obesidade)";

                }
            }
        }

    }

    public String getNome(){
        return nome;

    }

    public String getEmail(){
        return email;

    }

    public String getIMC(){
        return IMC;

    }


}

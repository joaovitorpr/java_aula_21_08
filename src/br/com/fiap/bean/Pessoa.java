package br.com.fiap.bean;

import java.io.*;

public class Pessoa {
    //Atributos
    private String codigo;
    private String nome;
    private String email;

    //Construtor
    public Pessoa(){}

    //getters e setters
    public String getCodigo() {
        return codigo;
    }
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    //metodos
    public Pessoa ler(String path) throws IOException {
        BufferedReader br = new BufferedReader(new FileReader(path + "/" + codigo + ".txt"));
        codigo = br.readLine(); //Metodo readline = lê uma linha inteira e pula de linha. Cada leitura preenche o atributo.
        nome = br.readLine();
        email = br.readLine();
        br.close();
        return this;
    }

    public String gravar(String path){
        try {
            File dir = new File(path);
            if (!dir.exists()){
                dir.mkdir(); //Comando para criar pastas
            }
            PrintWriter pw = new PrintWriter(path + "/" + codigo + ".txt");
            pw.println(codigo); //para escrever e pular de linha
            pw.println(nome);
            pw.println(email);
            pw.flush(); //descarrega tudo que foi escrito e salvo na memoria.
            pw.close(); //fecha o objeto no sistema.
            return "Arquivo gravado com sucesso";

        } catch (IOException e) {
            return "Falha ao gravar arquivo: " + e.getMessage();
        }
    }
}

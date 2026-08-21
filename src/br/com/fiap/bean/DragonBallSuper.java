package br.com.fiap.bean;

import java.io.*;

public class DragonBallSuper implements DBSuper{
    private String nome;
    private Integer KI;
    private Integer Tecnicas;
    private Integer Velocidade;
    private Integer Transformacoes;
    public DragonBallSuper() {
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public Integer getKI() {
        return KI;
    }
    public void setKI(Integer KI) {
        this.KI = KI;
    }
    public Integer getTecnicas() {
        return Tecnicas;
    }
    public void setTecnicas(Integer tecnicas) {
        Tecnicas = tecnicas;
    }
    public Integer getVelocidade() {
        return Velocidade;
    }
    public void setVelocidade(Integer velocidade) {
        Velocidade = velocidade;
    }
    public Integer getTransformacoes() {
        return Transformacoes;
    }
    public void setTransformacoes(Integer transformacoes) {
        Transformacoes = transformacoes;
    }

    public DragonBallSuper ler(String path) throws IOException {
        BufferedReader br = new BufferedReader(new FileReader(path + "/" + nome + ".txt"));
        nome = br.readLine();
        KI = Integer.valueOf(br.readLine());
        Tecnicas = Integer.valueOf(br.readLine());
        Velocidade = Integer.valueOf(br.readLine());
        Transformacoes = Integer.valueOf(br.readLine());
        br.close();
        return this;
    }

    @Override
    public String gravar(String path) {
        try {
            File dir = new File(path);
            if (!dir.exists()) {
                dir.mkdir();
            }
            PrintWriter pw = new PrintWriter(path + "/" + nome + ".txt");
            pw.println(nome);
            pw.println(KI);
            pw.println(Tecnicas);
            pw.println(Velocidade);
            pw.println(Transformacoes);

            pw.flush();
            pw.close();
            return "Arquivo gravado com sucesso";
        } catch (IOException e) {
            return "Falha ao gravar arquivo: " + e.getMessage();
        }

    }
}

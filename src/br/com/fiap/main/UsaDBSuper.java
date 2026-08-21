package br.com.fiap.main;

import br.com.fiap.bean.DragonBallSuper;

import javax.swing.*;
import java.io.IOException;

public class UsaDBSuper {
    static void main() {
        String nome, path;
        int KI, Tecnicas, Velocidade, Transformacoes, opcao;
        do {
            try {
                opcao = Integer.parseInt(JOptionPane.showInputDialog("Escolha\n1.Cadastrar\n2.Consultar"));
                path = JOptionPane.showInputDialog("Digite o caminho completo da pasta");
                DragonBallSuper dbs = new DragonBallSuper();
                switch (opcao) {
                    case 1:
                        nome = JOptionPane.showInputDialog("Digite o nome do personagem");
                        KI = Integer.parseInt(JOptionPane.showInputDialog("Informe a quantidade de KI"));
                        Tecnicas = Integer.parseInt(JOptionPane.showInputDialog("Digite a quantidade de tecnicas"));
                        Velocidade = Integer.parseInt(JOptionPane.showInputDialog("Digite a velocidade do personagem"));
                        Transformacoes = Integer.parseInt(JOptionPane.showInputDialog("Digite a quantidade de transformações do personagem"));
                        dbs.setNome(nome);
                        dbs.setKI(KI);
                        dbs.setTecnicas(Tecnicas);
                        dbs.setVelocidade(Velocidade);
                        dbs.setTransformacoes(Transformacoes);
                        JOptionPane.showMessageDialog(null, dbs.gravar(path));
                        break;
                    case 2:
                        nome = JOptionPane.showInputDialog("Digite o nome do personagem");
                        dbs.setNome(nome);
                        dbs = dbs.ler(path);

                        JOptionPane.showMessageDialog(null,
                                "Exibindo Dados do personagem"
                                        + "\nCaminho: " + path
                                        + "\nNome: " + dbs.getNome()
                                        + "\nKI: " + dbs.getKI()
                                        + "\nTécnicas: " + dbs.getTecnicas()
                                        + "\nVelocidade: " + dbs.getVelocidade()
                                        + "\nTransformações: " + dbs.getTransformacoes()
                        );
                        break;
                    default:
                        JOptionPane.showMessageDialog(null, "Tem essa opcao ai nao apelão");
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Erro de conversão: " + e.getMessage());
            } catch (IOException e) {
                JOptionPane.showMessageDialog(null, "Erro ao acessar arquivo: " + e.getMessage());
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Erro: " + e.getMessage());
            }
        } while (JOptionPane.showConfirmDialog(null, "Deseja Continuar?",
                "Atencao", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE) == 0);
        JOptionPane.showMessageDialog(null, "Fim de Programa");
    }
}
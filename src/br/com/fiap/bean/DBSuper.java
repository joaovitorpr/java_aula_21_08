package br.com.fiap.bean;

import java.io.IOException;

public interface DBSuper {
    public DragonBallSuper ler(String path) throws IOException;
    public String gravar(String path);
}

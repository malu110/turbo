package br.unitins.tp1.service;

import jakarta.enterprise.context.ApplicationScoped;
import org.mindrot.jbcrypt.BCrypt;

@ApplicationScoped
public class HashService {

    public String bcrypt(String valor) {
        return BCrypt.hashpw(valor, BCrypt.gensalt());
    }

    public boolean verificarBcrypt(String valor, String hash) {
        return BCrypt.checkpw(valor, hash);
    }
}
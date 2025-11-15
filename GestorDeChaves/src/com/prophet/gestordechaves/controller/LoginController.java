package com.prophet.gestordechaves.controller;

import com.prophet.gestordechaves.dao.UsuarioDAO;
import com.prophet.gestordechaves.model.Usuario;

public class LoginController {

    private UsuarioDAO usuarioDAO;

    public LoginController() {
        this.usuarioDAO = new UsuarioDAO();
    }

    public Usuario autenticar(String email, String senha) {
        return usuarioDAO.autenticar(email, senha);
    }
}

package study.lovers.api.project.service;

import study.lovers.api.project.model.User;

public interface IUserService {

    public User autenticar(String email, String senhaDigitada);
}

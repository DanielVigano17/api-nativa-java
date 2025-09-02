package study.lovers.api.project.service;

import org.springframework.stereotype.Service;
import study.lovers.api.project.model.User;
import study.lovers.api.project.repository.UserRepository;

import java.util.Optional;

@Service
public class UserService implements IUserService {

    private final UserRepository usuarioRepository;

    public UserService(UserRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public User autenticar(String email, String senhaDigitada) {
        Optional<User> usuarioOptional = usuarioRepository.findByEmail(email);

        if (usuarioOptional.isPresent()) {
            User usuario = usuarioOptional.get();

            if (usuario.getPassword().equals(senhaDigitada)) {
                return usuario;
            }
        }

        return null;
    }

}

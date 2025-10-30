package service;

import model.User;

public interface AuthService {
    User register(User user);
    String login(String username, String password);
}

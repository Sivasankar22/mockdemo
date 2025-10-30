
package service;

import model.User;

public interface AuthService_jwt {
    User register(User user);
    String login(String username, String password);
}

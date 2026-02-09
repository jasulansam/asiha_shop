package service;

import entity.User;
import repository.UserRepository;

public class Authorization {
    private UserRepository repo = new UserRepository();

    public User login(String name, String password) {
        return repo.login(name, password);
    }
}
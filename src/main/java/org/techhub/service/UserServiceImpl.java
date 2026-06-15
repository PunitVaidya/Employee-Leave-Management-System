package org.techhub.service;

import java.util.ArrayList;

import org.techhub.model.UserModel;
import org.techhub.repository.UserRepository;
import org.techhub.repository.UserRepositoryImpl;

public class UserServiceImpl
implements UserService {

    UserRepository repository =
    new UserRepositoryImpl();

    @Override
    public ArrayList<UserModel> getAllEmployees() {

        return repository.getAllEmployees();
    }

    @Override
    public boolean deleteEmployee(int id) {

        if(id <= 0) {

            return false;
        }

        return repository.deleteEmployee(id);
    }
    @Override
    public UserModel loginUser(
            String email,
            String password) {

        if(email == null ||
           email.isEmpty()) {

            return null;
        }

        if(password == null ||
           password.isEmpty()) {

            return null;
        }

        return repository.loginUser(
               email,
               password);
    }
    @Override
    public boolean registerUser(
            UserModel model) {

        if(model.getName() == null ||
           model.getName().isEmpty()) {

            return false;
        }

        if(model.getEmail() == null ||
           model.getEmail().isEmpty()) {

            return false;
        }

        if(model.getPassword() == null ||
           model.getPassword().isEmpty()) {

            return false;
        }

        if(model.getRole() == null ||
           model.getRole().isEmpty()) {

            return false;
        }

        return repository.registerUser(model);
    }
}
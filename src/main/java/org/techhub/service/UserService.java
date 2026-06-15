package org.techhub.service;

import java.util.ArrayList;
import org.techhub.model.UserModel;

public interface UserService {

    public ArrayList<UserModel> getAllEmployees();
    public boolean deleteEmployee(int id);
    public UserModel loginUser(String email,String password);
    public boolean registerUser(UserModel model);
    
}
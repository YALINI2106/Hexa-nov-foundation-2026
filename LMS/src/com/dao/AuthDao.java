package com.dao;

import com.enums.Role;
import com.exception.InvalidCredentialsException;
import com.model.Learner;

public interface AuthDao {

    // if the method does not give you what u desire, just throw the exception
    Role login(String username, String password) throws InvalidCredentialsException;
    int getUserId(String username);


    void signUp(Learner learner);
}
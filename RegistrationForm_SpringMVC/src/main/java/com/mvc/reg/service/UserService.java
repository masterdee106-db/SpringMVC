package com.mvc.reg.service;

import com.mvc.reg.dao.UserDao;
import com.mvc.reg.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
@Service
public class UserService {
    @Autowired
    private UserDao userDao;
    public int createUser(User user){
        return  this.userDao.saveUser(user);
    }
}

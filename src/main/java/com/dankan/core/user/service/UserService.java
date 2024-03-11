package com.dankan.core.user.service;

import com.dankan.core.user.entity.User;

import java.util.ArrayList;
import java.util.HashMap;

public interface UserService {
    void join(User user);
    User findUser(String uid);
    ArrayList<HashMap<String, Object>> findUsers(HashMap<String, String> param);
    void deleteUser(String uid);
    int editUser(String uid, User user);
}

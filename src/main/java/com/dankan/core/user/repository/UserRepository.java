package com.dankan.core.user.repository;

import com.dankan.core.user.entity.User;

import java.util.ArrayList;
import java.util.HashMap;

public interface UserRepository {
    void save(User user);
    User findById(String uid);
    ArrayList<HashMap<String, Object>> findUsers(HashMap<String, String> param);
    int update(String uid, User user);
    void deleteById(String uid);



}
package com.dankan.core.user.service;

import com.dankan.core.univ.entity.Univ;
import com.dankan.core.user.entity.User;
import com.dankan.core.user.repository.MyBatisUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;

@Service
public class UserServiceImpl implements UserService{

    @Autowired
    MyBatisUserRepository repository;

    @Override
    public void join(User user) {
        repository.save(user);
    }

    @Override
    public User findUser(String id) {
        return repository.findById(id);
    }

    public User findUserKakao(String id) {
        return repository.findKakaoById(id);
    }

    @Override
    public ArrayList<HashMap<String, Object>> findUsers(HashMap<String, String> param) {
        return repository.findUsers(param);
    }

    @Override
    public void deleteUser(String uid) {
        repository.deleteById(uid);
    }

    public void stopUser(HashMap<String,  String> param){
        repository.stopUser(param);
    }

    @Override
    public int editUser(String uid, User user) {
        return 0;
    }
    public void editUserUniv(HashMap<String,  String> param){
        repository.updateUerUniv(param);
    }

    public void incrementPoint(HashMap<String,  String> param){
        repository.incrementPoint(param);
    }

    public void decrementPoint(HashMap<String,  String> param){
        repository.decrementPoint(param);
    }

    public Univ findUniv(String id){
        return repository.findUniv(id);
    }

    public boolean isUsernameAvailable(String username) {
        return repository.existsByUsername(username);
    }

    public boolean isUserKakaoAvailable(String email) {
        return repository.existsByUserKakao(email);
    }



}
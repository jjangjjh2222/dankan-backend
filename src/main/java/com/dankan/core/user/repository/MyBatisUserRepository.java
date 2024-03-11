package com.dankan.core.user.repository;

import com.dankan.core.univ.entity.Univ;
import com.dankan.core.user.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;

@Repository
@RequiredArgsConstructor
public class MyBatisUserRepository implements UserRepository{

    private final UserMapper userMapper;

    @Override
    public void save(User user) {
        userMapper.save(user);
    }

    @Override
    public User findById(String uid) {
        return userMapper.findById(uid);
    }

    public User findKakaoById(String uid) {
        return userMapper.findKakaoById(uid);
    }

    @Override
    public ArrayList<HashMap<String, Object>> findUsers(HashMap<String, String> param) {
        return userMapper.findUsers(param);
    }

    @Override
    public int update(String uid, User user) {
        return 0;
    }

    @Override
    public void deleteById(String uid) {
        userMapper.delete(uid);
    }
    public void stopUser(HashMap<String, String> param){
        userMapper.stopUser(param);
    }

    public Univ findUniv(String id){
        return userMapper.findUniv(id);
    }

    public void updateUerUniv(HashMap<String, String> param){
        userMapper.updateUserUniv(param);
    }

    public void incrementPoint(HashMap<String, String> param){
        userMapper.incrementPoint(param);
    }

    public void decrementPoint(HashMap<String, String> param){
        userMapper.decrementPoint(param);
    }

    public boolean existsByUsername(String name){
        return userMapper.existsByUsername(name);
    }
    public boolean existsByUserKakao(String email){
        return userMapper.existsByUserKakao(email);
    }


}

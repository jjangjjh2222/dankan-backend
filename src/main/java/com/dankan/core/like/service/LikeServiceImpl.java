package com.dankan.core.like.service;

import com.dankan.core.DankanService;
import com.dankan.core.like.entity.Like;
import com.dankan.core.like.repository.MyBatisLikeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;

@Service
public class LikeServiceImpl implements DankanService<Like, Like> {

    @Autowired
    MyBatisLikeRepository repository;

    @Override
    public void join(Like obj) {
        repository.save(obj);
    }

    @Override
    public Like find(String id) {
        return repository.findById(id);
    }

    @Override
    public ArrayList<HashMap<String, Object>> findAll(HashMap<String, String> param) {
        return repository.findAll(param);
    }
    @Override
    public void delete(String id) {

    }
    @Override
    public int edit(String id, Like home) {
        return 0;
    }

    public void like(Like obj){
        repository.save(obj);
    }

    public Like findLike(String id, String ser){
        return repository.findLike(id, ser);
    }

    public void dislike(String id, String ser){
        repository.delete(id, ser);
    }

    public void updateHomeCount(String ser){
        repository.update(ser);
    }
}
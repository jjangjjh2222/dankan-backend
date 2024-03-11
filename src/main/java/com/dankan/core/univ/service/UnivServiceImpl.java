package com.dankan.core.univ.service;

import com.dankan.core.DankanService;
import com.dankan.core.univ.entity.Univ;
import com.dankan.core.univ.repository.MyBatisUnivRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;

@Service
public class UnivServiceImpl implements DankanService<Univ, Univ> {

    @Autowired
    MyBatisUnivRepository repository;

    @Override
    public void join(Univ obj) {
        repository.save(obj);
    }

    @Override
    public Univ find(String id) {
        return repository.findById(id);
    }

    @Override
    public ArrayList<HashMap<String, Object>> findAll(HashMap<String, String> param) {
        return repository.findAll(param);
    }
    @Override
    public void delete(String id) {
        repository.deleteById(id);
    }
    public void stopUniv(HashMap<String,  String> param){
        repository.stopUniv(param);
    }

    @Override
    public int edit(String id, Univ home) {
        return 0;
    }
}
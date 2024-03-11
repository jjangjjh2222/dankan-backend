package com.dankan.core.area.service;

import com.dankan.core.DankanService;
import com.dankan.core.area.entity.Area;
import com.dankan.core.area.repository.MyBatisAreaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;

@Service
public class AreaServiceImpl implements DankanService<Area, Area> {

    @Autowired
    MyBatisAreaRepository repository;

    @Override
    public void join(Area obj) {
        repository.save(obj);
    }

    @Override
    public Area find(String id) {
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
    public int edit(String id, Area home) {
        return 0;
    }

    public void updateUserAddrArea(HashMap<String, String> param){
        repository.updateUserAddrArea(param);
    }

    public void updateUserUnivArea(HashMap<String, String> param){
        repository.updateUserUnivArea(param);
    }
}
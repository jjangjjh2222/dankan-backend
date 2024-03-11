package com.dankan.core.home.service;

import com.dankan.core.DankanService;
import com.dankan.core.home.dto.HomeInDto;
import com.dankan.core.home.entity.Home;
import com.dankan.core.home.repository.MyBatisHomeRepository;
import com.dankan.core.user.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;

@Service
public class HomeServiceImpl implements DankanService<HomeInDto, Home> {

    @Autowired
    MyBatisHomeRepository repository;

    @Override
    public void join(HomeInDto home) {
        repository.save(home);
    }

    @Override
    public Home find(String id) {
        return repository.findById(id);
    }

    @Override
    public ArrayList<HashMap<String, Object>> findAll(HashMap<String, String> param) {
        return repository.findAll(param);
    }

    public ArrayList<HashMap<String, Object>> findHomes(HashMap<String, Object> param) {
        return repository.findHomes(param);
    }

    public ArrayList<HashMap<String, Object>> findGroupHomes(HashMap<String, Object> param) {
        return repository.findGroupHomes(param);
    }

    @Override
    public void delete(String id) {
        repository.deleteById(id);
    }

    public void stopHome(HashMap<String,  String> param){
        repository.stopHome(param);
    }

    @Override
    public int edit(String id, HomeInDto home) {
        return 0;
    }
}
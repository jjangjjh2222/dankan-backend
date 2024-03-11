package com.dankan.core.home.repository;

import com.dankan.core.home.dto.HomeInDto;
import com.dankan.core.home.entity.Home;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;

@Repository
@RequiredArgsConstructor
public class MyBatisHomeRepository implements HomeRepository<HomeInDto, Home> {

    private final HomeMapper mapper;

    @Override
    public void save(HomeInDto home) {
        mapper.save(home);
    }

    @Override
    public ArrayList<HashMap<String, Object>> findAll(HashMap<String, String> param) {
        //return mapper.findHomes(param);
        return null;
    }

    public ArrayList<HashMap<String, Object>> findHomes(HashMap<String, Object> param) {
        return mapper.findHomes(param);
    }
    public ArrayList<HashMap<String, Object>> findGroupHomes(HashMap<String, Object> param) {
        return mapper.findGroupHomes(param);
    }


    @Override
    public int update(String uid, HomeInDto obj) {
        return 0;
    }

    @Override
    public Home findById(String id) {
        return mapper.findById(id);
    }

    @Override
    public void deleteById(String uid) {
        mapper.delete(uid);
    }
    public void stopHome(HashMap<String, String> param){
        mapper.stopHome(param);
    }
}

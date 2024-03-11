package com.dankan.core.area.repository;
import com.dankan.core.area.entity.Area;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;

@Repository
@RequiredArgsConstructor
public class MyBatisAreaRepository implements AreaRepository<Area, Area> {

    private final AreaMapper mapper;

    @Override
    public void save(Area obj) {
        mapper.save(obj);
    }

    @Override
    public ArrayList<HashMap<String, Object>> findAll(HashMap<String, String> param) {
        return mapper.findObj(param);
    }

    @Override
    public int update(String uid, Area obj) {
        return 0;
    }

    @Override
    public Area findById(String id) {
        return mapper.findById(id);
    }

    @Override
    public void deleteById(String uid) {
    }

    public void updateUserAddrArea(HashMap<String, String> param){
        mapper.updateUserAddrArea(param);
    }

    public void updateUserUnivArea(HashMap<String, String> param){
        mapper.updateUserUnivArea(param);
    }
}

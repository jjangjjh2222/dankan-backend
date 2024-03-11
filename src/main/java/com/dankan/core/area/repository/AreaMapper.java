package com.dankan.core.area.repository;

import com.dankan.core.area.entity.Area;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;

@Mapper
@Repository
public interface AreaMapper {
    ArrayList<HashMap<String, Object>> findObj(HashMap<String, String> param);
    void save(Area obj);
    Area findById(String id);

    void updateUserAddrArea(HashMap<String, String> param);
    void updateUserUnivArea(HashMap<String, String> param);
}
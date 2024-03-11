package com.dankan.core.home.repository;

import com.dankan.core.home.dto.HomeInDto;
import com.dankan.core.home.entity.Home;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;

@Mapper
@Repository
public interface HomeMapper {
    ArrayList<HashMap<String, Object>> findHomes(HashMap<String, Object> param);

    ArrayList<HashMap<String, Object>> findGroupHomes(HashMap<String, Object> param);
    void save(HomeInDto home);
    Home findById(String id);

    void delete(String id);
    void stopHome(HashMap<String, String> param);
    /*void update(@Param("id") Long id, @Param("updateParam") ItemUpdateDto
            updateParam);*/
    /*Optional<User> findById(Long id);*/
    /*List<Item> findAll(ItemSearchCond itemSearch);*/
}
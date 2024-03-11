package com.dankan.core.univ.repository;

import com.dankan.core.univ.entity.Univ;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;

@Mapper
@Repository
public interface UnivMapper {
    ArrayList<HashMap<String, Object>> findUniv(HashMap<String, String> param);
    void save(Univ univ);
    Univ findById(String id);

    void delete(String id);
    void stopUniv(HashMap<String, String> param);
    /*void update(@Param("id") Long id, @Param("updateParam") ItemUpdateDto
            updateParam);*/
    /*Optional<User> findById(Long id);*/
    /*List<Item> findAll(ItemSearchCond itemSearch);*/
}
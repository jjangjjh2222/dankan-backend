package com.dankan.core.zip.repository;

import com.dankan.core.zip.entity.Zip;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;

@Mapper
@Repository
public interface ZipMapper {
    ArrayList<HashMap<String, Object>> findZip(HashMap<String, String> param);
    void save(Zip univ);
    Zip findById(String id);
    /*void update(@Param("id") Long id, @Param("updateParam") ItemUpdateDto
            updateParam);*/
    /*Optional<User> findById(Long id);*/
    /*List<Item> findAll(ItemSearchCond itemSearch);*/
}
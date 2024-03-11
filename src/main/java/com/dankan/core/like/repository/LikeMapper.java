package com.dankan.core.like.repository;

import com.dankan.core.like.entity.Like;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;

@Mapper
@Repository
public interface LikeMapper {
    ArrayList<HashMap<String, Object>> findObj(HashMap<String, String> param);
    void save(Like obj);
    Like findLike(@Param("cifNo")String cifNo, @Param("homeSer")String homeSer);

    void delete(@Param("cifNo")String cifNo, @Param("homeSer")String homeSer);

    void updateHomeCount(String ser);
    /*void update(@Param("id") Long id, @Param("updateParam") ItemUpdateDto
            updateParam);*/
    /*Optional<User> findById(Long id);*/
    /*List<Item> findAll(ItemSearchCond itemSearch);*/
}
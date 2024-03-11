package com.dankan.core.like.repository;

import com.dankan.core.like.entity.Like;
import lombok.RequiredArgsConstructor;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;

@Repository
@RequiredArgsConstructor
public class MyBatisLikeRepository implements LikeRepository<Like, Like> {

    private final LikeMapper mapper;

    @Override
    public void save(Like obj) {
        mapper.save(obj);
    }

    @Override
    public ArrayList<HashMap<String, Object>> findAll(HashMap<String, String> param) {
        return mapper.findObj(param);
    }

    @Override
    public int update(String uid, Like obj) {
        return 0;
    }

    @Override
    public Like findById(String id) {
        return null;
    }

    @Override
    public void deleteById(String uid) {

    }

    public void update(String ser) {
        mapper.updateHomeCount(ser);
    }

    public Like findLike(String cifNo, String ser) {
        return mapper.findLike(cifNo, ser);
    }

    public void delete(String cifNo, String ser) {
        mapper.delete(cifNo, ser);
    }

}

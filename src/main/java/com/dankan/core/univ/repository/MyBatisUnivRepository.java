package com.dankan.core.univ.repository;
import com.dankan.core.univ.entity.Univ;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;

@Repository
@RequiredArgsConstructor
public class MyBatisUnivRepository implements UnivRepository<Univ, Univ> {

    private final UnivMapper mapper;

    @Override
    public void save(Univ obj) {
        mapper.save(obj);
    }

    @Override
    public ArrayList<HashMap<String, Object>> findAll(HashMap<String, String> param) {
        return mapper.findUniv(param);
    }

    @Override
    public int update(String uid, Univ obj) {
        return 0;
    }

    @Override
    public Univ findById(String id) {
        return mapper.findById(id);
    }

    @Override
    public void deleteById(String uid) {
        mapper.delete(uid);
    }
    public void stopUniv(HashMap<String, String> param){
        mapper.stopUniv(param);
    }
}

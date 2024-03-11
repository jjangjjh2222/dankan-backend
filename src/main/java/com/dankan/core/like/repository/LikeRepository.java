package com.dankan.core.like.repository;

import java.util.ArrayList;
import java.util.HashMap;

public interface LikeRepository<I,O>{
    void save(I obj);
    O findById(String id);
    ArrayList<HashMap<String, Object>> findAll(HashMap<String, String> param);
    int update(String uid, I obj);
    void deleteById(String id);
}
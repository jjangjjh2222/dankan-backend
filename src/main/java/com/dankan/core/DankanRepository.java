package com.dankan.core;

import java.util.ArrayList;
import java.util.HashMap;

public interface DankanRepository<T>{
    void save(T obj);
    T findById(String id, HashMap<String,Object> param);
    ArrayList<HashMap<String, Object>> findAll(HashMap<String,Object> param);
    int update(String uid, T obj);
    void deleteById(String id);
}
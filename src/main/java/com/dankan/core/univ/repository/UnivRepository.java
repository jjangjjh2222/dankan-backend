package com.dankan.core.univ.repository;

import java.util.ArrayList;
import java.util.HashMap;

public interface UnivRepository<I,O>{
    void save(I obj);
    O findById(String id);
    ArrayList<HashMap<String, Object>> findAll(HashMap<String, String> param);
    int update(String uid, I obj);
    void deleteById(String id);
}
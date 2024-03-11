package com.dankan.core;

import java.util.ArrayList;
import java.util.HashMap;

public interface DankanService<I, O> {
    void join(I t);
    O find(String id);
    ArrayList<HashMap<String, Object>> findAll(HashMap<String, String> param);
    void delete(String id);
    int edit(String id, I t);
}

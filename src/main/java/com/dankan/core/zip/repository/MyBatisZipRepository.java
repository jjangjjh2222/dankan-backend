package com.dankan.core.zip.repository;
import com.dankan.core.zip.entity.Zip;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;

@Repository
@RequiredArgsConstructor
public class MyBatisZipRepository implements ZipRepository<Zip, Zip> {

    private final ZipMapper mapper;

    @Override
    public void save(Zip obj) {
        mapper.save(obj);
    }

    @Override
    public ArrayList<HashMap<String, Object>> findAll(HashMap<String, String> param) {
        return mapper.findZip(param);
    }

    @Override
    public int update(String uid, Zip obj) {
        return 0;
    }

    @Override
    public Zip findById(String id) {
        return mapper.findById(id);
    }

    @Override
    public void deleteById(String uid) {

    }
}

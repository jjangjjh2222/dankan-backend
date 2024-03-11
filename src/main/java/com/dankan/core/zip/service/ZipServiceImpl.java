package com.dankan.core.zip.service;

import com.dankan.core.DankanService;
import com.dankan.core.zip.entity.Zip;
import com.dankan.core.zip.repository.MyBatisZipRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;

@Service
public class ZipServiceImpl implements DankanService<Zip, Zip> {

    @Autowired
    MyBatisZipRepository repository;

    @Override
    public void join(Zip obj) {
        repository.save(obj);
    }

    @Override
    public Zip find(String id) {
        return repository.findById(id);
    }

    @Override
    public ArrayList<HashMap<String, Object>> findAll(HashMap<String, String> param) {
        return repository.findAll(param);
    }
    @Override
    public void delete(String id) {

    }

    @Override
    public int edit(String id, Zip home) {
        return 0;
    }
}
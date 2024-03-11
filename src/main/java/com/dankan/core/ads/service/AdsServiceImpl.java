package com.dankan.core.ads.service;

import com.dankan.core.DankanService;
import com.dankan.core.ads.repository.MyBatisAdsRepository;
import com.dankan.core.ads.entity.Ads;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;

@Service
public class AdsServiceImpl implements DankanService<Ads, Ads> {

    @Autowired
    MyBatisAdsRepository repository;

    @Override
    public void join(Ads obj) {
        repository.save(obj);
    }

    @Override
    public Ads find(String id) {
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
    public int edit(String id, Ads home) {
        return 0;
    }
}
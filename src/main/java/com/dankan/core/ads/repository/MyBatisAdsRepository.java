package com.dankan.core.ads.repository;

import com.dankan.core.ads.entity.Ads;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;

@Repository
@RequiredArgsConstructor
public class MyBatisAdsRepository implements AdsRepository<Ads, Ads> {

    private final AdsMapper mapper;

    @Override
    public void save(Ads obj) {
        mapper.save(obj);
    }

    @Override
    public ArrayList<HashMap<String, Object>> findAll(HashMap<String, String> param) {
        return mapper.findAds(param);
    }

    @Override
    public int update(String uid, Ads obj) {
        return 0;
    }

    @Override
    public Ads findById(String id) {
        return mapper.findById(id);
    }

    @Override
    public void deleteById(String uid) {

    }
}

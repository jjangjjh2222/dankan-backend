package com.dankan.core.ads.repository;

import com.dankan.core.ads.entity.Ads;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;

@Mapper
@Repository
public interface AdsMapper {
    ArrayList<HashMap<String, Object>> findAds(HashMap<String, String> param);
    void save(Ads obj);
    Ads findById(String id);
}
package com.dankan.core.user.repository;

import com.dankan.core.univ.entity.Univ;
import com.dankan.core.user.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;

@Mapper
@Repository
public interface UserMapper {
    ArrayList<HashMap<String, Object>> findUsers(HashMap<String, String> param);
    void save(User user);
    User findById(String id);
    User findKakaoById(String id);
    boolean existsByUsername(String name);
    boolean existsByUserKakao(String email);
    Univ findUniv(String id);
    void delete(String id);
    void stopUser(HashMap<String, String> param);
    void updateUserUniv(HashMap<String, String> param);

    void incrementPoint(HashMap<String, String> param);
    void decrementPoint(HashMap<String, String> param);
    /*void update(@Param("id") Long id, @Param("updateParam") ItemUpdateDto
            updateParam);*/
    /*Optional<User> findById(Long id);*/
    /*List<Item> findAll(ItemSearchCond itemSearch);*/

}
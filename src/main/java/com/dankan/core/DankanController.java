package com.dankan.core;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.HashMap;

public interface DankanController<I, O> {
    ResponseEntity<?> create(@RequestBody I t);
    ResponseEntity<?> delete(@PathVariable String id);
    ResponseEntity<?> update(String id, I t);
    ResponseEntity<?> get(@PathVariable String id, @RequestParam HashMap<String,String> param);
    ResponseEntity<?> getAll(@RequestParam HashMap<String,String> param);

    /*버전 처리 방식 (URI, Param, Header)*/

}
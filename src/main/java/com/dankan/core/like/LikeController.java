package com.dankan.core.like;

import com.dankan.core.DankanController;
import com.dankan.core.ResponseDTO;
import com.dankan.core.like.entity.Like;
import com.dankan.core.like.service.LikeServiceImpl;
import com.dankan.core.user.exception.UserNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.HashMap;

import static com.dankan.core.common.DkDate.getToday;

@RestController
@RequestMapping(value = "/like")
public class LikeController implements DankanController<Like, Like> {
    @Autowired
    LikeServiceImpl service;

    @Override
    @PostMapping(path = "/form")
    public ResponseEntity<?> create(Like obj) {
        String id = "test1";
        obj.setIndt(getToday());
        service.join(obj);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(id).toUri();
        ResponseDTO responseDTO = new ResponseDTO();
        responseDTO.setCode("DK0001");
        responseDTO.setElements(location);
        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<?> delete(String id) {
        return null;
    }

    @Override
    public ResponseEntity<?> update(String id, Like home) {
        return null;
    }

    @Override
    @GetMapping(path = "/{id}")
    public ResponseEntity<?> get(String id, HashMap<String,String> param) {
        Like obj = service.find(id);
        //HomeOutDto homeOut = new HomeOutDto()
        if(obj==null) throw new UserNotFoundException("id: "+id);
        ResponseDTO responseDTO = new ResponseDTO();
        responseDTO.setCode("DK0001");
        responseDTO.setElements(obj);
        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }

    @GetMapping(path = "/{homeSer}/liked/{cifNo}")
    public ResponseEntity<?> getLike(@PathVariable("cifNo") String cifNo, @PathVariable("homeSer") String homeSer) {
        Like obj = service.findLike(cifNo, homeSer);
        //HomeOutDto homeOut = new HomeOutDto()
        if(obj==null) throw new UserNotFoundException("id: "+cifNo);
        ResponseDTO responseDTO = new ResponseDTO();
        responseDTO.setCode("DK0001");
        responseDTO.setElements(obj);
        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }

    @PostMapping(path = "/liked")
    public ResponseEntity<?> like(@RequestBody Like obj) {
        obj.setLikYn("Y");
        obj.setIndt(getToday());
        service.like(obj);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(obj.getHomeSer()).toUri();
        ResponseDTO responseDTO = new ResponseDTO();
        responseDTO.setCode("DK0001");
        responseDTO.setElements(location);
        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }

    @PostMapping(path = "/disliked")
    public ResponseEntity<?> dislike(@RequestBody Like obj) {
        String cifNo = obj.getCifNo();
        String homeSer = obj.getHomeSer();
        service.dislike(cifNo, homeSer);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(obj.getHomeSer()).toUri();
        ResponseDTO responseDTO = new ResponseDTO();
        responseDTO.setCode("DK0001");
        responseDTO.setElements(location);
        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }


    @Override
    @GetMapping(value = "")
    public ResponseEntity<?> getAll(HashMap<String,String> param) {
        ResponseDTO responseDTO = new ResponseDTO();
        HashMap<String, String> input = new HashMap<>();
        String useYn = param.get("useYn");
        input.put("useYn", useYn);
        //param.put("homeZipCd", zipCd);
        responseDTO.setCode("DK0001");
        responseDTO.setElements(service.findAll(input));
        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }

}
package com.dankan.core.review;

import com.dankan.core.DankanController;
import com.dankan.core.ResponseDTO;
import com.dankan.core.user.entity.User;
import com.dankan.core.user.exception.UserNotFoundException;
import com.dankan.core.user.service.UserServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.HashMap;

import static com.dankan.core.common.DkDate.getToday;

@RestController
@RequestMapping(value = "/review")
public class ReviewController implements DankanController<User, User> {
    @Autowired
    UserServiceImpl service;
    @Override
    @PostMapping(path = "")
    public ResponseEntity<?> create(User user) {
        String uid = user.getCifNo();
        user.setStat("1");
        user.setPwdError("0");
        user.setPoint(0);
        user.setIndt(getToday());
        service.join(user);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(uid).toUri();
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
    public ResponseEntity<?> update(String id, User user) {
        return null;
    }

    @Override
    @GetMapping(path = "/{id}")
    public ResponseEntity<?> get(String id, HashMap<String,String> param) {
        User user = service.findUser(id);
        if(user==null) throw new UserNotFoundException("id: "+id);
        ResponseDTO responseDTO = new ResponseDTO();
        responseDTO.setCode("DK0001");
        responseDTO.setElements(user);
        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }

    @Override
    @GetMapping(value = "")
    public ResponseEntity<?> getAll(HashMap<String,String> param) {
        ResponseDTO responseDTO = new ResponseDTO();
        responseDTO.setCode("DK0001");
        responseDTO.setElements(service.findUsers(param));
        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }
}
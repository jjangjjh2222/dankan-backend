package com.dankan.core.zip;

import com.dankan.core.DankanController;
import com.dankan.core.ResponseDTO;
import com.dankan.core.user.exception.UserNotFoundException;
import com.dankan.core.zip.entity.Zip;
import com.dankan.core.zip.service.ZipServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;

@RestController
@RequestMapping(value = "/zip")
public class ZipController implements DankanController<Zip, Zip> {
    @Autowired
    ZipServiceImpl service;

    @Override
    public ResponseEntity<?> delete(String id) {
        return null;
    }

    @Override
    public ResponseEntity<?> update(String id, Zip obj) {
        return null;
    }

    @Override
    @GetMapping(path = "/{id}")
    public ResponseEntity<?> get(String id, HashMap<String, String> param) {
        Zip user = service.find(id);
        if(user==null) throw new UserNotFoundException("id: "+id);
        ResponseDTO responseDTO = new ResponseDTO();
        responseDTO.setCode("DK0001");
        responseDTO.setElements(user);
        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }

    @Override
    @GetMapping(value = "")
    public ResponseEntity<?> getAll(HashMap<String, String> param) {
        ResponseDTO responseDTO = new ResponseDTO();
        System.out.println(param.get("reg1")+", "+param.get("reg2")+", "+param.get("reg3"));
        if(param.get("reg2")=="") param.remove("reg2");
        if(param.get("reg3")=="") param.remove("reg3");
        responseDTO.setCode("DK0001");
        responseDTO.setElements(service.findAll(param));
        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }

    @Override
    @PostMapping(path = "")
    public ResponseEntity<?> create(Zip obj) {
        /*user.setStat("1");
        user.setPwdError("0");
        user.setPoint(0);
        user.setIndt(getToday());
        service.join(user);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(uid).toUri();*/
        ResponseDTO responseDTO = new ResponseDTO();
        responseDTO.setCode("DK0001");
        //responseDTO.setElements(location);
        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }
}
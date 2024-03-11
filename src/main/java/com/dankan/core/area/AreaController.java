package com.dankan.core.area;

import com.dankan.core.DankanController;
import com.dankan.core.ResponseDTO;
import com.dankan.core.area.entity.Area;
import com.dankan.core.area.service.AreaServiceImpl;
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
@RequestMapping(value = "/area")
public class AreaController implements DankanController<Area, Area> {
    @Autowired
    AreaServiceImpl service;

    @Override
    public ResponseEntity<?> delete(String id) {
        return null;
    }

    @Override
    public ResponseEntity<?> update(String id, Area obj) {
        return null;
    }

    @Override
    @GetMapping(path = "/{id}")
    public ResponseEntity<?> get(String id, HashMap<String, String> param) {
        Area obj = service.find(id);
        if(obj==null) throw new UserNotFoundException("id: "+id);
        ResponseDTO responseDTO = new ResponseDTO();
        responseDTO.setCode("DK0001");
        responseDTO.setElements(obj);
        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }

    @Override
    @GetMapping(value = "")
    public ResponseEntity<?> getAll(HashMap<String, String> param) {
        ResponseDTO responseDTO = new ResponseDTO();
        if(param.get("reg2")=="") param.remove("reg2");
        if(param.get("reg3")=="") param.remove("reg3");
        responseDTO.setCode("DK0001");
        responseDTO.setElements(service.findAll(param));
        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }

    @Override
    @PostMapping(path = "")
    public ResponseEntity<?> create(Area obj) {
        HashMap output = new HashMap<String, Object>();
        obj.setDelYn("N");
        obj.setIndt(getToday());
        service.join(obj);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{uid}").buildAndExpand(obj.getCifNo()).toUri();
        ResponseDTO responseDTO = new ResponseDTO();
        responseDTO.setCode("DK0001");;
        responseDTO.setElements(location);
        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }


    @PutMapping("/{id}/update-univ")
    public ResponseEntity<?> updateUserUniv(@PathVariable String id, @RequestParam HashMap<String, String> param) {
        param.put("cifNo", id);
        service.updateUserUnivArea(param);

        HashMap output = new HashMap<String, Object>();
        output.put("state", param.get("univZipCd"));
        ResponseDTO responseDTO = new ResponseDTO();
        responseDTO.setCode("DK0001");
        responseDTO.setElements(output);
        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }


    @PutMapping("/{id}/update-addr")
    public ResponseEntity<?> updateUserAddr(@PathVariable String id, @RequestParam HashMap<String, String> param) {
        param.put("cifNo", id);
        service.updateUserAddrArea(param);
        HashMap output = new HashMap<String, Object>();
        output.put("state", param.get("homeZipCd"));
        ResponseDTO responseDTO = new ResponseDTO();
        responseDTO.setCode("DK0001");
        responseDTO.setElements(output);
        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }
}
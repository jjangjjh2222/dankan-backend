package com.dankan.core.univ;

import com.dankan.core.DankanController;
import com.dankan.core.ResponseDTO;
import com.dankan.core.common.DkUniq;
import com.dankan.core.univ.entity.Univ;
import com.dankan.core.univ.service.UnivServiceImpl;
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
@RequestMapping(value = "/univ")
public class UnivController implements DankanController<Univ, Univ> {
    @Autowired
    UnivServiceImpl service;
    DkUniq uniq = new DkUniq();
    @Override
    @DeleteMapping(path="/{id}")
    public ResponseEntity<?> delete(String id) {
        service.delete(id);
        ResponseDTO responseDTO = new ResponseDTO();
        HashMap<String, String> output = new HashMap<>();
        output.put("univCode", id);
        responseDTO.setCode("DK0001");
        responseDTO.setElements(output);
        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }
    @PutMapping("/{id}/stop-univ")
    public ResponseEntity<?> stopUser(@PathVariable String id, @RequestParam HashMap<String, String> param) {
        param.put("univCode", id);
        param.put("useYn", param.get("useYn"));
        service.stopUniv(param);

        HashMap output = new HashMap<String, Object>();
        output.put("useYn", param.get("useYn"));
        ResponseDTO responseDTO = new ResponseDTO();
        responseDTO.setCode("DK0001");
        responseDTO.setElements(output);
        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<?> update(String id, Univ obj) {
        return null;
    }

    @Override
    @GetMapping(path = "/{id}")
    public ResponseEntity<?> get(String id, HashMap<String, String> param) {
        Univ user = service.find(id);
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
        responseDTO.setCode("DK0001");
        responseDTO.setElements(service.findAll(param));
        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }

    @Override
    @PostMapping(path = "")
    public ResponseEntity<?> create(Univ obj) {
        String id = uniq.mysqlUniq();
        obj.setUnivCode(id);
        obj.setIndt(getToday());
        obj.setUseYn("Y");
        service.join(obj);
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
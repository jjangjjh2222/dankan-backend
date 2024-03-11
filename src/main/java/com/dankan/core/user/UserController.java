package com.dankan.core.user;

import com.dankan.core.DankanController;
import com.dankan.core.ResponseDTO;
import com.dankan.core.common.DkUniq;
import com.dankan.core.univ.entity.Univ;
import com.dankan.core.user.entity.User;
import com.dankan.core.user.exception.UserNotFoundException;
import com.dankan.core.user.service.UserServiceImpl;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import javax.websocket.server.PathParam;
import java.net.URI;
import java.security.Key;
import java.util.HashMap;

import static com.dankan.core.common.DkDate.getToday;

@RestController
@RequestMapping(value = "/user")
public class UserController implements DankanController<User, User> {
    @Autowired
    UserServiceImpl service;

    @Autowired
    PasswordEncoder passwordEncoder;

    DkUniq uniq = new DkUniq();

    @Override
    @DeleteMapping(path="/{id}")
    public ResponseEntity<?> delete(String id) {
        service.deleteUser(id);
        ResponseDTO responseDTO = new ResponseDTO();
        HashMap<String, String> output = new HashMap<>();
        output.put("cifNo", id);
        responseDTO.setCode("DK0001");
        responseDTO.setElements(output);
        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }

    @PutMapping("/{id}/stop-user")
    public ResponseEntity<?> stopUser(@PathVariable String id, @RequestParam HashMap<String, String> param) {
        param.put("cifNo", id);
        param.put("stat", param.get("stat"));
        service.stopUser(param);

        HashMap output = new HashMap<String, Object>();
        output.put("state", param.get("stat"));
        ResponseDTO responseDTO = new ResponseDTO();
        responseDTO.setCode("DK0001");
        responseDTO.setElements(output);
        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<?> update(String id, User user) {
        return null;
    }

    @Override
    @GetMapping(path = "/{id}")
    public ResponseEntity<?> get(String id, HashMap<String, String> param) {
        User user = service.findUser(id);
        if(user==null) throw new UserNotFoundException("id: "+id);
        ResponseDTO responseDTO = new ResponseDTO();
        responseDTO.setCode("DK0001");
        responseDTO.setElements(user);
        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }

    @GetMapping(path = "/{id}/me")
    public ResponseEntity<?> getMe(@PathVariable String id, @RequestParam HashMap<String, String> param) {
        User user = service.findUser(id);
        if(user==null) throw new UserNotFoundException("id: "+id);
        ResponseDTO responseDTO = new ResponseDTO();
        responseDTO.setCode("DK0001");
        responseDTO.setElements(user);
        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }

    @GetMapping(path = "/{id}/univ")
    public ResponseEntity<?> getUniv(@PathVariable String id, @RequestParam HashMap<String, String> param) {
        Univ univ = service.findUniv(id);
        if(univ==null) throw new UserNotFoundException("id: "+id);
        ResponseDTO responseDTO = new ResponseDTO();
        responseDTO.setCode("DK0001");
        responseDTO.setElements(univ);
        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }

    @Override
    @GetMapping(value = "")
    public ResponseEntity<?> getAll(HashMap<String, String> param) {
        ResponseDTO responseDTO = new ResponseDTO();
        responseDTO.setCode("DK0001");
        responseDTO.setElements(service.findUsers(param));
        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }

    @Override
    @PostMapping(path = "")
    public ResponseEntity<?> create(User user) {
        HashMap output = new HashMap<String, Object>();
        String uid = uniq.mysqlUniq();
        String uid1 = uniq.simpleUniq();
        String pwd = passwordEncoder.encode(user.getPwd());
        user.setCifNo(uid);
        user.setPwd(pwd);
        user.setStat("1");
        user.setPwdError("0");
        user.setPoint(0);
        user.setIndt(getToday());
        service.join(user);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{uid}").buildAndExpand(uid).toUri();
        ResponseDTO responseDTO = new ResponseDTO();
        responseDTO.setCode("DK0001");;
        output.put("nime", user.getNime());
        output.put("cifNo", uid);
        output.put("location", location);
        responseDTO.setElements(output);
        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }
    @GetMapping("/check/{nime}/exists")
    public ResponseEntity<?> checkUsernameAvailability(@PathVariable String nime) {
        boolean exists = service.isUsernameAvailable(nime);
        HashMap output = new HashMap<String, Object>();
        output.put("exists", exists);
        ResponseDTO responseDTO = new ResponseDTO();
        responseDTO.setCode("DK0001");
        responseDTO.setElements(output);
        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }
    @GetMapping("/check/kakao/{email}/exists")
    public ResponseEntity<?> checkUserKakaoAvailability(@PathVariable String email) {
        boolean exists = service.isUserKakaoAvailable(email);
        HashMap output = new HashMap<String, Object>();
        output.put("exists", exists);
        if(exists){
            User user = service.findUserKakao(email);
            output.put("extra", user);
        }
        ResponseDTO responseDTO = new ResponseDTO();
        responseDTO.setCode("DK0001");
        responseDTO.setElements(output);
        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }

    @PutMapping("/{id}/update-univ")
    public ResponseEntity<?> updateUserUniv(@PathVariable String id, @RequestParam HashMap<String, String> param) {
        param.put("cifNo", id);
        service.editUserUniv(param);

        HashMap output = new HashMap<String, Object>();
        output.put("state", param.get("univZipCd"));
        ResponseDTO responseDTO = new ResponseDTO();
        responseDTO.setCode("DK0001");
        responseDTO.setElements(output);
        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }

    @PutMapping("/{id}/increment-point")
    public ResponseEntity<?> incrementUserPoint(@PathVariable String id, @RequestParam HashMap<String, String> param) {
        param.put("cifNo", id);
        service.incrementPoint(param);

        HashMap output = new HashMap<String, Object>();
        output.put("state", param.get("point"));
        ResponseDTO responseDTO = new ResponseDTO();
        responseDTO.setCode("DK0001");
        responseDTO.setElements(output);
        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }

    @PutMapping("/{id}/decrement-point")
    public ResponseEntity<?> decrementUserPoint(@PathVariable String id, @RequestParam HashMap<String, String> param) {
        param.put("cifNo", id);
        service.decrementPoint(param);

        HashMap output = new HashMap<String, Object>();
        output.put("state", param.get("point"));
        ResponseDTO responseDTO = new ResponseDTO();
        responseDTO.setCode("DK0001");
        responseDTO.setElements(output);
        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }


    @PostMapping(path = "/login")
    public ResponseEntity<?> login(@RequestBody User user) {
        String cifNo = user.getCifNo();
        String pwd = user.getPwd();
        User userInfo = service.findUser(cifNo);
        String msg = "undefined";
        ResponseDTO responseDTO = new ResponseDTO();
        HashMap<String, String> output = new HashMap<>();

        if(userInfo==null){
            output.put("msg","사용자 없음");
            responseDTO.setCode("DK0002");
            responseDTO.setElements(output);
            return new ResponseEntity<>(responseDTO, HttpStatus.OK);
        }

        if(passwordEncoder.matches(pwd, userInfo.getPwd())){
            output.put("msg","로그인 성공");
            responseDTO.setCode("DK0001");
            responseDTO.setElements(output);
        } else {
            output.put("msg","비밀번호 오류");
            responseDTO.setCode("DK0002");
            responseDTO.setElements(output);
        }
        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }
    @GetMapping(path = "/authorize/{cifNo}")
    public ResponseEntity<?> authorize(@PathVariable String cifNo) {
        ResponseDTO responseDTO = new ResponseDTO();
        Key key = Keys.secretKeyFor(SignatureAlgorithm.HS256);
        String jws = Jwts.builder().setSubject("dankan").signWith(key).compact();
        responseDTO.setCode("DK0001");
        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }


}
/*
package com.dankan.core.user;

import com.dankan.core.DankanController;
import com.dankan.core.user.service.UserServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@RestController
@RequestMapping("v1/user")
public class UserController implements DankanController<User> {
    //@RequestMapping(method = RequestMethod.GET, path="/service")

    @Autowired
    UserServiceImpl service;
    */
/*@GetMapping(path = "/user")
    public createUser(){
        service.join(new User("1", "aaa","aaa","aaa","aaa", "5"));
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("");
        return service.findUser("1");
    }*//*

    @Override
    @PostMapping()
    public ResponseEntity<User> create(User user) {
        System.out.println(user.toString());
        service.join(new User("1", "aaa","aaa","aaa","aaa", "5"));
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(user.getCifNO()).toUri();
        return ResponseEntity.created(location).build();
    }

    @Override
    @DeleteMapping(path = "/{uid}")
    public void delete(String uid)
    {
        service.deleteUser(uid);
        //return ResponseEntity.ok(null);
    }

    @Override
    public void update(String uid, User user) {
        service.editUser(uid, user);
    }

    @Override
    @GetMapping(path = "/user/{uid}")
    public ResponseEntity<ArrayList<HashMap<String, Object>>> get(String uid) {
        service.join(new User("1", "aaa","aaa","aaa","aaa", "5"));
        User user = service.findUser(uid);
        ArrayList<HashMap<String, Object>> list = service.findUsers();
        System.out.println(list.toString());
        if(user==null) throw new UserNotFoundException("id: "+uid);
        */
/*
        Predicate<? super User> predicate = user -> user.getCifNO().equals(uid);
        return users.stream().filter(predicate).findFirst().orElse(null);
        *//*

        return ResponseEntity.ok().body(list);
    }

    @Override
    public ResponseEntity<List<User>> getAll() {
        return null;
    }
}
*/

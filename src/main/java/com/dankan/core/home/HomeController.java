package com.dankan.core.home;

import com.dankan.core.DankanController;
import com.dankan.core.ResponseDTO;
import com.dankan.core.common.DkUniq;
import com.dankan.core.home.dto.HomeInDto;
import com.dankan.core.home.dto.HomeOutDto;
import com.dankan.core.home.entity.Home;
import com.dankan.core.home.service.HomeServiceImpl;
import com.dankan.core.user.exception.UserNotFoundException;
import com.dankan.core.util.S3Uploader;
import lombok.RequiredArgsConstructor;
import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import javax.websocket.server.PathParam;
import java.io.IOException;
import java.net.URI;
import java.net.URL;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

import static com.dankan.core.common.DkDate.getToday;

@RestController
@RequestMapping(value = "/home")
public class HomeController implements DankanController<HomeInDto, HomeOutDto> {
    @Autowired
    HomeServiceImpl service;
    @Autowired
    S3Uploader s3Uploader;
    DkUniq uniq = new DkUniq();
    @Override
    @PostMapping(path = "")
    public ResponseEntity<?> create(HomeInDto home) {
        String id = uniq.mysqlUniq();
        home.setHomeSer(id);
        home.setIndt(getToday());
        home.setInid(home.getInid());
        home.setUpdt(getToday());
        home.setUpid(home.getInid());
        home.setQryCnt("0");
        home.setLikCnt("0");
        home.setDelYn("N");
        service.join(home);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(id).toUri();
        HashMap<String, String> output = new HashMap();
        output.put("id", id);
        ResponseDTO responseDTO = new ResponseDTO();
        responseDTO.setCode("DK0001");
        responseDTO.setElements(output);
        responseDTO.setElements(location);
        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }

    @PostMapping(path = "/form")
    public ResponseEntity<?> createForm(@RequestPart(value = "home", required = false) HomeInDto home, @RequestPart(value = "files", required = false) List<MultipartFile> files) {
        String id = uniq.mysqlUniq();
        home.setHomeSer(id);
        home.setIndt(getToday());
        home.setInid(home.getInid());
        home.setUpdt(getToday());
        home.setUpid(home.getInid());
        home.setQryCnt("0");
        home.setLikCnt("0");
        home.setDelYn("N");
        /*Home h = service.find(id).orElseThrow(
                ()-> new IllegalArgumentException("음식점을 찾을 수 없습니다"));
        if(file.isEmpty()) {
            throw new IllegalArgumentException("파일이 없습니다.");
        }*/
        String storedFileName = null;
        HashMap<Integer, URL> hashMap = new HashMap<>();
        if(files!=null) {
            try {
                for (int i = 0; i < files.size(); i++) {
                    MultipartFile file = files.get(i);
                    storedFileName = s3Uploader.upload(file, "images");
                    URL imageUrl = new URL(storedFileName);
                    String type = file.getContentType();
                    hashMap.put(i, imageUrl);
                    if (i == 0) {
                        home.setFilePath1(imageUrl.toString());
                    } else if (i == 1) {
                        home.setFilePath2(imageUrl.toString());
                    } else if (i == 2) {
                        home.setFilePath3(imageUrl.toString());
                    }
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        service.join(home);
        //URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(id).toUri();
        HashMap<String, String> output = new HashMap();
        output.put("id", id);
        ResponseDTO responseDTO = new ResponseDTO();
        responseDTO.setCode("DK0001");
        responseDTO.setElements(output);
        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }

    @Override
    @DeleteMapping(path="/{id}")
    public ResponseEntity<?> delete(String id) {
        service.delete(id);
        ResponseDTO responseDTO = new ResponseDTO();
        HashMap<String, String> output = new HashMap<>();
        output.put("homeSer", id);
        responseDTO.setCode("DK0001");
        responseDTO.setElements(output);
        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }

    @PutMapping("/{id}/stop-home")
    public ResponseEntity<?> stopUser(@PathVariable String id, @RequestParam HashMap<String, String> param) {
        param.put("homeSer", id);
        param.put("delYn", param.get("delYn"));
        service.stopHome(param);

        HashMap output = new HashMap<String, Object>();
        output.put("state", param.get("stat"));
        ResponseDTO responseDTO = new ResponseDTO();
        responseDTO.setCode("DK0001");
        responseDTO.setElements(output);
        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<?> update(String id, HomeInDto home) {
        return null;
    }

    @Override
    @GetMapping(path = "/{id}")
    public ResponseEntity<?> get(String id, HashMap<String,String> param) {
        Home home = service.find(id);
        //HomeOutDto homeOut = new HomeOutDto()
        if(home==null) throw new UserNotFoundException("id: "+id);
        ResponseDTO responseDTO = new ResponseDTO();
        responseDTO.setCode("DK0001");
        responseDTO.setElements(home);
        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }

    @Override
    @GetMapping(value = "")
    public ResponseEntity<?> getAll(HashMap<String,String> param) {
        ResponseDTO responseDTO = new ResponseDTO();
        HashMap<String, Object> input = new HashMap<>();
        //보안
        String addr = param.get("homeAddr");
        String name = param.get("name");
        String zipCd = param.get("homeZipCd");
        String search = param.get("search");
        String orderBy = param.get("orderBy");
        if(param.get("limit")!=null&&!param.get("limit").equals("null")){
            int limit = Integer.parseInt(param.get("limit"));
            input.put("limit", limit);
        }
        input.put("homeAddr", addr);
        input.put("homeZipCd", zipCd);
        input.put("name", name);
        input.put("search", search);
        input.put("orderBy", orderBy);
        //param.put("homeZipCd", zipCd);
        responseDTO.setCode("DK0001");
        responseDTO.setElements(service.findHomes(input));
        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }


    @GetMapping(value = "/group")
    public ResponseEntity<?> getGroupAll(@RequestParam HashMap<String,String> param) {
        ResponseDTO responseDTO = new ResponseDTO();
        HashMap<String, Object> input = new HashMap<>();

        //보안
        String addr = param.get("homeAddr");
        String name = param.get("name");
        String zipCd = param.get("homeZipCd");
        String search = param.get("search");
        String orderBy = param.get("orderBy");
        if(param.get("limit")!=null&&param.get("limit").equals("null")){
            int limit = Integer.parseInt(param.get("limit"));
            input.put("limit", limit);
        }
        input.put("homeAddr", addr);
        input.put("homeZipCd", zipCd);
        input.put("name", name);
        input.put("search", search);
        input.put("orderBy", orderBy);
        //param.put("homeZipCd", zipCd);
        responseDTO.setCode("DK0001");
        responseDTO.setElements(service.findGroupHomes(input));
        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }

}
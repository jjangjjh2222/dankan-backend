package com.dankan.core.ads;

import com.dankan.core.DankanController;
import com.dankan.core.ResponseDTO;
import com.dankan.core.ads.entity.Ads;
import com.dankan.core.ads.service.AdsServiceImpl;
import com.dankan.core.user.exception.UserNotFoundException;
import com.dankan.core.util.S3Uploader;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.io.IOException;
import java.net.URI;
import java.net.URL;
import java.util.HashMap;
import java.util.List;

import static com.dankan.core.common.DkDate.getToday;

@RestController
@RequestMapping(value = "/ads")
public class AdsController implements DankanController<Ads, Ads> {
    @Autowired
    AdsServiceImpl service;
    @Autowired
    S3Uploader s3Uploader;

    @Override
    @PostMapping(path = "")
    public ResponseEntity<?> create(Ads obj) {
        String id = "test1";
        obj.setAdsSer(id);
        obj.setIndt(getToday());
        service.join(obj);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(id).toUri();
        ResponseDTO responseDTO = new ResponseDTO();
        responseDTO.setCode("DK0001");
        responseDTO.setElements(location);
        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }

    @PostMapping(path = "/form")
    public ResponseEntity<?> createForm(@RequestPart(value = "ads") Ads obj, @RequestPart(value = "files", required = false) List<MultipartFile> files) {
        String id = "test2";

        obj.setAdsSer(id);
        obj.setIndt(getToday());
        obj.setInid(obj.getInid());
        obj.setUpdt(getToday());
        obj.setUpid(obj.getInid());
        obj.setUseYn("Y");

        String storedFileName = null;
        HashMap<Integer, URL> hashMap = new HashMap<>();
        try {
            for(int i=0;i< files.size();i++){
                MultipartFile file = files.get(i);
                storedFileName = s3Uploader.upload(file,"images");
                URL imageUrl = new URL(storedFileName);
                String type = file.getContentType();
                hashMap.put(i, imageUrl);
                if(i==0) {
                    obj.setFilePath(imageUrl.toString());
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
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
    public ResponseEntity<?> update(String id, Ads home) {
        return null;
    }

    @Override
    @GetMapping(path = "/{id}")
    public ResponseEntity<?> get(String id, HashMap<String,String> param) {
        Ads obj = service.find(id);
        //HomeOutDto homeOut = new HomeOutDto()
        if(obj==null) throw new UserNotFoundException("id: "+id);
        ResponseDTO responseDTO = new ResponseDTO();
        responseDTO.setCode("DK0001");
        responseDTO.setElements(obj);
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
package com.dankan.core.jwt;

import com.dankan.core.ResponseDTO;
import com.dankan.core.user.entity.User;
import com.nimbusds.jose.shaded.json.JSONObject;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;

@RestController
public class JwtAuthenticationController {

    private final JwtTokenService tokenService;

    private final AuthenticationManager authenticationManager;

    public JwtAuthenticationController(JwtTokenService tokenService,
                                       AuthenticationManager authenticationManager) {
        this.tokenService = tokenService;
        this.authenticationManager = authenticationManager;
    }

    @PostMapping("/authorize")
    public ResponseEntity<?> generateToken(@RequestBody User user) {
        var authenticationToken = new UsernamePasswordAuthenticationToken(
                        user.getNime(),
                        user.getPwd());
        var authentication = authenticationManager.authenticate(authenticationToken);
        var token = tokenService.generateToken(authentication);
        HashMap<String, String> output = new HashMap<>();
        output.put("accessToken", token);
        ResponseDTO responseDTO = new ResponseDTO();
        responseDTO.setCode("DK0001");
        responseDTO.setElements(output);
        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }
}

package com.dankan.core.config;

import com.amazonaws.auth.AWSCredentials;
import com.amazonaws.auth.AWSStaticCredentialsProvider;
import com.amazonaws.auth.BasicAWSCredentials;
import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.AmazonS3ClientBuilder;
import com.dankan.core.ads.repository.AdsMapper;
import com.dankan.core.ads.repository.AdsRepository;
import com.dankan.core.ads.repository.MyBatisAdsRepository;
import com.dankan.core.area.repository.AreaMapper;
import com.dankan.core.area.repository.AreaRepository;
import com.dankan.core.area.repository.MyBatisAreaRepository;
import com.dankan.core.home.repository.HomeMapper;
import com.dankan.core.home.repository.HomeRepository;
import com.dankan.core.home.repository.MyBatisHomeRepository;
import com.dankan.core.like.repository.LikeMapper;
import com.dankan.core.like.repository.LikeRepository;
import com.dankan.core.like.repository.MyBatisLikeRepository;
import com.dankan.core.univ.repository.MyBatisUnivRepository;
import com.dankan.core.univ.repository.UnivMapper;
import com.dankan.core.univ.repository.UnivRepository;
import com.dankan.core.user.repository.MyBatisUserRepository;
import com.dankan.core.user.repository.UserMapper;
import com.dankan.core.user.repository.UserRepository;
import com.dankan.core.zip.repository.MyBatisZipRepository;
import com.dankan.core.zip.repository.ZipMapper;
import com.dankan.core.zip.repository.ZipRepository;
import com.nimbusds.jose.JOSEException;
import com.nimbusds.jose.jwk.JWKSet;
import com.nimbusds.jose.jwk.RSAKey;
import com.nimbusds.jose.jwk.source.JWKSource;
import com.nimbusds.jose.proc.SecurityContext;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.security.servlet.PathRequest;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Bean;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.annotation.web.configurers.oauth2.server.resource.OAuth2ResourceServerConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.util.UUID;

@Configuration
@RequiredArgsConstructor
@EnableWebSecurity
@EnableMethodSecurity
public class MyBatisConfig {
    private final UserMapper userMapper;
    private final HomeMapper homeMapper;
    private final UnivMapper univMapper;
    private final ZipMapper zipMapper;
    private final AdsMapper adsMapper;
    private final AreaMapper areaMapper;
    private final LikeMapper likeMapper;
    
    /*private final TokenProvider tokenProvider;
    private final JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint;
    private final JwtAccessDeniedHandler jwtAccessDeniedHandler;*/

    @Value("${cloud.aws.credentials.accessKey}")
    private String accessKey;

    @Value("${cloud.aws.credentials.secretKey}")
    private String accessSecret;
    @Value("${cloud.aws.region.static}")
    private String region;
    /*@Bean
    public UserService itemService() {
        return new UserService(itemRepository());
    }*/
    @Bean
    public AmazonS3 s3Client() {
        AWSCredentials credentials = new BasicAWSCredentials(accessKey, accessSecret);
        return AmazonS3ClientBuilder.standard()
                .withCredentials(new AWSStaticCredentialsProvider(credentials))
                .withRegion(region).build();
    }
    @Bean
    public PasswordEncoder bCryptPasswordEncoder() {

        return new BCryptPasswordEncoder();
    }
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception{
        http.cors().disable().csrf().disable();
        return http.build();
    }
    @Bean public UserRepository userRepository() {
        return new MyBatisUserRepository(userMapper);
    }
    @Bean public HomeRepository homeRepository() {
        return new MyBatisHomeRepository(homeMapper);
    }

    @Bean public UnivRepository univRepository(){return new MyBatisUnivRepository(univMapper);}

    @Bean public ZipRepository zipRepository(){return new MyBatisZipRepository(zipMapper);}

    @Bean public AdsRepository adsRepository(){return new MyBatisAdsRepository(adsMapper);}

    @Bean public AreaRepository areaRepository(){return new MyBatisAreaRepository(areaMapper);}

    @Bean public LikeRepository likeRepository(){return new MyBatisLikeRepository(likeMapper);}

    @Bean
    public AuthenticationManager authenticationManager(
            UserDetailsService userDetailsService) {
        var authenticationProvider = new DaoAuthenticationProvider();
        authenticationProvider.setUserDetailsService(userDetailsService);
        return new ProviderManager(authenticationProvider);
    }

    @Bean
    public UserDetailsService userDetailsService() {
        UserDetails user = User.withUsername("in28minutes")
                .password("{noop}dummy")
                .authorities("read")
                .roles("USER")
                .build();

        return new InMemoryUserDetailsManager(user);
    }

    @Bean
    public JWKSource<SecurityContext> jwkSource() {
        JWKSet jwkSet = new JWKSet(rsaKey());
        return (((jwkSelector, securityContext)
                -> jwkSelector.select(jwkSet)));
    }

    @Bean
    JwtEncoder jwtEncoder(JWKSource<SecurityContext> jwkSource) {
        return new NimbusJwtEncoder(jwkSource);
    }

    @Bean
    JwtDecoder jwtDecoder() throws JOSEException {
        return NimbusJwtDecoder
                .withPublicKey(rsaKey().toRSAPublicKey())
                .build();
    }

    @Bean
    public RSAKey rsaKey() {

        KeyPair keyPair = keyPair();

        return new RSAKey
                .Builder((RSAPublicKey) keyPair.getPublic())
                .privateKey((RSAPrivateKey) keyPair.getPrivate())
                .keyID(UUID.randomUUID().toString())
                .build();
    }

    @Bean
    public KeyPair keyPair() {
        try {
            var keyPairGenerator = KeyPairGenerator.getInstance("RSA");
            keyPairGenerator.initialize(2048);
            return keyPairGenerator.generateKeyPair();
        } catch (Exception e) {
            throw new IllegalStateException(
                    "Unable to generate an RSA Key Pair", e);
        }
    }

}

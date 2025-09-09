package org.spring.springreplyfileex.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration // 스프링 설정            // 외부에서 로컬의 특정 폴더에 접근
public class WebConfigClass implements WebMvcConfigurer {

    @Value("${filePath}")
    private String filePath;

//    String filePath = "file:///E:/upload"; // 외부에서 접근 허용할 폴더를 설정

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/upload/**") // 요청 URL
                .addResourceLocations(filePath) // 폴더 접근 권한 허용
                .addResourceLocations(filePath);
    }
}

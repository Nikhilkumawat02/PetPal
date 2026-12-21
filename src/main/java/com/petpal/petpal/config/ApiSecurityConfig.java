package com.petpal.petpal.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.HandlerInterceptor;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Configuration
public class ApiSecurityConfig implements WebMvcConfigurer {

    @Override
    public void addInterceptors(InterceptorRegistry registry) {

        registry.addInterceptor(new HandlerInterceptor() {

            @Override
            public boolean preHandle(
                    HttpServletRequest request,
                    HttpServletResponse response,
                    Object handler) throws Exception {

                String method = request.getMethod();

                if (!method.equals("GET")
                        && !method.equals("HEAD")
                        && !method.equals("OPTIONS")) {

                    if (!"PetPal".equals(
                            request.getHeader("X-PetPal-Request"))) {

                        response.sendError(403, "Invalid request");
                        return false;
                    }
                }

                return true;
            }

        }).addPathPatterns("/api/**");
    }
}

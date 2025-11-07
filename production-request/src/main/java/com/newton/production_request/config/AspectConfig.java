package com.newton.production_request.config;

import com.kylypso.annotations.RoleValidationAspect;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@Configuration
@EnableAspectJAutoProxy
public class AspectConfig {

    @Bean
    public RoleValidationAspect roleValidationAspect() {
        return new RoleValidationAspect();
    }

}

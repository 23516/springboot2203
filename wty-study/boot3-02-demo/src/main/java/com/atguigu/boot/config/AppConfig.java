package com.atguigu.boot.config;

import org.apache.catalina.User;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration//这是一个配置类，替代以前的配置文件。配置类本身也是容器的组件

public class AppConfig {
    @Scope("prototype")//加上这个组件就是多实例的
    //组件默认是单实例的
    @Bean("userhaha")//替代以前的bean标签,组件在容器中的名字默认是方法名,可以直接修改注解改名
    public user user(){
        var user = new user();
        user.setId(1L);
        user.setName("张三");
        return user;
    }
}

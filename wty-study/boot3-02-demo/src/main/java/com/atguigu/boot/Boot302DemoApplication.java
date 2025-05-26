package com.atguigu.boot;

import com.atguigu.boot.config.user;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class Boot302DemoApplication {

    public static void main(String[] args) {

        var ioc = SpringApplication.run(Boot302DemoApplication.class, args);
//        for (String name : ioc.getBeanDefinitionNames()) {
//            System.out.println(name);
//        }
        String[] forType = ioc.getBeanNamesForType(user.class);
        for (String s : forType) {
            System.out.println(s);

        }
        Object userhaha1 = ioc.getBean("userhaha");
        Object userhaha2 = ioc.getBean("userhaha");
        System.out.println(userhaha1==userhaha2);
    }

}

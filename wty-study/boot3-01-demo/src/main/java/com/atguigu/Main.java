package com.atguigu;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
//主程序：com.atguigu.boot
@SpringBootApplication
//上面这个标注的类就是主程序类
public class Main {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
        //java10:局部变量类型的自动推断功能，只能用在方法里边
        var ioc = SpringApplication.run(Main.class, args);
        //获取容器中所有组件的名字
        String[] names = ioc.getBeanDefinitionNames();
        //挨个遍历
        //容器中有了什么组件就具有了什么功能
        for (String name : names) {
            System.out.println(name);
        }
    }
}
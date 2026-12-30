package cn.ithrg;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@SpringBootApplication
@EnableAspectJAutoProxy // 开启 AOP——了之后 spring-web 才会解析抗有@Aspect 这些切面类
public class App {
    public static void main(String[] args) {
        SpringApplication.run(App.class, args);
    }
}

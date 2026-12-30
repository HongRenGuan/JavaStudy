package cn.ithrg.aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class ManEnhance {



    @Before("execution(* cn.ithrg.aop.Man.married(..))")
    public void method(){
        System.out.println("前四后八3");
    }
}

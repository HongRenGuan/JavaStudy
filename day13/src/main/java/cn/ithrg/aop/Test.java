package cn.ithrg.aop;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/*
    AOP：
        作用：不改变源码的情况下对类中功能增强
        jdk 提供了多态代理技术：
            代理：牛逼对象
            目标对象：弱鸡对象
        核心思想：学会创建代理
            1、自己创建代理：
                Object proxy = Proxy.newProxyInstance(ClassLoader loader, Class<?>[] interfaces, InvocationHandler h)
            2、让 AOP 帮你创建代理：
                概念：
                    连接点：指的所有的 IOC 容器中的所有类中的功能
                    切入点：那些想要被增强的功能叫做切入点
                    通知：增强的逻辑
                    织入类型：增强逻辑的织入方式（前置、后置、环绕。。。）
                    切面：切入点 + 通知 + 织入类型
                总结：我们只需要会写切面类，告知增强加入到哪些切入点jike
            如何让写切面呢？
                步骤：
                    1、导入 AOP 的起步依赖
                    2、开启 AOP ，在启动类上添加@EnableAspectJAutoProxy ===> 开启切面代理
                    3、定义切面类，使用@Aspect
                    4、在切面类中定义方法，方法上使用@Before 织入类型的注解，配置切入点表达式命中增强的方法即可。
 */
public class Test {
    public static void main(String[] args) {
        // 目标对象
        GuangXiMan guangXiMan = new GuangXiMan();
        // 创建代理对象
        Man proxy = (Man) Proxy.newProxyInstance(
                guangXiMan.getClass().getClassLoader(), // 类加载器
                new Class[]{Man.class}, // 目标对象实现的接口。其实实现了 Man 接口（这行代码跟 GuangXiMan.java 一样
                // 回调
                new InvocationHandler() {
                    @Override
                    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
                        if (method.getName().equals("married")) {
                            Object invoke = method.invoke(guangXiMan, args);
                            System.out.println("前四后八2");
                            return invoke;
                        } else {
                            return method.invoke(guangXiMan, args);
                        }
                    }
                }
        );
//        proxy.married();
        proxy.sleep();
    }
}

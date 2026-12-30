package cn.ithrg.aop;

import org.springframework.stereotype.Component;

@Component
public class GuangXiMan implements Man {

    @Override
    public void eat() {
        System.out.println("吃螺蛳粉");
    }

    @Override
    public void drink() {
        System.out.println("喝公文包");
    }

    @Override
    public void sleep() {
        System.out.println("睡地铺");
    }

    @Override
    public void married() {
        System.out.println("一张被子一铺床~~");
    }
}

package cn.ithrg.aop;

public class SuperGuangXiMan extends GuangXiMan {
    @Override
    public void married() {
        super.married();
        System.out.println("前四后八1");
    }
}

package cn.ithrg;

import cn.ithrg.aop.Man;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class AOPTest {
    @Autowired
    private Man man;

    @Test
    public void test(){
        man.married();
    }
}

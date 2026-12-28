package cn.ithrg;

import cn.ithrg.mapper.DeptMapper;
import cn.ithrg.mapper.UserMapper;
import cn.ithrg.pojo.Dept;
import cn.ithrg.pojo.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class UserMapperTest {

    /*    @Autowired
        private DeptMapper deptMapper;

        @Test
        public void testFindAll() {
            List<Dept> all = deptMapper.findAll();
            for (Dept dept : all) {
                System.out.println(dept);
            }
        }*/
    @Autowired
    private UserMapper userMapper;

    @Test
    public void testFindAll() {
        List<User> all = userMapper.findAll();
        for (User user : all) {
            System.out.println(user);
        }
    }
}

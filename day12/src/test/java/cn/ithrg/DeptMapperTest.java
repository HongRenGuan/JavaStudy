package cn.ithrg;

import cn.ithrg.mapper.DeptMapper;
import cn.ithrg.pojo.Dept;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class DeptMapperTest {

    @Autowired
    private DeptMapper deptMapper;

    @Test
    public void testFindAll() {
        List<Dept> all = deptMapper.findAll();
        for (Dept dept : all) {
            System.out.println(dept);
        }
    }
}

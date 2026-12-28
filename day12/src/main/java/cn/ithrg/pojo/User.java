package cn.ithrg.pojo;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class User {
    // 实体类
    private Integer id; // ID
    private String username; // 用户名
    //@JsonIgnore // 可以在响应数据的时候，屏蔽某些字段。（意思就是转 JSON 字符串的时候将这列给我忽略掉了）
    private String password; // 密码
    private String name; // 姓名
    private String phone; // 电话
    private String email; // 邮箱
    private Integer gender; // 性别
    private Integer status; // 状态
    private Integer deptId; // 部门ID
    private Integer roleId; // 角色ID
    private String image; // 图像
    private String remark; // 备注
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime; // 更新时间
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime; // 创建时间
    // User 表没有这两字段要标注一下（小公司的写法）
    @TableField(exist = false)
    private String deptName; // 部门名称
    @TableField(exist = false)
    private String roleName; // 角色名称
    @TableField(exist = false)
    private String roleLabel; // 角色标签

    // 一个员工一个部门
    private Dept dept;
}

package com.medeah.mapper;

import com.medeah.entity.Dept;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface DeptMapper {
    @Insert("insert into dept(name, status, create_time, update_time) values (#{name}, #{status}, #{createTime}, #{updateTime})")
    void add(Dept dept);

    void updateById(Dept dept);

    @Delete("delete from dept where id = #{id}")
    void deleteById(Integer id);

    @Select("select * from dept where id = #{id}")
    Dept getById(Integer id);

    @Select("select * from dept where status = 1")
    List<Dept> list();

    List<Dept> listPage(String name, Integer status, Integer offset, Integer pageSize);

    long countByNameAndStatus(String name, Integer status);
}

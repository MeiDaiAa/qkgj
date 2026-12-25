package com.medeah.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.medeah.common.PageResult;
import com.medeah.common.Result;
import com.medeah.entity.Dept;
import com.medeah.mapper.DeptMapper;
import com.medeah.service.IDeptService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class DeptService implements IDeptService {
    private final DeptMapper deptMapper;

    public DeptService(DeptMapper deptMapper) {
        this.deptMapper = deptMapper;
    }


    @Override
    public Result<Void> add(Dept dept) {
        dept.setCreateTime(LocalDateTime.now());
        dept.setUpdateTime(LocalDateTime.now());

        deptMapper.add(dept);

        return Result.success();
    }

    @Override
    public Result<Void> updateById(Dept dept) {
        dept.setUpdateTime(LocalDateTime.now());

        deptMapper.updateById(dept);

        return Result.success();
    }

    @Override
    public Result<Void> deleteById(Integer id) {
        deptMapper.deleteById(id);
        return Result.success();
    }

    @Override
    public Result<Dept> getById(Integer id) {
        return Result.success(deptMapper.getById(id));
    }

    @Override
    public Result<List<Dept>> list() {
        return Result.success(deptMapper.list());
    }

    @Override
    public Result<PageResult<Dept>> listByDTO(String name, Integer status, Integer page, Integer pageSize) {
        PageHelper.startPage(page, pageSize);

        Page<Dept> pageInfo = (Page<Dept>) deptMapper.listByDTO(name, status);

        return Result.success(PageResult.of(pageInfo.getTotal(), pageInfo.getResult()));
    }
}

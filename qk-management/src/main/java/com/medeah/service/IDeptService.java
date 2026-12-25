package com.medeah.service;

import com.medeah.common.PageResult;
import com.medeah.common.Result;
import com.medeah.entity.Dept;

import java.util.List;

public interface IDeptService {

    Result<Void> add(Dept dept);

    Result<Void> updateById(Dept dept);

    Result<Void> deleteById(Integer id);

    Result<Dept> getById(Integer id);

    Result<List<Dept>> list();

    Result<PageResult<Dept>> listByDTO(String name, Integer status, Integer page, Integer pageSize);
}

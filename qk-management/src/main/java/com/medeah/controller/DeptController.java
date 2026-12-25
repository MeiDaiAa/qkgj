package com.medeah.controller;

import com.medeah.common.PageResult;
import com.medeah.common.Result;
import com.medeah.entity.Dept;
import com.medeah.service.IDeptService;
import org.apache.ibatis.annotations.Delete;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/depts")
public class DeptController {
    private final IDeptService deptService;

    public DeptController(IDeptService deptService) {
        this.deptService = deptService;
    }

    @PostMapping
    public Result<Void> addDept(@RequestBody Dept dept) {
        return deptService.add(dept);
    }

    @PutMapping
    public Result<Void> updateDept(@RequestBody Dept dept){
        return deptService.updateById(dept);
    }

    @DeleteMapping("/{id}")
    public Result<Void> deleteDept(@PathVariable Integer id){
        return deptService.deleteById(id);
    }

    @GetMapping("/{id}")
    public Result<Dept> getById(@PathVariable Integer id){
        return deptService.getById(id);
    }

    @GetMapping("/list")
    public Result<List<Dept>> listDepts() {
        return deptService.list();
    }

    @GetMapping
    public Result<PageResult<Dept>> listByDTO(String name, Integer status, Integer page, Integer pageSize) {
        return deptService.listByDTO(name, status, page, pageSize);
    }
}

# 创建数据库
create database qk;
use qk;

# 创建部门表
create table dept(
    id int primary key auto_increment comment '部门ID',
    name varchar(20) not null unique comment '部门名称',
    status tinyint not null default 1 comment '状态,1:正常,0:禁用',
    create_time datetime not null comment '创建时间',
    update_time datetime not null comment '更新时间'
) comment '部门表';
# 插入模拟数据
insert into dept(name, status, create_time, update_time) values
('部门1', 1, now(), now()),
('部门2', 1, now(), now()),
('部门3', 1, now(), now());





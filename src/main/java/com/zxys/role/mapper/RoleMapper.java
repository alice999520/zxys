package com.zxys.role.mapper;

import com.zxys.role.entity.Role;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
* @author fuqiang
*/
@Mapper
public interface RoleMapper extends BaseMapper<Role> {

    List<Role> getRoleByUserId(String userId);
}





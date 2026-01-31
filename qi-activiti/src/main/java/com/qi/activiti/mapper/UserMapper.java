package com.qi.activiti.mapper;

import com.qi.activiti.domain.RoleVo;
import com.qi.activiti.domain.UserVo;

import java.util.List;

public interface UserMapper {

    /**
     * 查询用户列表数据
     * @return
     */
    List<UserVo> listUsersToWorkflow();

    /**
     * 查询角色列表
     * @return
     */
    List<RoleVo> queryAllSysRole();
}

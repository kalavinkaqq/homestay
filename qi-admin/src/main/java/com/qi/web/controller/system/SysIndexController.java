package com.qi.web.controller.system;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.qi.common.config.qiConfig;
import com.qi.common.utils.StringUtils;

/**
 * 首页
 *
 * @author qi
 */
@RestController
public class SysIndexController
{
    /** 系统基础配置 */
    @Autowired
    private qiConfig qiConfig;

    /**
     * 访问首页，提示语
     */
    @RequestMapping("/")
    public String index()
    {
        return StringUtils.format("欢迎使用{}后台管理框架，当前版本：v{}，请通过前端地址访问。", qiConfig.getName(), qiConfig.getVersion());
    }
}

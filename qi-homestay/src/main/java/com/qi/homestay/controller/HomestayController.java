package com.qi.homestay.controller;

import java.util.List;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;

import com.qi.common.core.domain.entity.SysUser;
import com.qi.common.utils.SecurityUtils;
import com.qi.homestay.mapper.HomestayMapper;
import com.qi.homestay.service.IHomestayService;
import com.qi.system.service.ISysUserService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.qi.common.annotation.Log;
import com.qi.common.core.controller.BaseController;
import com.qi.common.core.domain.AjaxResult;
import com.qi.common.enums.BusinessType;

import java.io.InputStream;

import org.springframework.web.multipart.MultipartFile;
import com.qi.homestay.domain.Homestay;
import com.qi.common.utils.poi.ExcelUtil;
import com.qi.common.core.page.TableDataInfo;

/**
 * 民宿Controller
 *
 * @author qi
 * @date 2026-01-26
 */
@RestController
@RequestMapping("/qi/homestay")
public class HomestayController extends BaseController {
    @Autowired
    private IHomestayService homestayService;

    @Autowired
    private ISysUserService sysUserService;

    @Resource
    private HomestayMapper homestayMapper;

    /**
     * 查询民宿列表
     */
    @GetMapping("/list")
    public TableDataInfo list(Homestay homestay) {
        startPage();
        if (SecurityUtils.hasRole("mer")){
            List<Homestay> list = homestayMapper.selectHomestayListByMerUserId(getUserId());
            return getDataTable(list);
        } else {
            List<Homestay> list = homestayService.selectHomestayList(homestay);
            return getDataTable(list);
        }
    }

    /**
     * 导出民宿列表
     */
    @Log(title = "民宿", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Homestay homestay) {
        List<Homestay> list = homestayService.selectHomestayList(homestay);
        ExcelUtil<Homestay> util = new ExcelUtil<Homestay>(Homestay.class);
        util.exportExcel(response, list, "民宿数据");
    }

    /**
     * 下载模板
     */
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response) {
        ExcelUtil<Homestay> util = new ExcelUtil<Homestay>(Homestay.class);
        util.importTemplateExcel(response, "民宿数据");
    }

    /**
     * 导入数据
     */
    @Log(title = "民宿", businessType = BusinessType.IMPORT)
    @PreAuthorize("@ss.hasPermi('qi:homestay:import')")
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file) throws Exception {
        ExcelUtil<Homestay> util = new ExcelUtil<Homestay>(Homestay.class);
        InputStream inputStream = file.getInputStream();
        List<Homestay> list = util.importExcel(inputStream);
        inputStream.close();
        int count = homestayService.batchInsertHomestay(list);
        return AjaxResult.success("导入成功" + count + "条信息！");
    }

    /**
     * 获取民宿详细信息
     */
    @GetMapping(value = "/{homestayId}")
    public AjaxResult getInfo(@PathVariable("homestayId") String homestayId) {
        return success(homestayService.selectHomestayByHomestayId(homestayId));
    }

    /**
     * 新增民宿
     */
    @Log(title = "民宿", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Homestay homestay) {
        return toAjax(homestayService.insertHomestay(homestay));
    }

    /**
     * 修改民宿
     */
    @Log(title = "民宿", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Homestay homestay) {
        return toAjax(homestayService.updateHomestay(homestay));
    }

    /**
     * 删除民宿
     */
    @Log(title = "民宿", businessType = BusinessType.DELETE)
    @DeleteMapping("/{homestayIds}")
    public AjaxResult remove(@PathVariable String[] homestayIds) {
        return toAjax(homestayService.deleteHomestayByHomestayIds(homestayIds));
    }

    /**
     * 通过景点ID查询附近民宿列表
     */
    @GetMapping(value = "/selectHomestayBySpotsId/{spotsId}")
    public AjaxResult selectHomestayBySpotsId(@PathVariable("spotsId") String spotsId) {
        List<Homestay> list = homestayService.selectHomestayBySpotsId(spotsId);
        return success(list);
    }

    /**
     * 查询民宿列表和民宿标签
     */
    @GetMapping("/selectHomestayOrTagsList")
    public AjaxResult selectHomestayOrTagsList() {
        List<Homestay> list = homestayService.selectHomestayOrTagsList();
        return success(list);
    }

    /**
     * 账户充值
     */
    @PutMapping(value = "/updateUserAmount/{amount}")
    public AjaxResult updateUserAmount(@PathVariable("amount") Double amount) {
        Long userId = getUserId();  //当前充值用户的userId
        Double balance = sysUserService.selectUserById(userId).getBalance(); //当前充值用户的余额
        SysUser user = new SysUser(); //new一个用户的实体类
        user.setUserId(userId);
        user.setBalance(balance + amount);
        sysUserService.updateUser(user);
        Double newBalance = user.getBalance(); //充值后的余额
        return success(newBalance);
    }

}

package com.qi.evaluate.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;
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
import com.qi.evaluate.domain.Evaluate;
import com.qi.evaluate.service.IEvaluateService;
import com.qi.common.utils.poi.ExcelUtil;
import com.qi.common.core.page.TableDataInfo;

/**
 * 民宿评价Controller
 *
 * @author qi
 * @date 2026-01-29
 */
@RestController
@RequestMapping("/qi/evaluate")
public class EvaluateController extends BaseController
{
    @Autowired
    private IEvaluateService evaluateService;

    /**
     * 查询民宿评价列表
     */
    @GetMapping("/list")
    public TableDataInfo list(Evaluate evaluate)
    {
        startPage();
        List<Evaluate> list = evaluateService.selectEvaluateList(evaluate);
        return getDataTable(list);
    }

    /**
     * 导出民宿评价列表
     */
    @Log(title = "民宿评价", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Evaluate evaluate)
    {
        List<Evaluate> list = evaluateService.selectEvaluateList(evaluate);
        ExcelUtil<Evaluate> util = new ExcelUtil<Evaluate>(Evaluate.class);
        util.exportExcel(response, list, "民宿评价数据");
    }

    /**
     * 下载模板
     */
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response)
    {
        ExcelUtil<Evaluate> util = new ExcelUtil<Evaluate>(Evaluate.class);
        util.importTemplateExcel(response, "民宿评价数据");
    }

    /**
     * 导入数据
     */
    @Log(title = "民宿评价", businessType = BusinessType.IMPORT)
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file) throws Exception
    {
        ExcelUtil<Evaluate> util = new ExcelUtil<Evaluate>(Evaluate.class);
        InputStream inputStream = file.getInputStream();
        List<Evaluate> list = util.importExcel(inputStream );
        inputStream.close();
        int count = evaluateService.batchInsertEvaluate(list);
        return AjaxResult.success("导入成功" + count + "条信息！");
    }

    /**
     * 获取民宿评价详细信息
     */
    @GetMapping(value = "/{evaluateId}")
    public AjaxResult getInfo(@PathVariable("evaluateId") String evaluateId)
    {
        return success(evaluateService.selectEvaluateByEvaluateId(evaluateId));
    }

    /**
     * 新增民宿评价
     */
    @Log(title = "民宿评价", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Evaluate evaluate)
    {
        return toAjax(evaluateService.insertEvaluate(evaluate));
    }

    /**
     * 修改民宿评价
     */
    @Log(title = "民宿评价", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Evaluate evaluate)
    {
        return toAjax(evaluateService.updateEvaluate(evaluate));
    }

    /**
     * 删除民宿评价
     */
    @Log(title = "民宿评价", businessType = BusinessType.DELETE)
	@DeleteMapping("/{evaluateIds}")
    public AjaxResult remove(@PathVariable String[] evaluateIds)
    {
        return toAjax(evaluateService.deleteEvaluateByEvaluateIds(evaluateIds));
    }

    /**
     * 根据民宿ID查询评价
     */
    @GetMapping("/selectEvaluateByHomestayId/{homestayId}")
    public AjaxResult selectEvaluateByHomestayId(@PathVariable("homestayId") String homestayId)
    {
        return success(evaluateService.selectEvaluateByHomestayId(homestayId));
    }
}

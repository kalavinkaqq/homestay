package com.qi.evaluate.service;

import java.util.List;
import com.qi.evaluate.domain.Evaluate;

/**
 * 民宿评价Service接口
 *
 * @author qi
 * @date 2026-01-29
 */
public interface IEvaluateService
{
    /**
     * 查询民宿评价
     *
     * @param evaluateId 民宿评价主键
     * @return 民宿评价
     */
    public Evaluate selectEvaluateByEvaluateId(String evaluateId);

    /**
     * 查询民宿评价列表
     *
     * @param evaluate 民宿评价
     * @return 民宿评价集合
     */
    public List<Evaluate> selectEvaluateList(Evaluate evaluate);

    /**
     * 新增民宿评价
     *
     * @param evaluate 民宿评价
     * @return 结果
     */
    public int insertEvaluate(Evaluate evaluate);

    /**
     * 批量新增民宿评价
     *
     * @param evaluates 民宿评价List
     * @return 结果
     */
    public int batchInsertEvaluate(List<Evaluate> evaluates);

    /**
     * 修改民宿评价
     *
     * @param evaluate 民宿评价
     * @return 结果
     */
    public int updateEvaluate(Evaluate evaluate);

    /**
     * 批量删除民宿评价
     *
     * @param evaluateIds 需要删除的民宿评价主键集合
     * @return 结果
     */
    public int deleteEvaluateByEvaluateIds(String[] evaluateIds);

    /**
     * 删除民宿评价信息
     *
     * @param evaluateId 民宿评价主键
     * @return 结果
     */
    public int deleteEvaluateByEvaluateId(String evaluateId);

    /**
     * 根据民宿ID查询评价
     *
     * @param homestayId 民宿ID
     * @return 评价集合
     */
     List<Evaluate> selectEvaluateByHomestayId(String homestayId);
}

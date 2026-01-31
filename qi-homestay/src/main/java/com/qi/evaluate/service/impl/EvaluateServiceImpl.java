package com.qi.evaluate.service.impl;

import java.util.List;

import com.qi.common.annotation.DataScope;
import com.qi.common.utils.DateUtils;
import com.qi.common.utils.uuid.IdUtils;
import com.qi.evaluate.domain.Evaluate;
import com.qi.evaluate.mapper.EvaluateMapper;
import com.qi.evaluate.service.IEvaluateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.apache.ibatis.session.ExecutorType;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.springframework.util.CollectionUtils;

import static com.qi.common.utils.SecurityUtils.getUserId;

/**
 * 民宿评价Service业务层处理
 *
 * @author qi
 * @date 2026-01-29
 */
@Service
public class EvaluateServiceImpl implements IEvaluateService
{
    @Autowired
    private EvaluateMapper evaluateMapper;

    @Autowired
    private SqlSessionFactory sqlSessionFactory;

    /**
     * 查询民宿评价
     *
     * @param evaluateId 民宿评价主键
     * @return 民宿评价
     */
    @Override
    public Evaluate selectEvaluateByEvaluateId(String evaluateId)
    {
        return evaluateMapper.selectEvaluateByEvaluateId(evaluateId);
    }

    /**
     * 查询民宿评价列表
     *
     * @param evaluate 民宿评价
     * @return 民宿评价
     */
    @Override
    @DataScope(userAlias = "h")
    public List<Evaluate> selectEvaluateList(Evaluate evaluate)
    {
        return evaluateMapper.selectEvaluateList(evaluate);
    }

    /**
     * 新增民宿评价
     *
     * @param evaluate 民宿评价
     * @return 结果
     */
    @Override
    public int insertEvaluate(Evaluate evaluate)
    {
        evaluate.setCreateTime(DateUtils.getNowDate());
        evaluate.setEvaluateId(IdUtils.fastSimpleUUID());
        evaluate.setUserId(Math.toIntExact(getUserId()));
        return evaluateMapper.insertEvaluate(evaluate);
    }

    /**
     * 批量新增民宿评价
     *
     * @param evaluates 民宿评价List
     * @return 结果
     */
    @Override
    public int batchInsertEvaluate(List<Evaluate> evaluates)
    {
        SqlSession sqlSession = sqlSessionFactory.openSession(ExecutorType.BATCH, false);
        int count = 0;
        if (!CollectionUtils.isEmpty(evaluates)) {
            try {
                for (int i = 0; i < evaluates.size(); i++) {
                    int row = evaluateMapper.insertEvaluate(evaluates.get(i));
                    // 防止内存溢出，每100次提交一次,并清除缓存
                    boolean bool = (i >0 && i%100 == 0) || i == evaluates.size() - 1;
                    if (bool){
                        sqlSession.commit();
                        sqlSession.clearCache();
                    }
                    count = i + 1;
                }
            }catch (Exception e){
                e.printStackTrace();
                // 没有提交的数据可以回滚
                sqlSession.rollback();
            }finally {
                sqlSession.close();
                return count;
            }
        }
        return count;
    }

    /**
     * 修改民宿评价
     *
     * @param evaluate 民宿评价
     * @return 结果
     */
    @Override
    public int updateEvaluate(Evaluate evaluate)
    {
        return evaluateMapper.updateEvaluate(evaluate);
    }

    /**
     * 批量删除民宿评价
     *
     * @param evaluateIds 需要删除的民宿评价主键
     * @return 结果
     */
    @Override
    public int deleteEvaluateByEvaluateIds(String[] evaluateIds)
    {
        return evaluateMapper.deleteEvaluateByEvaluateIds(evaluateIds);
    }

    /**
     * 删除民宿评价信息
     *
     * @param evaluateId 民宿评价主键
     * @return 结果
     */
    @Override
    public int deleteEvaluateByEvaluateId(String evaluateId)
    {
        return evaluateMapper.deleteEvaluateByEvaluateId(evaluateId);
    }

     /**
     * 根据民宿ID查询评价
     *
     * @param homestayId 民宿ID
     * @return 评价集合
     */
    @Override
    public List<Evaluate> selectEvaluateByHomestayId(String homestayId) {
        return evaluateMapper.selectEvaluateByHomestayId(homestayId);
    }
}

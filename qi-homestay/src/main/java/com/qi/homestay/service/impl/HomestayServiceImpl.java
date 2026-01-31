package com.qi.homestay.service.impl;

import java.util.List;

import com.qi.common.annotation.DataScope;
import com.qi.common.utils.uuid.IdUtils;
import com.qi.homestay.domain.HomestayTags;
import com.qi.homestay.mapper.HomestayMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

import com.qi.common.utils.StringUtils;
import org.springframework.transaction.annotation.Transactional;
import com.qi.homestay.domain.Homestay;
import com.qi.homestay.service.IHomestayService;
import org.apache.ibatis.session.ExecutorType;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.springframework.util.CollectionUtils;

import static com.qi.common.utils.SecurityUtils.getUserId;

/**
 * 民宿Service业务层处理
 *
 * @author qi
 * @date 2026-01-26
 */
@Service
public class HomestayServiceImpl implements IHomestayService {
    @Autowired
    private HomestayMapper homestayMapper;

    @Autowired
    private SqlSessionFactory sqlSessionFactory;

    /**
     * 查询民宿
     *
     * @param homestayId 民宿主键
     * @return 民宿
     */
    @Override
    public Homestay selectHomestayByHomestayId(String homestayId) {
        return homestayMapper.selectHomestayByHomestayId(homestayId);
    }

    /**
     * 查询民宿列表
     *
     * @param homestay 民宿
     * @return 民宿
     */
    @Override
    public List<Homestay> selectHomestayList(Homestay homestay) {
        return homestayMapper.selectHomestayList(homestay);
    }

    /**
     * 新增民宿
     *
     * @param homestay 民宿
     * @return 结果
     */
    @Transactional
    @Override
    public int insertHomestay(Homestay homestay) {
        homestay.setHomestayId(IdUtils.fastSimpleUUID());
        homestay.setUserId(Math.toIntExact(getUserId()));
        int rows = homestayMapper.insertHomestay(homestay);
        insertHomestayTags(homestay);
        return rows;
    }

    /**
     * 批量新增民宿
     *
     * @param homestays 民宿List
     * @return 结果
     */
    @Override
    public int batchInsertHomestay(List<Homestay> homestays) {
        SqlSession sqlSession = sqlSessionFactory.openSession(ExecutorType.BATCH, false);
        int count = 0;
        if (!CollectionUtils.isEmpty(homestays)) {
            try {
                for (int i = 0; i < homestays.size(); i++) {
                    int row = homestayMapper.insertHomestay(homestays.get(i));
                    // 防止内存溢出，每100次提交一次,并清除缓存
                    boolean bool = (i > 0 && i % 100 == 0) || i == homestays.size() - 1;
                    if (bool) {
                        sqlSession.commit();
                        sqlSession.clearCache();
                    }
                    count = i + 1;
                }
            } catch (Exception e) {
                e.printStackTrace();
                // 没有提交的数据可以回滚
                sqlSession.rollback();
            } finally {
                sqlSession.close();
                return count;
            }
        }
        return count;
    }

    /**
     * 修改民宿
     *
     * @param homestay 民宿
     * @return 结果
     */
    @Transactional
    @Override
    public int updateHomestay(Homestay homestay) {
        homestayMapper.deleteHomestayTagsByHomestayId(homestay.getHomestayId());
        insertHomestayTags(homestay);
        return homestayMapper.updateHomestay(homestay);
    }

    /**
     * 批量删除民宿
     *
     * @param homestayIds 需要删除的民宿主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteHomestayByHomestayIds(String[] homestayIds) {
        homestayMapper.deleteHomestayTagsByHomestayIds(homestayIds);
        return homestayMapper.deleteHomestayByHomestayIds(homestayIds);
    }

    /**
     * 删除民宿信息
     *
     * @param homestayId 民宿主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteHomestayByHomestayId(String homestayId) {
        homestayMapper.deleteHomestayTagsByHomestayId(homestayId);
        return homestayMapper.deleteHomestayByHomestayId(homestayId);
    }

     /**
     * 通过景点ID查询附近民宿列表
     *
     * @param spotsId 景点主键
     * @return
     */
    @Override
    public List<Homestay> selectHomestayBySpotsId(String spotsId) {
        return homestayMapper.selectHomestayBySpotsId(spotsId);
    }

     /**
     * 查询民宿列表和民宿标签
     *
     * @return 结果
     */
    @Override
    public List<Homestay> selectHomestayOrTagsList() {
        return homestayMapper.selectHomestayOrTagsList();
    }

    /**
     * 新增民宿标签信息
     *
     * @param homestay 民宿对象
     */
    public void insertHomestayTags(Homestay homestay) {
        List<HomestayTags> homestayTagsList = homestay.getHomestayTagsList();
        String homestayId = homestay.getHomestayId();
        if (StringUtils.isNotNull(homestayTagsList)) {
            List<HomestayTags> list = new ArrayList<HomestayTags>();
            for (HomestayTags homestayTags : homestayTagsList) {
                homestayTags.setHomestayId(homestayId);
                list.add(homestayTags);
            }
            if (list.size() > 0) {
                homestayMapper.batchHomestayTags(list);
            }
        }
    }
}

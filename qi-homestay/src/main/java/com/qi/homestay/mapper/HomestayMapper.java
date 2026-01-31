package com.qi.homestay.mapper;

import java.util.List;
import com.qi.homestay.domain.Homestay;
import com.qi.homestay.domain.HomestayTags;
import org.apache.ibatis.annotations.Param;

/**
 * 民宿Mapper接口
 * 
 * @author qi
 * @date 2026-01-26
 */
public interface HomestayMapper 
{
    /**
     * 查询民宿
     * 
     * @param homestayId 民宿主键
     * @return 民宿
     */
    public Homestay selectHomestayByHomestayId(String homestayId);

    /**
     * 查询民宿列表
     * 
     * @param homestay 民宿
     * @return 民宿集合
     */
    public List<Homestay> selectHomestayList(Homestay homestay);

    /**
     * 新增民宿
     * 
     * @param homestay 民宿
     * @return 结果
     */
    public int insertHomestay(Homestay homestay);

    /**
     * 修改民宿
     * 
     * @param homestay 民宿
     * @return 结果
     */
    public int updateHomestay(Homestay homestay);

    /**
     * 删除民宿
     * 
     * @param homestayId 民宿主键
     * @return 结果
     */
    public int deleteHomestayByHomestayId(String homestayId);

    /**
     * 批量删除民宿
     * 
     * @param homestayIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteHomestayByHomestayIds(String[] homestayIds);

    /**
     * 批量删除民宿标签
     * 
     * @param homestayIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteHomestayTagsByHomestayIds(String[] homestayIds);
    
    /**
     * 批量新增民宿标签
     * 
     * @param homestayTagsList 民宿标签列表
     * @return 结果
     */
    public int batchHomestayTags(List<HomestayTags> homestayTagsList);
    

    /**
     * 通过民宿主键删除民宿标签信息
     * 
     * @param homestayId 民宿ID
     * @return 结果
     */
    public int deleteHomestayTagsByHomestayId(String homestayId);

     /**
     * 通过景点ID查询附近民宿列表
     *
     * @param spotsId 景点主键
     * @return 民宿集合
     */
    List<Homestay> selectHomestayBySpotsId(String spotsId);

     /**
     * 查询民宿列表和民宿标签
     *
     * @return 结果
     */
    List<Homestay> selectHomestayOrTagsList();

     /**
     * 查询商家自己的民宿列表
     *
     * @param userId 商家用户ID
     * @return 民宿集合
     */
    List<Homestay> selectHomestayListByMerUserId(@Param("userId") Long userId);
}

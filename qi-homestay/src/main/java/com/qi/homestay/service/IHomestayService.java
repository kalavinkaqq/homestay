package com.qi.homestay.service;

import java.util.List;
import com.qi.homestay.domain.Homestay;

/**
 * 民宿Service接口
 *
 * @author qi
 * @date 2026-01-26
 */
public interface IHomestayService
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
     * 批量新增民宿
     *
     * @param homestays 民宿List
     * @return 结果
     */
    public int batchInsertHomestay(List<Homestay> homestays);

    /**
     * 修改民宿
     *
     * @param homestay 民宿
     * @return 结果
     */
    public int updateHomestay(Homestay homestay);

    /**
     * 批量删除民宿
     *
     * @param homestayIds 需要删除的民宿主键集合
     * @return 结果
     */
    public int deleteHomestayByHomestayIds(String[] homestayIds);

    /**
     * 删除民宿信息
     *
     * @param homestayId 民宿主键
     * @return 结果
     */
    public int deleteHomestayByHomestayId(String homestayId);

     /**
     * 通过景点ID查询附近民宿列表
     *
     * @param spotsId 景点主键
     * @return
     */
    List<Homestay> selectHomestayBySpotsId(String spotsId);

     /**
     * 查询民宿列表和民宿标签
     *
     * @return 结果
     */
    List<Homestay> selectHomestayOrTagsList();
}

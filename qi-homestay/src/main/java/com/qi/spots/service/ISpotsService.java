package com.qi.spots.service;

import java.util.List;
import com.qi.spots.domain.Spots;

/**
 * 景点Service接口
 *
 * @author qi
 * @date 2026-01-24
 */
public interface ISpotsService
{
    /**
     * 查询景点
     *
     * @param spotsId 景点主键
     * @return 景点
     */
    public Spots selectSpotsBySpotsId(String spotsId);

    /**
     * 查询景点列表
     *
     * @param spots 景点
     * @return 景点集合
     */
    public List<Spots> selectSpotsList(Spots spots);

    /**
     * 新增景点
     *
     * @param spots 景点
     * @return 结果
     */
    public int insertSpots(Spots spots);

    /**
     * 批量新增景点
     *
     * @param spotss 景点List
     * @return 结果
     */
    public int batchInsertSpots(List<Spots> spotss);

    /**
     * 修改景点
     *
     * @param spots 景点
     * @return 结果
     */
    public int updateSpots(Spots spots);

    /**
     * 批量删除景点
     *
     * @param spotsIds 需要删除的景点主键集合
     * @return 结果
     */
    public int deleteSpotsBySpotsIds(String[] spotsIds);

    /**
     * 删除景点信息
     *
     * @param spotsId 景点主键
     * @return 结果
     */
    public int deleteSpotsBySpotsId(String spotsId);

    /**
     * 查询景点列表(包括景点标签)
     *
     * @param spots 景点
     * @return
     */
    List<Spots> selectSpotsOrTagList(Spots spots);

     /**
     * 不分页查询景点列表
     * @return
     */
    List<Spots> selectSpotsByList();
}

package com.qi.spots.domain;

import java.util.List;
import com.qi.common.annotation.Excel;
import lombok.*;
import com.qi.common.core.domain.BaseEntity;

/**
 * 景点对象 spots
 *
 * @author qi
 * @date 2026-01-24
 */
@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Spots extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 景点ID */
    private String spotsId;

    /** 景点名称 */
    @Excel(name = "景点名称")
    private String name;

    /** 所在城市 */
    @Excel(name = "所在城市")
    private String city;

    /** 详细地址 */
    @Excel(name = "详细地址")
    private String location;

    /** 景点图片 */
    @Excel(name = "景点图片")
    private String image;

    /** 景点描述 */
    @Excel(name = "景点描述")
    private String description;

    /** 开放时间 */
    @Excel(name = "开放时间")
    private String openingHours;

    /** 景点标签信息 */
    private List<SpotsTags> spotsTagsList;


}

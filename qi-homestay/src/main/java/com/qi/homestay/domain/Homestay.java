package com.qi.homestay.domain;

import java.util.List;
import com.qi.common.annotation.Excel;
import lombok.*;
import com.qi.common.core.domain.BaseEntity;

/**
 * 民宿对象 homestay
 *
 * @author qi
 * @date 2026-01-26
 */
@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Homestay extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 民宿ID */
    private String homestayId;

    /** 民宿名称 */
    @Excel(name = "民宿名称")
    private String title;

    /** 每晚单价 */
    @Excel(name = "每晚单价")
    private Integer price;

    /** 所在城市 */
    @Excel(name = "所在城市")
    private String city;

    /** 附近景点 */
    @Excel(name = "附近景点")
    private String near;

    /** 详细地址 */
    @Excel(name = "详细地址")
    private String location;

    /** 民宿照片 */
    @Excel(name = "民宿照片")
    private String image;

    /** 设施服务 */
    @Excel(name = "设施服务")
    private String facilities;

    /** 民宿介绍 */
    @Excel(name = "民宿介绍")
    private String description;

    /** 用户ID */
    private Integer userId;

    /** 附近景点名称 */
    private String spotsName;

    /** 民宿标签信息 */
    private List<HomestayTags> homestayTagsList;

    /** 商家的用户ID */
    private Long merUserId;

    public void selectHomestayListByMerUserId(Long userId) {
    }
}

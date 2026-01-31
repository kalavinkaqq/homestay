package com.qi.orders.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.qi.common.annotation.Excel;
import lombok.*;
import com.qi.common.core.domain.BaseEntity;

/**
 * 民宿订单对象 orders
 *
 * @author qi
 * @date 2026-01-27
 */
@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Orders extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 订单ID */
    private String orderId;

    /** 入住日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "入住日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date checkInDate;

    /** 退房日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "退房日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date checkOutDate;

    /** 天数 */
    @Excel(name = "天数")
    private Integer days;

    /** 订单状态 */
    @Excel(name = "订单状态")
    private String status;

    /** 民宿ID */
    @Excel(name = "民宿ID")
    private String homestayId;

    /** 预订人ID */
    @Excel(name = "预订人ID")
    private Integer userId;

    /** 总价 */
    @Excel(name = "总价")
    private Integer totalAmount;

     /** 民宿名称 */
    @Excel(name = "民宿名称")
    private String title;

     /** 地址 */
    @Excel(name = "地址")
    private String location;

     /** 每晚单价 */
    @Excel(name = "每晚单价")
    private Integer price;

    /** 商家的用户ID */
    private Long merUserId;

}

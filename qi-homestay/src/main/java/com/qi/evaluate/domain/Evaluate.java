package com.qi.evaluate.domain;

import java.math.BigDecimal;
import com.qi.common.annotation.Excel;
import lombok.*;
import com.qi.common.core.domain.BaseEntity;

/**
 * 民宿评价对象 evaluate
 *
 * @author qi
 * @date 2026-01-29
 */
@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Evaluate extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 民宿评价ID */
    private String evaluateId;

    /** 民宿ID */
    @Excel(name = "民宿ID")
    private String homestayId;

    /** 评分 */
    @Excel(name = "评分")
    private BigDecimal rating;

    /** 评价 */
    @Excel(name = "评价")
    private String content;

    /** 用户ID */
    @Excel(name = "用户ID")
    private Integer userId;

    /** 用户昵称 */
    @Excel(name = "用户昵称")
    private String nickName;

    /** 用户头像地址 */
    @Excel(name = "用户头像地址")
    private String image;

}

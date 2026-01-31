package com.qi.merchant.domain;

import com.qi.common.annotation.Excel;
import lombok.*;
import com.qi.common.core.domain.BaseEntity;

/**
 * 商家对象 merchant
 *
 * @author qi
 * @date 2026-01-25
 */
@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Merchant extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 商家ID */
    private String merchantId;

    /** 法人姓名 */
    @Excel(name = "法人姓名")
    private String legalPerson;

    /** 联系电话 */
    @Excel(name = "联系电话")
    private String phone;

    /** 营业执照 */
    @Excel(name = "营业执照")
    private String businessLicense;

    /** 法人身份证 */
    @Excel(name = "法人身份证")
    private String legalPersonCard;

    /** 认证状态 */
    @Excel(name = "认证状态")
    private String state;

    /** 用户ID */
    private Integer userId;


}

package com.qi.homestay.domain;

import com.qi.common.annotation.Excel;
import lombok.*;
import com.qi.common.core.domain.BaseEntity;
/**
 * 民宿标签对象 homestay_tags
 *
 * @author qi
 * @date 2026-01-26
 */
@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
public class HomestayTags extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 民宿标签ID */
    private Integer tagsId;

    /** 民宿ID */
    @Excel(name = "民宿ID")
    private String homestayId;

    /** 民宿标签 */
    @Excel(name = "民宿标签")
    private String tag;


}

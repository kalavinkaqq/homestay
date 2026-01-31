package com.qi.spots.domain;

import com.qi.common.annotation.Excel;
import lombok.*;
import com.qi.common.core.domain.BaseEntity;
/**
 * 景点标签对象 spots_tags
 *
 * @author qi
 * @date 2026-01-24
 */
@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
public class SpotsTags extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 标签ID */
    private Integer tagsId;

    /** 景点ID */
    @Excel(name = "景点ID")
    private String spotsId;

    /** 标签名称 */
    @Excel(name = "标签名称")
    private String tag;


}

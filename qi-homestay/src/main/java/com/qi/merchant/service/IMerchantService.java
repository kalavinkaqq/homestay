package com.qi.merchant.service;

import java.util.List;
import com.qi.merchant.domain.Merchant;

/**
 * 商家Service接口
 *
 * @author qi
 * @date 2026-01-25
 */
public interface IMerchantService
{
    /**
     * 查询商家
     *
     * @param merchantId 商家主键
     * @return 商家
     */
    public Merchant selectMerchantByMerchantId(String merchantId);

    /**
     * 查询商家列表
     *
     * @param merchant 商家
     * @return 商家集合
     */
    public List<Merchant> selectMerchantList(Merchant merchant);

    /**
     * 新增商家
     *
     * @param merchant 商家
     * @return 结果
     */
    public int insertMerchant(Merchant merchant);

    /**
     * 批量新增商家
     *
     * @param merchants 商家List
     * @return 结果
     */
    public int batchInsertMerchant(List<Merchant> merchants);

    /**
     * 修改商家
     *
     * @param merchant 商家
     * @return 结果
     */
    public int updateMerchant(Merchant merchant);

    /**
     * 批量删除商家
     *
     * @param merchantIds 需要删除的商家主键集合
     * @return 结果
     */
    public int deleteMerchantByMerchantIds(String[] merchantIds);

    /**
     * 删除商家信息
     *
     * @param merchantId 商家主键
     * @return 结果
     */
    public int deleteMerchantByMerchantId(String merchantId);

    /**
     * 查询商家表中是否存在某个 userId
     * @param userId
     * @return
     */
    Integer selectMerchantWhereUserId(Integer userId);

    /**
     * 根据userId查询商家信息
     * @param userId
     * @return
     */
    Merchant selectMerchantByUserId(Integer userId);
}

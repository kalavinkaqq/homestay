package com.qi.orders.service;

import java.util.List;
import com.qi.orders.domain.Orders;

/**
 * 民宿订单Service接口
 *
 * @author qi
 * @date 2026-01-27
 */
public interface IOrdersService
{
    /**
     * 查询民宿订单
     *
     * @param orderId 民宿订单主键
     * @return 民宿订单
     */
    public Orders selectOrdersByOrderId(String orderId);

    /**
     * 查询民宿订单列表
     *
     * @param orders 民宿订单
     * @return 民宿订单集合
     */
    public List<Orders> selectOrdersList(Orders orders);

    /**
     * 新增民宿订单
     *
     * @param orders 民宿订单
     * @return 结果
     */
    public int insertOrders(Orders orders);

    /**
     * 批量新增民宿订单
     *
     * @param orderss 民宿订单List
     * @return 结果
     */
    public int batchInsertOrders(List<Orders> orderss);

    /**
     * 修改民宿订单
     *
     * @param orders 民宿订单
     * @return 结果
     */
    public int updateOrders(Orders orders);

    /**
     * 批量删除民宿订单
     *
     * @param orderIds 需要删除的民宿订单主键集合
     * @return 结果
     */
    public int deleteOrdersByOrderIds(String[] orderIds);

    /**
     * 删除民宿订单信息
     *
     * @param orderId 民宿订单主键
     * @return 结果
     */
    public int deleteOrdersByOrderId(String orderId);

}

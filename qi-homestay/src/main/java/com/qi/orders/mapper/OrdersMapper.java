package com.qi.orders.mapper;

import java.util.List;
import com.qi.orders.domain.Orders;

/**
 * 民宿订单Mapper接口
 * 
 * @author qi
 * @date 2026-01-27
 */
public interface OrdersMapper 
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
     * 修改民宿订单
     * 
     * @param orders 民宿订单
     * @return 结果
     */
    public int updateOrders(Orders orders);

    /**
     * 删除民宿订单
     * 
     * @param orderId 民宿订单主键
     * @return 结果
     */
    public int deleteOrdersByOrderId(String orderId);

    /**
     * 批量删除民宿订单
     * 
     * @param orderIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteOrdersByOrderIds(String[] orderIds);

}

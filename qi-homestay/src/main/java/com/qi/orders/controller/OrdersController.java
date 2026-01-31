package com.qi.orders.controller;

import java.util.Date;
import java.util.List;
import javax.servlet.http.HttpServletResponse;

import cn.hutool.core.date.DateUnit;
import cn.hutool.core.date.DateUtil;
import com.qi.common.core.domain.entity.SysUser;
import com.qi.common.utils.SecurityUtils;
import com.qi.homestay.domain.Homestay;
import com.qi.homestay.service.IHomestayService;
import com.qi.orders.domain.Orders;
import com.qi.orders.service.IOrdersService;
import com.qi.system.service.ISysUserService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.qi.common.annotation.Log;
import com.qi.common.core.controller.BaseController;
import com.qi.common.core.domain.AjaxResult;
import com.qi.common.enums.BusinessType;
import java.io.InputStream;
import org.springframework.web.multipart.MultipartFile;
import com.qi.common.utils.poi.ExcelUtil;
import com.qi.common.core.page.TableDataInfo;

/**
 * 民宿订单Controller
 *
 * @author qi
 * @date 2026-01-27
 */
@RestController
@RequestMapping("/qi/orders")
public class OrdersController extends BaseController
{
    @Autowired
    private IOrdersService ordersService;

    @Autowired
    private IHomestayService homestayService;

    @Autowired
    private ISysUserService userService;

    /**
     * 查询民宿订单列表
     */
    @GetMapping("/list")
    public TableDataInfo list(Orders orders)
    {
        startPage();
        if (SecurityUtils.hasRole("mer")){
            orders.setMerUserId(getUserId());
        }
        List<Orders> list = ordersService.selectOrdersList(orders);
        return getDataTable(list);
    }


    /**
     * 导出民宿订单列表
     */
    @Log(title = "民宿订单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Orders orders)
    {
        List<Orders> list = ordersService.selectOrdersList(orders);
        ExcelUtil<Orders> util = new ExcelUtil<Orders>(Orders.class);
        util.exportExcel(response, list, "民宿订单数据");
    }

    /**
     * 下载模板
     */
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response)
    {
        ExcelUtil<Orders> util = new ExcelUtil<Orders>(Orders.class);
        util.importTemplateExcel(response, "民宿订单数据");
    }

    /**
     * 导入数据
     */
    @Log(title = "民宿订单", businessType = BusinessType.IMPORT)
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file) throws Exception
    {
        ExcelUtil<Orders> util = new ExcelUtil<Orders>(Orders.class);
        InputStream inputStream = file.getInputStream();
        List<Orders> list = util.importExcel(inputStream );
        inputStream.close();
        int count = ordersService.batchInsertOrders(list);
        return AjaxResult.success("导入成功" + count + "条信息！");
    }

    /**
     * 获取民宿订单详细信息
     */
    @GetMapping(value = "/{orderId}")
    public AjaxResult getInfo(@PathVariable("orderId") String orderId)
    {
        return success(ordersService.selectOrdersByOrderId(orderId));
    }

    /**
     * 新增民宿订单
     */
    @Log(title = "民宿订单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Orders orders)
    {
        Date checkInDate = orders.getCheckInDate();// 入住日期
        Date checkOutDate = orders.getCheckOutDate();// 退房日期
        Integer between = Math.toIntExact(DateUtil.between(checkInDate, checkOutDate, DateUnit.DAY)); //总天数
        orders.setDays(between);
        String homestayId = orders.getHomestayId(); //民宿ID
        Homestay homestay = homestayService.selectHomestayByHomestayId(homestayId); //根据民宿ID查询到的民宿信息
        Integer price = homestay.getPrice(); //该民宿每晚的单价
        int totalAmount = price * between; //总价
        orders.setTotalAmount(totalAmount);
        return toAjax(ordersService.insertOrders(orders));
    }

    /**
     * 修改民宿订单
     */
    @Log(title = "民宿订单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Orders orders)
    {
        return toAjax(ordersService.updateOrders(orders));
    }

    /**
     * 删除民宿订单
     */
    @Log(title = "民宿订单", businessType = BusinessType.DELETE)
	@DeleteMapping("/{orderIds}")
    public AjaxResult remove(@PathVariable String[] orderIds)
    {
        return toAjax(ordersService.deleteOrdersByOrderIds(orderIds));
    }

    /**
     * 订单支付
     */
    @Log(title = "订单支付", businessType = BusinessType.UPDATE)
    @PutMapping("/payOrder/{orderId}")
    public AjaxResult payOrder(@PathVariable String orderId) {
        //根据订单ID查询订单的详情数据
        Orders orders = ordersService.selectOrdersByOrderId(orderId);
        Integer PayerUserId = orders.getUserId(); //支付人的userId
        Integer totalAmount = orders.getTotalAmount(); //订单的总价
        String homestayId = orders.getHomestayId(); //民宿ID
        Integer homestayUserId = homestayService.selectHomestayByHomestayId(homestayId).getUserId(); //商家的userID
        SysUser payUser = userService.selectUserById(Long.valueOf(PayerUserId)); //支付人的详情信息
        Double payUserBalance = payUser.getBalance(); //支付人当前的账户余额
        SysUser homestayUser = userService.selectUserById(Long.valueOf(homestayUserId)); //商家的详情信息
        Double homestayUserBalance = homestayUser.getBalance(); //商家当前的账户余额
        //如果订单总价大于支付人的账户余额, 代表账户余额不足, 返回一个提示词
        if (totalAmount > payUserBalance) {
            return error("账户余额不足, 请充值!");
        }else {
            //如果订单总价小于账户余额, 代表可以进行支付, 进行下一步
            //支付人的余额进行扣费, 余额 - 订单总价
            payUser.setBalance(payUserBalance - totalAmount);
            userService.updateUser(payUser); //更新支付人的余额
            //商家的余额 = 订单支付前的商家余额 + 订单总价
            homestayUser.setBalance(homestayUserBalance + totalAmount);
            homestayUser.setRoleIds(new Long[] {6L});
            userService.updateUser(homestayUser); //更新商家的余额
            //订单在支付完成后, 支付状态应该变为 '已预订'
            Orders payOrder = new Orders();
            payOrder.setOrderId(orderId);
            payOrder.setStatus("已预订");
            return toAjax(ordersService.updateOrders(payOrder));
        }
    }

    /**
     * 入住
     */
    @Log(title = "民宿订单", businessType = BusinessType.DELETE)
    @PutMapping ("/checkIn/{orderId}")
    public AjaxResult checkIn(@PathVariable String orderId) {
        Orders orders = new Orders();
        orders.setOrderId(orderId);
        orders.setStatus("已入住");
        return toAjax(ordersService.updateOrders(orders));
    }

    /**
     * 退房
     */
    @Log(title = "退房", businessType = BusinessType.DELETE)
    @PutMapping("/checkOut/{orderId}")
    public AjaxResult checkOut(@PathVariable String orderId) {
        Orders orders = new Orders();
        orders.setOrderId(orderId);
        orders.setStatus("已完成");
        return toAjax(ordersService.updateOrders(orders));
    }
}



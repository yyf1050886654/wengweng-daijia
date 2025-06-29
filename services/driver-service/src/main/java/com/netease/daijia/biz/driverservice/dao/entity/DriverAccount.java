package com.netease.daijia.biz.driverservice.dao.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.netease.daijia.framework.starter.database.base.BaseDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

@EqualsAndHashCode(callSuper = true)
@Data
@TableName("driver_account")
public class DriverAccount extends BaseDO {

	private static final long serialVersionUID = 1L;

    @Schema(description = "司机id")
	@TableField("driver_id")
	private Long driverId;

    @Schema(description = "账户总金额")
	@TableField("total_amount")
	private BigDecimal totalAmount;

    @Schema(description = "锁定金额")
	@TableField("lock_amount")
	private BigDecimal lockAmount;

    @Schema(description = "可用金额")
	@TableField("available_amount")
	private BigDecimal availableAmount;

    @Schema(description = "总收入")
	@TableField("total_income_amount")
	private BigDecimal totalIncomeAmount;

    @Schema(description = "总支出")
	@TableField("total_pay_amount")
	private BigDecimal totalPayAmount;

}
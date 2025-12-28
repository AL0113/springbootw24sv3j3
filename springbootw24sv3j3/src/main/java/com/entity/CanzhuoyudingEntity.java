package com.entity;

import com.baomidou.mybatisplus.annotations.TableId;
import com.baomidou.mybatisplus.annotations.TableName;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.lang.reflect.InvocationTargetException;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.beanutils.BeanUtils;
import com.baomidou.mybatisplus.annotations.TableField;
import com.baomidou.mybatisplus.enums.FieldFill;
import com.baomidou.mybatisplus.enums.IdType;


/**
 * 餐桌预订
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2024-04-03 21:45:23
 */
@TableName("canzhuoyuding")
public class CanzhuoyudingEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public CanzhuoyudingEntity() {
		
	}
	
	public CanzhuoyudingEntity(T t) {
		try {
			BeanUtils.copyProperties(this, t);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	/**
	 * 主键id
	 */
    @TableId(type = IdType.AUTO)
    private Long id;
	/**
	 * 预订编号
	 */
					
	private String yudingbianhao;
	
	/**
	 * 餐桌号码
	 */
					
	private String canzhuohaoma;
	
	/**
	 * 图片
	 */
					
	private String tupian;
	
	/**
	 * 可约餐时
	 */
					
	private String keyuecanshi;
	
	/**
	 * 用餐人数
	 */
					
	private Integer yongcanrenshu;
	
	/**
	 * 就餐时间
	 */
				
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 		
	private Date jiucanshijian;
	
	/**
	 * 预订时间
	 */
				
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 		
	private Date yudingshijian;
	
	/**
	 * 用户账号
	 */
					
	private String yonghuzhanghao;
	
	/**
	 * 用户姓名
	 */
					
	private String yonghuxingming;
	
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

	public Date getAddtime() {
		return addtime;
	}
	public void setAddtime(Date addtime) {
		this.addtime = addtime;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}
	/**
	 * 设置：预订编号
	 */
	public void setYudingbianhao(String yudingbianhao) {
		this.yudingbianhao = yudingbianhao;
	}
	/**
	 * 获取：预订编号
	 */
	public String getYudingbianhao() {
		return yudingbianhao;
	}
	/**
	 * 设置：餐桌号码
	 */
	public void setCanzhuohaoma(String canzhuohaoma) {
		this.canzhuohaoma = canzhuohaoma;
	}
	/**
	 * 获取：餐桌号码
	 */
	public String getCanzhuohaoma() {
		return canzhuohaoma;
	}
	/**
	 * 设置：图片
	 */
	public void setTupian(String tupian) {
		this.tupian = tupian;
	}
	/**
	 * 获取：图片
	 */
	public String getTupian() {
		return tupian;
	}
	/**
	 * 设置：可约餐时
	 */
	public void setKeyuecanshi(String keyuecanshi) {
		this.keyuecanshi = keyuecanshi;
	}
	/**
	 * 获取：可约餐时
	 */
	public String getKeyuecanshi() {
		return keyuecanshi;
	}
	/**
	 * 设置：用餐人数
	 */
	public void setYongcanrenshu(Integer yongcanrenshu) {
		this.yongcanrenshu = yongcanrenshu;
	}
	/**
	 * 获取：用餐人数
	 */
	public Integer getYongcanrenshu() {
		return yongcanrenshu;
	}
	/**
	 * 设置：就餐时间
	 */
	public void setJiucanshijian(Date jiucanshijian) {
		this.jiucanshijian = jiucanshijian;
	}
	/**
	 * 获取：就餐时间
	 */
	public Date getJiucanshijian() {
		return jiucanshijian;
	}
	/**
	 * 设置：预订时间
	 */
	public void setYudingshijian(Date yudingshijian) {
		this.yudingshijian = yudingshijian;
	}
	/**
	 * 获取：预订时间
	 */
	public Date getYudingshijian() {
		return yudingshijian;
	}
	/**
	 * 设置：用户账号
	 */
	public void setYonghuzhanghao(String yonghuzhanghao) {
		this.yonghuzhanghao = yonghuzhanghao;
	}
	/**
	 * 获取：用户账号
	 */
	public String getYonghuzhanghao() {
		return yonghuzhanghao;
	}
	/**
	 * 设置：用户姓名
	 */
	public void setYonghuxingming(String yonghuxingming) {
		this.yonghuxingming = yonghuxingming;
	}
	/**
	 * 获取：用户姓名
	 */
	public String getYonghuxingming() {
		return yonghuxingming;
	}

}

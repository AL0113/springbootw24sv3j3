package com.entity.view;

import com.entity.DiscusscanzhuoxinxiEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 餐桌信息评论表
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2024-04-03 21:45:24
 */
@TableName("discusscanzhuoxinxi")
public class DiscusscanzhuoxinxiView  extends DiscusscanzhuoxinxiEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public DiscusscanzhuoxinxiView(){
	}
 
 	public DiscusscanzhuoxinxiView(DiscusscanzhuoxinxiEntity discusscanzhuoxinxiEntity){
 	try {
			BeanUtils.copyProperties(this, discusscanzhuoxinxiEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}

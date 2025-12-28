package com.dao;

import com.entity.DiscusscanzhuoxinxiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.DiscusscanzhuoxinxiVO;
import com.entity.view.DiscusscanzhuoxinxiView;


/**
 * 餐桌信息评论表
 * 
 * @author 
 * @email 
 * @date 2024-04-03 21:45:24
 */
public interface DiscusscanzhuoxinxiDao extends BaseMapper<DiscusscanzhuoxinxiEntity> {
	
	List<DiscusscanzhuoxinxiVO> selectListVO(@Param("ew") Wrapper<DiscusscanzhuoxinxiEntity> wrapper);
	
	DiscusscanzhuoxinxiVO selectVO(@Param("ew") Wrapper<DiscusscanzhuoxinxiEntity> wrapper);
	
	List<DiscusscanzhuoxinxiView> selectListView(@Param("ew") Wrapper<DiscusscanzhuoxinxiEntity> wrapper);

	List<DiscusscanzhuoxinxiView> selectListView(Pagination page,@Param("ew") Wrapper<DiscusscanzhuoxinxiEntity> wrapper);

	
	DiscusscanzhuoxinxiView selectView(@Param("ew") Wrapper<DiscusscanzhuoxinxiEntity> wrapper);
	

}

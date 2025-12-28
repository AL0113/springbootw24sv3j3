package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.DiscusscanzhuoxinxiEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.DiscusscanzhuoxinxiVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.DiscusscanzhuoxinxiView;


/**
 * 餐桌信息评论表
 *
 * @author 
 * @email 
 * @date 2024-04-03 21:45:24
 */
public interface DiscusscanzhuoxinxiService extends IService<DiscusscanzhuoxinxiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DiscusscanzhuoxinxiVO> selectListVO(Wrapper<DiscusscanzhuoxinxiEntity> wrapper);
   	
   	DiscusscanzhuoxinxiVO selectVO(@Param("ew") Wrapper<DiscusscanzhuoxinxiEntity> wrapper);
   	
   	List<DiscusscanzhuoxinxiView> selectListView(Wrapper<DiscusscanzhuoxinxiEntity> wrapper);
   	
   	DiscusscanzhuoxinxiView selectView(@Param("ew") Wrapper<DiscusscanzhuoxinxiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<DiscusscanzhuoxinxiEntity> wrapper);

   	

}


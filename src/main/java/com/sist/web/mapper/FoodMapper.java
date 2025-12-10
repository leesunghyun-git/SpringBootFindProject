package com.sist.web.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Update;
import org.springframework.stereotype.Repository;

import com.sist.web.vo.FoodVO;

@Mapper
@Repository
public interface FoodMapper {
	/*
	 * <select id="foodListData" resultType="com.sist.web.vo.FoodVO" parameterType="hashmap">
 		SELECT fno,name,poster,address,num
 		FROM (SELECT fno,name,poster,address,ROWNUM as num
 		FRO (SELECT fno,name,poster,address
 		FROM menupan_food ORDER BY fno ASC))
 		WHERE num BETWEEN #{start} AND #{end}
 	</select>
 	<select id="foodTotalPage" resultType="int">
 		SELECT CEIL(COUNT(*)/12.0) FROM menupan_food
 	</select>
	 * 
	 */
	public List<FoodVO> foodListData(Map map);
	public int foodTotalPage(String address);
	public FoodVO foodDetailData(int fno);
	
	@Update("UPDATE menupan_food SET hit=hit+1 WHERE fno=#{fno}")
	public void foodHitIncrement(int fno);
}

package com.sist.web.service;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sist.web.mapper.FoodMapper;
import com.sist.web.vo.FoodVO;

import lombok.RequiredArgsConstructor;
/*
 * 			Spring + XML
 * 					----
 * 					=> 불편 => 순수하게 자바로만 코딩
 * 							  -----------------
 * 							  | => Spring-Boot
 * 					 | Mybatis => XML / Annotation => 4.0 (Annotaition)
 * 			=> XML : properties / yml
 * 				| => Annotation
 * 
 * 
 * 
 */
@Service
@RequiredArgsConstructor
public class FoodServiceImpl implements FoodService{
	private final FoodMapper mapper;
		
	@Override
	public List<FoodVO> foodListData(Map map) {
		// TODO Auto-generated method stub
		return mapper.foodListData(map);
	}
	@Override
	public int foodTotalPage(String address) {
		// TODO Auto-generated method stub
		return mapper.foodTotalPage(address);
	}
	@Override
	public FoodVO foodDetailData(int fno) {
		// TODO Auto-generated method stub
		mapper.foodHitIncrement(fno);
		return mapper.foodDetailData(fno);
	}
	
}

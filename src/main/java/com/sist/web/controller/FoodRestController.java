package com.sist.web.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.sist.web.service.FoodService;
import com.sist.web.vo.FoodVO;

import lombok.RequiredArgsConstructor;
// 화면 변경(X) => 다른 언어와 연동 (데이터 전송 목적) => JSON
// CDN => Spring에 포함
// Component => Vue에 자체 화면 이동 => router
/*
 * 		이전 => 유지보수 : SpringFramework
 * 						----------------- 전자정부 프레임워크
 * 						----------------- 대기업 : 애니프레임워크
 * 						----------------- 금융권 : 일반 : 스프링
 * 
 * 	차세대 개발 : AI 탑재
 * 	  | NodeJS == Vue(nuxt) / React(next)
 * 	  | Boot == Thymeleaf / vue / react
 * 	  | CI/CD => AWS / Docker
 * 	----------------------------------------------
 * 	{{}} => Thymeleaf => 변경 (())
 * 	[[${}]]
 * 
 * 
 */
@RestController
@RequiredArgsConstructor
public class FoodRestController {
	private final FoodService fService;
	
	@GetMapping("/food/find_vue/")
	public Map food_find_vue(@RequestParam("page")int page,@RequestParam(name="address",required=false)String address)
	{
		if(address==null)
			address="마포";
		Map map=new HashMap<>();
		int rowSize=12;
		int start = ((page-1)*rowSize)+1;
		int end = (page*rowSize);
		map.put("address", address);
		map.put("start", start);
		map.put("end", end);
		List<FoodVO> list = fService.foodListData(map);
		map = new HashMap();
		final int BLOCK = 10;
		int startPage = ((page-1)/BLOCK*BLOCK)+1;
		int endPage = ((page-1)/BLOCK*BLOCK)+BLOCK;
		int totalPage = fService.foodTotalPage(address);
		if(endPage>totalPage)
			endPage=totalPage;
		map.put("list", list);
		map.put("startPage", startPage);
		map.put("endPage", endPage);
		map.put("totalPage", totalPage);
		map.put("curPage",page);
		map.put("address", address);
		return map;
		
	}
	@GetMapping("food/detail_vue/")
	public FoodVO food_detail_vue(@RequestParam("fno")int fno)
	{
		FoodVO vo = fService.foodDetailData(fno);
		return vo;
	}
}

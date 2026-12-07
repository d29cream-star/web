package com.kh.common;

import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import com.kh.board.model.service.BoardService;

public class Paging {

	private int listCount;
	private int currentPage;
	private int pageLimit;
	private int boardLimit;
	private int maxPage;
	private int startPage;
	private int endPage;
	private int offset;
			
	public Map<String, Integer> paging(HttpServletRequest request) {
	
		listCount = new BoardService().selectBoardCount();
		currentPage = Integer.parseInt(request.getParameter("page"));
		pageLimit = 5;
		boardLimit = 5;
	
		maxPage = (int)Math.ceil((double)listCount/boardLimit);
		startPage = (currentPage-1)/pageLimit * pageLimit +1;
		endPage = startPage + pageLimit - 1;
		offset = (currentPage - 1) * boardLimit;
		
		Map<String, Integer> pageInfo = Map.of("listCount", listCount,
											  "currentPage", currentPage,
											  "pageLimit", pageLimit,
											  "boardLimit", boardLimit,
											  "startPage", startPage,
											  "endPage", endPage,
											  "maxPage", maxPage,
											  "offset", offset);
							
		return pageInfo;
	}
}

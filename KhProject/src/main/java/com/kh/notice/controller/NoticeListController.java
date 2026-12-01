package com.kh.notice.controller;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.kh.member.model.dto.MemberDto;
import com.kh.notice.model.dto.NoticeDto;
import com.kh.notice.model.service.NoticeService;

@WebServlet("/notice-list.do")
public class NoticeListController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public NoticeListController() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int listCount;
		int currentPage;
		int pageLimit;
		int boardLimit;
		int maxPage;
		int startPage;
		int endPage;
		
		listCount = new NoticeService().selectNoticeCount();
	
		currentPage = 1;
		if(request.getParameter("page")!=null && !request.getParameter("page").isBlank()) {
			currentPage = Integer.parseInt(request.getParameter("page"));
			}
		
		pageLimit = 3;
		boardLimit = 5;
		
		maxPage = (int)Math.ceil((double)listCount/boardLimit);
		startPage = (currentPage-1)/pageLimit * pageLimit +1;
		endPage = startPage + pageLimit - 1;
		
		if(endPage > maxPage) {
			endPage = maxPage;
		}
		int offset = (currentPage - 1) * boardLimit;
		
		Map<String, Integer> pageInfo = Map.of("listCount", listCount,
												"currentPage", currentPage,
												"pageLimit", pageLimit,
												"boardLimit", boardLimit,
												"maxPage", maxPage,
												"startPage", startPage,
												"endPage", endPage,
												"offset", offset);
		List<NoticeDto> notices = new NoticeService().selectNoticeList(pageInfo);
		request.setAttribute("notices", notices);
		request.setAttribute("pageInfo", pageInfo);

		if(notices != null) {
			request.getRequestDispatcher("/WEB-INF/views/notice/notice_list.jsp").forward(request, response);
			
		}else {
			request.setAttribute("msg", "등록된 공지사항이 없습니다.");
			request.getRequestDispatcher("/WEB-INF/views/common/result.jsp");
		}
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}

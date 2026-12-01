package com.kh.notice.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.kh.member.model.dto.MemberDto;
import com.kh.notice.model.dto.NoticeDto;
import com.kh.notice.model.service.NoticeService;

@WebServlet("/notice-update.do")
public class NoticeUpdateController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public NoticeUpdateController() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		HttpSession session = request.getSession();
		session.getAttribute("NoticeResponse");
		request.getRequestDispatcher("/WEB-INF/views/notice/notice_detail.jsp").forward(request, response);

		request.setCharacterEncoding("UTF-8");
		
		if(session.getAttribute("loginMember") == null) {
			request.setAttribute("msg", "로그아웃되었습니다.");
			request.getRequestDispatcher("/WEB-INF/views/common/result.jsp").forward(request, response);
			return;
			}
		
		int noticeNo = Integer.parseInt(request.getParameter("noticeNo"));
		String memberId = request.getParameter("memberId");
		String noticeTitle = request.getParameter("noticeTitle");
		String noticeContent = request.getParameter("noticeContent");
		
		
		NoticeDto notice = new NoticeDto();
		notice.setNoticeNo(noticeNo);
		notice.setNoticeTitle(noticeTitle);
		notice.setNoticeContent(noticeContent);
		notice.setMemberId(memberId);
		
		int result = new NoticeService().noticeUpdate(notice);
		
		
		if(result > 0) {
			request.getRequestDispatcher("/WEB-INF/views/notice/notice_detail.jsp").forward(request, response);
		}else {
			request.setAttribute("msg", "수정에 실패했습니다.");
			request.getRequestDispatcher("/WEB-INF/views/common/result/jsp").forward(request, response);
		}

	
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}

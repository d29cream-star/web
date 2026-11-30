package com.kh.notice.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.kh.member.model.dto.MemberDto;

@WebServlet("/notice-form.do")
public class NoticeFormController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public NoticeFormController() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession();
		MemberDto member = (MemberDto)session.getAttribute("loginMember");
		
		
		if(member != null && "admin".equals(member.getMemberId())) {
			request.getRequestDispatcher("/WEB-INF/views/notice/notice_form.jsp").forward(request, response);
			
		}else {
			request.setAttribute("msg", "로그인 권한이 없습니다.");
			request.getRequestDispatcher("/WEB-INF/views/common/result.jsp").forward(request, response);
		}
		
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}

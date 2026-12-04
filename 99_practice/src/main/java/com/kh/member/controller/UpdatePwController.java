package com.kh.member.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.kh.member.model.dto.MemberDto;
import com.kh.member.model.service.MemberService;

@WebServlet("/updatePw.do")
public class UpdatePwController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public UpdatePwController() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		HttpSession session = request.getSession();
		String memberId = ((MemberDto)session.getAttribute("loginMember")).getMemberId();
		String memberPw = request.getParameter("memberPw");
		
		MemberDto member = new MemberDto();
		member.setMemberId(memberId);
		member.setMemberPw(memberPw);
		
		int result = new MemberService().updatePw(member);
		if(result > 0) {
			response.sendRedirect(request.getContextPath() + "/mypage.do");
		}else {
			session.setAttribute("msg", "비밀번호 변경에 실패하셨습니다.");
			response.sendRedirect(request.getContextPath() + "/fail.do");
		}
		
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}

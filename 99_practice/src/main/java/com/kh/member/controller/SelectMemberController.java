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

@WebServlet("/selectMember.do")
public class SelectMemberController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public SelectMemberController() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		request.setCharacterEncoding("UTF-8");
		HttpSession session = request.getSession();
		String memberId = request.getParameter("memberId");
		String memberPw	= request.getParameter("memberPw");
		
		MemberDto member = new MemberDto();
		member.setMemberId(memberId);
		member.setMemberPw(memberPw);
		
		MemberDto loginMember = new MemberService().selectMember(member); 
		if(loginMember != null){
		
			session.setAttribute("loginMember", loginMember);
			response.sendRedirect(request.getContextPath());
		}else {
			session.setAttribute("msg", "로그인에 실패하셨습니다.");
			response.sendRedirect(request.getContextPath() + "/fail.do");
		}
		
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}

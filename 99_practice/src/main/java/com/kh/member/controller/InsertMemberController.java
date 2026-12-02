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

@WebServlet("/insertMember.do")
public class InsertMemberController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public InsertMemberController() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		HttpSession session = request.getSession();
		String memberId = request.getParameter("memberId");
		String memberPw = request.getParameter("memberPw");
		String memberName = request.getParameter("memberName");
		String memberNickname = request.getParameter("memberNickname");
		String memberEmail = request.getParameter("memberEmail");
		String memberPhone = request.getParameter("memberPhone");
		
		MemberDto member = new MemberDto(memberId, memberPw, memberName, memberNickname, memberEmail, memberPhone);
		int result = new MemberService().insertMember(member);
		
		if(result > 0 ) {
			response.sendRedirect(request.getContextPath());
		}else {
			session.setAttribute("msg", "회원가입에 실패했습니다.");
			response.sendRedirect(request.getContextPath() + "/common/fail.do");
		}
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}

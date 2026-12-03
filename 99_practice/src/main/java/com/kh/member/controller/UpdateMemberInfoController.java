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

@WebServlet("/updateMemberInfo.do")
public class UpdateMemberInfoController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public UpdateMemberInfoController() {
        super();
    }
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		HttpSession session = request.getSession();
		String memberId =((MemberDto)session.getAttribute("loginMember")).getMemberId();
		//String memberPw = request.getParameter("memberPw");
		String memberName = request.getParameter("memberName");
		String memberNickname = request.getParameter("memberNickname");
		String memberEmail = request.getParameter("memberEmail");
		String memberPhone = request.getParameter("memberPhone");
		
		MemberDto member = new MemberDto(memberId, memberName, memberNickname, memberEmail, memberPhone);
		
		int result = new MemberService().updateMemberInfo(member);
		
		if(result > 0) {
			response.sendRedirect(request.getContextPath());
		}else {
			session.setAttribute("msg", "변경에 실패했습니다.");
			response.sendRedirect(request.getContextPath() + "/fail.do");
		}
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}

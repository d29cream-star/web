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

@WebServlet("/change-pwd.do")

public class ChangePwdController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public ChangePwdController() {
        super();
    }
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		HttpSession session = request.getSession();
		String memberId = ((MemberDto)session.getAttribute("loginMember")).getMemberId();
		String memberPwd = request.getParameter("memberPwd");
		
		MemberDto member = new MemberDto();
		member.setMemberId(memberId);
		member.setMemberPwd(memberPwd);
		
		int result = new MemberService().changePwd(member);
		
		if(result > 0) {
			response.sendRedirect("/WEB-INF/views/member/mypage.jsp");
		}else {
			request.setAttribute("msg", "비밀번호 변경에 실패했습니다.");
			request.getRequestDispatcher("/WEB-INF/views/common/result.jsp");
		}
		
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}

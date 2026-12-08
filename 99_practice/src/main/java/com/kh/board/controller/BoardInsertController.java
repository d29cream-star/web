package com.kh.board.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.kh.board.model.dto.BoardDto;
import com.kh.board.model.service.BoardService;
import com.kh.member.model.dto.MemberDto;

@WebServlet("/board-insert.do")
public class BoardInsertController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public BoardInsertController() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		request.setCharacterEncoding("UTF-8");
		HttpSession session = request.getSession();
		String boardTitle = request.getParameter("boardTitle");
		String boardContent = request.getParameter("boardContent");
		String memberId = ((MemberDto)session.getAttribute("loginMember")).getMemberId();
		
		BoardDto bd = new BoardDto(); 
		bd.setBoardTitle(boardTitle);
		bd.setBoardContent(boardContent);
		bd.setMemberId(memberId);
		
		int result = new BoardService().insertBoard(bd);
		if(result > 0) {
			response.sendRedirect(request.getContextPath() + "/boardlist.do?page=1");
			
		}else {
			session.setAttribute("msg", "게시글 등록에 실패했습니다.");
			response.sendRedirect(request.getContextPath() + "/fail.do");
		}
	
	
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}

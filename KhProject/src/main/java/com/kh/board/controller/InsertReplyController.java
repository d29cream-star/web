package com.kh.board.controller;

import java.io.IOException;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.google.gson.Gson;
import com.kh.board.model.dto.ReplyDto;
import com.kh.board.model.service.BoardService;
import com.kh.member.model.dto.MemberDto;

@WebServlet("/insert-reply.do")
public class InsertReplyController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public InsertReplyController() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		Long boardId = Long.parseLong(request.getParameter("boardId"));
		String content = request.getParameter("replyContent");
		String memberId = ((MemberDto)request.getSession().getAttribute("loginMember")).getMemberId();
		
		ReplyDto reply = new ReplyDto();
		reply.setBoardId(boardId);
		reply.setReplyContent(content);
		reply.setReplyWrither(memberId);
		
		int result = new BoardService().insertReply(reply);
		
		Map<String, String> responseData = Map.of("code", "100",
												  "msg","댓글작성에 성공했습니다.");
		

		response.setContentType("application/json; charset=UTF-8");
		new Gson().toJson(responseData, response.getWriter());
		//response.getWriter().print(result);
		
		
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}

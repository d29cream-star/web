package com.kh.board.controller;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.kh.board.model.dto.BoardDto;
import com.kh.board.model.service.BoardService;
import com.kh.common.Paging;

@WebServlet("/boardlist.do")
public class BoardListController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public BoardListController() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		HttpSession session = request.getSession();
		
		Paging paging = new Paging();
		Map<String, Integer> pageInfo = paging.paging(request);
		
		List<BoardDto> boards = new BoardService().selectList(pageInfo);

		
		if(boards != null) {
			request.setAttribute("pageInfo", pageInfo);
			request.setAttribute("boards", boards);
			request.getRequestDispatcher("/WEB-INF/views/board/boardlist.jsp").forward(request, response);
		}else {
			session.setAttribute("msg","조회된 목록이 없습니다.");
			response.sendRedirect(request.getContextPath() + "/fail.do");
		}
		
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}

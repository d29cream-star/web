package com.kh.board.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.kh.board.model.dto.FruitsBoardDto;
import com.kh.board.model.service.BoardService;

@WebServlet("/fruits-detail.do")
public class FruitsDetailController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public FruitsDetailController() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		Long boardId = Long.parseLong(request.getParameter("boardId"));
		FruitsBoardDto fbd = new BoardService().selectFruits(boardId);
		
		//System.out.println(fbd);

		request.setAttribute("board", fbd);
		request.getRequestDispatcher("/WEB-INF/views/img_board/fruits-detail.jsp").forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}

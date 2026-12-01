package com.kh.notice.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.kh.notice.model.service.NoticeService;
import com.kh.notice.model.vo.NoticeResponse;

@WebServlet("/notice-detail.do")
public class NoticeDetailController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public NoticeDetailController() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int noticeNo = Integer.parseInt(request.getParameter("noticeNo"));
		NoticeResponse nr = new NoticeService().selectNotice(noticeNo);
		HttpSession session = request.getSession();
		
		if(nr != null) {
		
			request.setAttribute("notice", nr.notice());
			request.setAttribute("at", nr.at());
			request.getRequestDispatcher("/WEB-INF/views/notice/notice_detail.jsp").forward(request, response);
		} else {
			request.setAttribute("msg", "페이지가 존재하지 않습니다.");
			request.getRequestDispatcher("/WEB-INF/views/common/result.jsp").forward(request, response);
		}
			
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}

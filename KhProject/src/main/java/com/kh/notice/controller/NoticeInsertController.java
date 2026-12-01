package com.kh.notice.controller;

import java.io.IOException;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.fileupload.servlet.ServletFileUpload;

import com.kh.common.MyRenamePolicy;
import com.kh.member.model.dto.MemberDto;
import com.kh.notice.model.dto.AttachmentDto;
import com.kh.notice.model.dto.NoticeDto;
import com.kh.notice.model.service.NoticeService;
import com.oreilly.servlet.MultipartRequest;

@WebServlet("/notice-insert.do")
public class NoticeInsertController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public NoticeInsertController() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		request.setCharacterEncoding("UTF-8");
		
		HttpSession session = request.getSession();
		if(session.getAttribute("loginMember") == null) {
			request.setAttribute("msg", "로그아웃되었습니다.");
			request.getRequestDispatcher("/WEB-INF/views/common/result.jsp").forward(request, response);
			return;
		}
		
		if(ServletFileUpload.isMultipartContent(request)) {
			//System.out.println("잘왔니");
			int maxSize = 10 * 1024 * 1024;
			ServletContext app = request.getServletContext();
			String path = app.getRealPath("resources/notice_upfiles");
			MultipartRequest multiRequest = 
					new MultipartRequest(request, path, maxSize, "UTF-8", new MyRenamePolicy());
			String noticeTitle = multiRequest.getParameter("noticeTitle");
			String noticeContent = multiRequest.getParameter("noticeContent");
			String memberId = ((MemberDto)request.getSession().getAttribute("loginMember")).getMemberId();

			if(noticeTitle == null || noticeTitle.isBlank()|| noticeContent == null || noticeContent.isBlank()) {
				request.setAttribute("msg", "제목과 본문을 입력하세요.");
				request.getRequestDispatcher("/WEB-INF/views/common/result.jsp").forward(request, response); return;
			}
			if(noticeTitle.contains("<")||noticeTitle.contains(">")||
				noticeContent.contains("<")||noticeContent.contains(">")) {
				noticeTitle.replace("<","lt");
				noticeTitle.replace(">","mt");
				noticeContent.replace("<","lt");
				noticeContent.replace(">","mt");				
			}
			NoticeDto notice = new NoticeDto();
			
			notice.setNoticeTitle(noticeTitle);
			notice.setNoticeContent(noticeContent);
			notice.setMemberId(memberId);
			
			
			AttachmentDto at = null;
			
			if(multiRequest.getOriginalFileName("upfile") != null) {
				at = new AttachmentDto();
				at.setOriginName(multiRequest.getOriginalFileName("upfile"));
				at.setChangeName(multiRequest.getFilesystemName("upfile"));
				at.setFilePath("resources/notice_upfiles");
				at.setFileLevel(2);
				at.setNoticeType(1);
			}
			int result = new NoticeService().insertNotice(notice, at);
			
			if(result > 0) {
				response.sendRedirect(request.getContextPath() + "/notice-list.do?page=1");
			}else {
				request.getRequestDispatcher("/WEB-INF/views/common/result.jsp").forward(request, response);
		
		
			}
		}
		
	}
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}

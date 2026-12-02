package com.kh.board.controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.fileupload.servlet.ServletFileUpload;

import com.kh.board.model.dto.AttachmentDto;
import com.kh.board.model.dto.FruitsBoardDto;
import com.kh.board.model.service.BoardService;
import com.kh.common.MyRenamePolicy;
import com.kh.member.model.dto.MemberDto;
import com.oreilly.servlet.MultipartRequest;

@WebServlet("/insert.fruits")
public class InsertFruitsBoardController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public InsertFruitsBoardController() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		
		if(ServletFileUpload.isMultipartContent(request)) {
			int maxSize = 10 * 1024 * 1024;
			String path = request.getServletContext().getRealPath("/resources/img_upfiles");
			
			MultipartRequest multiRequest = new MultipartRequest(request, path, maxSize, "UTF-8", new MyRenamePolicy());	
	
			String boardTitle = multiRequest.getParameter("boardTitle");
			String boardContent = multiRequest.getParameter("boardContent");
			String themeColor = multiRequest.getParameter("themeColor");
			HttpSession session = request.getSession();
			MemberDto member = (MemberDto)session.getAttribute("loginMember");
			if(member == null) {
				session.setAttribute("msg","로그인을 먼저 진행하세요");
				response.sendRedirect(request.getContextPath() + "/fail.do");
				return;
				}
			
			String memberId = member.getMemberId();
		
			AttachmentDto at1 = null;
			AttachmentDto at2 = null;
			AttachmentDto at3 = null;
			AttachmentDto at4 = null;
			/*if(multiRequest.getOriginalFileName("file1") != null) {
				at1 = new AttachmentDto();
			}
			
			if(multiRequest.getOriginalFileName("file2") != null) {
				at2 = new AttachmentDto();
			}
			
			if(multiRequest.getOriginalFileName("file3") != null) {
				at3 = new AttachmentDto();
			}
			
			if(multiRequest.getOriginalFileName("file4") != null) {
				at4 = new AttachmentDto();
			}*/
			List<AttachmentDto> files = new ArrayList();
			
			for(int i =1;i<=4; i++) {
				String key = "file" + i;
				if(multiRequest.getOriginalFileName(key) !=null) {
					AttachmentDto at = new AttachmentDto();
					at.setOriginName(multiRequest.getOriginalFileName(key));
					at.setChangeName(multiRequest.getFilesystemName(key));
					at.setFilePath("resources/img_upfiles");
					at.setBoardType(2);
					/*if(i == 1) {
						at.setFileLevel(1);
					}else {
						at.setFileLevel(2);
					}*/
					at.setFileLevel(i == 1 ? 1: 2);
					files.add(at);
				}
				
			}
			FruitsBoardDto fbd = new FruitsBoardDto();
			fbd.setMemberId(memberId);
			fbd.setFruitsName(boardTitle);
			fbd.setDescription(boardContent);
			fbd.setThemeColor(themeColor);
			fbd.setFiles(files);
			
			int result = new BoardService().insertFruitsBoard(fbd);
			
			
			if(result > 0) {
				response.sendRedirect(request.getContextPath() + "/fruitslist.do");
			}else {
				session.setAttribute("msg","등록에 실패했습니다.");
				response.sendRedirect(request.getContextPath() + "/fail.do" );
				
				//request.getRequestDispatcher("/WEB-INF/views/common/result.jsp").forward(request, response);
			}
		}
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}

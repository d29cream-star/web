<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>Document</title>
<script
	src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.1/jquery.min.js"></script>
<link rel="stylesheet"
	href="https://maxcdn.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css">
<script
	src="https://maxcdn.bootstrapcdn.com/bootstrap/4.5.2/js/bootstrap.min.js"></script>
</head>
<body>
	<br />
	<br />

	<jsp:include page="../include/header.jsp" />

	<div class="outer">
		<div class="container">

			<div class="row">
				<div class="offset-lg-2 col-lg-8">
					<div class="card">
						<div class="card-header text-white"
							style="background-color: #52b1ff;">
							${ notice.noticeNo }번 게시물 내용
						</div>
						<div class="card-body">
							<form action="http://127.0.0.1:8000/Kh/notice-update.do" method="post">
							<input name="noticeNo" value="${ notice.noticeNo }" hidden />
							
							<div class="form-group">
								<label>작성자</label> <input type="text" class="form-control"
									name='memberId' value="${ notice.memberId }" readonly>
							</div>

							<div class="form-group">
								<label>제목</label> <input type="text" class="form-control"
									name='noticeTitle' id='noticeTitle'
									value="${notice.noticeTitle }" readonly>
							</div>

							<div class="form-group">
								<label>내용</label>
								<textarea class="form-control" rows="5" name='noticeContent'
									id='noticeContent' readonly style="resize: none;">${notice.noticeContent }</textarea>
							</div>
							<div class="form-group">
								<label>첨부파일</label>
								<c:choose>
									<c:when test="${ at ne null }">
										<img src="${at.filePath}/${at.changeName}" alt="첨부파일" />
										<a download="${at.originName }"
											href="${at.filePath }/${changeName}"> ${at.originName} </a>
									</c:when>
									<c:otherwise>
			            	&nbsp;&nbsp;<span>첨부파일이 존재하지 않습니다.</span>
									</c:otherwise>
								</c:choose>
							</div>
					

							<a class="btn" href="http://127.0.0.1:8000/Kh/notice-list.do"
								style="background-color: #52b1ff; height: 40px; color: white; border: 0px solid #388E3C; opacity: 0.8">목록</a>&nbsp;&nbsp;

							<c:if test="${loginMember.memberId eq 'admin'}">
								<button class="btn" type="submit"
									style="background-color: #52b1ff; height: 40px; color: white; border: 0px solid #388E3C; opacity: 0.8">저장</button>&nbsp;&nbsp;
		          
			   				   </c:if>

								<c:if test="${loginMember.memberId eq 'admin'}">
									<a class="btn" href="javascript:void(0);"
										style="background-color: orange; height: 40px; color: white; border: 0px solid #388E3C; opacity: 0.8"
										onclick="enableEdit()">수정</a>&nbsp;&nbsp;
			  				    </c:if>
			      

							<script>
						          	function enableEdit(){
						          		const elements = document.querySelectorAll('#noticeTitle, #noticeContent');
						          		elements.forEach(e => e.removeAttribute('readonly'));
		          		    	}
						     </script>

							<c:if test="${loginMember.memberId eq 'admin'}">
								<a class="btn" href="http://127.0.0.1:8000/Kh/notice-delete.do"
									style="background-color: red; height: 40px; color: white; border: 0px solid #388E3C; opacity: 0.8">삭제</a>&nbsp;&nbsp;
		        			 </c:if>
					</form>
						</div>
					</div>
				</div>
			</div>
		</div>
		<div id="reply-area">

			<table class="form-group" align="center">
				<thead>
					<tr>
						<th>댓글작성</th>


						<td><textarea readonly cols="50" rows="3"
								style="resize: none;" class="form-control">로그인 후 이용가능한 서비스입니다.</textarea>
						</td>
						<td><button class="btn"
								style="width: 100%; height: 100%; background-color: #52b1ff; color: white;">댓글등록</button></td>

					</tr>
				</thead>
				<tbody>

				</tbody>
			</table>
			<br> <br> <br> <br>
		</div>

	</div>

	<jsp:include page="../include/footer.jsp" />




</body>
</html>
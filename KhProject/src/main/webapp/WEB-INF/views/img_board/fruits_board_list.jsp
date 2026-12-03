<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
 <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<style>
	.list-area{
		text-align : center;
	}

	.thumbnail{
		box-shadow : 1px 1px 2px #0000002e;
		width : 240px;
		padding : 12px;
		margin : 15px;
		display : inline-block;
		vertical-align : top;
		background-color: #ffffffb0;
		color:#000000b0;
		font-weight: bold;
		border-radius: 12px;
	}

	/* 세로 사진용 : 3:4 틀을 잡고, 찌그러뜨리지 않고 채움(cover), 잘릴 땐 위쪽(얼굴)을 남김 */
	.thumbnail > img{
		width : 100%;
		aspect-ratio : 3 / 4;
		object-fit : cover;
		object-position : top;
		margin-bottom : 8px;
		border : 4px solid #d9e6f5;   /* 대표컬러가 없을 때의 기본 테두리색 */
		border-radius: 12px;
		background : #f3f6fa;
	}

	.thumbnail:hover{
		cursor:pointer;
		opacity:0.8;
	}


</style>
</head>
<body>

	<jsp:include page="../include/header.jsp" />

	<div class="outer">

		<div style="margin-top : 15px; width : 1200px; height : 450px; margin:auto;">

<iframe width="100%" height="100%" src="https://www.youtube.com/embed/N5DtFFyCqak" title="[MPD직캠] 큐티스트릿 직캠 8K &#39;동글동글 동글이&#39; (CUTIE STREET FanCam) | @MCOUNTDOWN_2026.10.22" frameborder="0" allow="accelerometer; autoplay; clipboard-write; encrypted-media; gyroscope; picture-in-picture; web-share" referrerpolicy="strict-origin-when-cross-origin" allowfullscreen></iframe>
		</div>

			<div style="align:right;" >
				<a class="btn btn-sm btn-primary"
				   style="background:rgb(193 229 255); border:none; width:100%"
				   href="http://127.0.0.1:8000/Kh/fruits-form.do"
				>글작성</a>
			</div>

		<div class="list-area">

			<br>

			<!-- 대표컬러는 img의 style="border-color:값" 자리에 들어감 => 조회할 때 이 값만 DB 값으로 바꾸면 됨 -->

			<c:choose>
			<c:when test="${ empty boards }">
				등록된 과일이 존재하지 않습니다.
			</c:when>
			<c:otherwise >
			<c:forEach var="board" items="${boards }">
			<div id="${board.boardId }" class="thumbnail" align="center" onclick="detail(this.id);">
				<img src="${board.src }" alt="대표이미지" style="border-color: ${ board.themeColor}">
				<p>
					<label>No. ${ board.boardId } </label> / <span>${ board.boardTitle }</span> <br>
					<label>조회수</label> : <span>${board.count }</span>
				</p>
			
			</div>
			</c:forEach>
			</c:otherwise>
			</c:choose>
			<script>
			
				function detail(boardId){
					
					//location.href = `http://127.0.0.1:8000/Kh/boards/\${boardId}`;
					location.href = `http://127.0.0.1:8000/Kh/fruits-detail.do?boardId=\${boardId}`;
				}
			
			
			</script>
		</div>
	</div>

	<jsp:include page="../include/footer.jsp" />


</body>
</html>
    